// PollenShooter.java — Controls the pollen scoring wheel and its release gate.
package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.IDLE_RPM;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_FAST_SHOOTER_RPM;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_FAST_RAMP_SECONDS;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.toleranceRPM;
import static org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenShooterState.FAST;
import static org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenShooterState.IDLE;
import static org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenShooterState.MANUAL;
import static org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenShooterState.STOPPED;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;


// All speed is done in terms of RPM
// The default is encoder ticks per second
public class PollenShooter {
    // Motor that spins the pollen scoring wheel.
    private DcMotorEx pollenMotor; // The smaller one
    // Position-controlled motor that moves the release gate.
    private Servo pollenServo;
    // Number of sensor counts for one motor revolution.
    private double pollenTicksPerRev;
    // Last requested speed in revolutions per minute.
    private double setpointRPM;
    // Tracks how long the wheel has been speeding up.
    private final ElapsedTime fastRampTimer = new ElapsedTime();

    // Wheel mode to apply on the next update.
    private PollenShooterState currentPollenShooterState = PollenShooterState.IDLE;

    // Gate position to apply on the next update.
    private PollenServoState currentPollenServoState = PollenServoState.CLOSED;


    // Connect the wheel and gate to the robot hardware and close the gate.
    public void init(HardwareMap hwMap) {
        pollenMotor = hwMap.get(DcMotorEx.class, "pollenShooterMotor");
        pollenMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        // Let the wheel coast when power is removed.
        pollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        pollenTicksPerRev = pollenMotor.getMotorType().getTicksPerRev();

        pollenServo = hwMap.get(Servo.class, "pollenShooterServo");
        // pollenServo.setDirection(Servo.Direction.REVERSE);
        setPollenServoState(PollenServoState.CLOSED);
        closePollenGate();
    }

    // Convert the requested speed to sensor counts per second.
    public void setPollenRPM(double rpm) {
        setpointRPM = rpm;
        // Use zero output if the encoder scale is missing or invalid.
        if (pollenTicksPerRev <= 0 || !Double.isFinite(pollenTicksPerRev)) {
            setPollenPower(0);
            return;
        }
        pollenMotor.setVelocity(rpm * pollenTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    // Set motor power directly.
    public void setPollenPower(double power){
        pollenMotor.setPower(power);
    }

    // Report the requested gate state.
    public PollenServoState getCurrentPollenServoState(){
        return currentPollenServoState;
    }

    // Report the requested wheel mode.
    public PollenShooterState getCurrentPollenShooterState(){
        return currentPollenShooterState;
    }

    // Save the gate position for the next update.
    public void setPollenServoState(PollenServoState desiredState){
        currentPollenServoState = desiredState;
    }

    // Save the wheel mode and restart the ramp when entering FAST.
    public void setPollenShooterState(PollenShooterState desiredState){
        if (desiredState == FAST && currentPollenShooterState != FAST) {
            fastRampTimer.reset();
        }
        currentPollenShooterState = desiredState;
    }
    // Check whether the wheel has had its full ramp-up time.
    public boolean isFastRampComplete() {
        return currentPollenShooterState == FAST && fastRampTimer.seconds() >= POLLEN_FAST_RAMP_SECONDS;
    }

    // Also check that the wheel is turning close enough to the target.
    public boolean isFastSpeedReady(double fastRPM, double minimumSpeedFraction) {
        return isFastRampComplete() && fastRPM > 0 && getPollenRPM() >= minimumSpeedFraction * fastRPM;
    }

    // Translate a fraction of the motor's maximum speed into RPM.
    public double getRPMForPower(double power) {
        // Report zero RPM if the encoder scale is missing or invalid.
        if (pollenTicksPerRev <= 0 || !Double.isFinite(pollenTicksPerRev)) {
            return 0;
        }
        double maxTicksPerSecond = pollenMotor.getMotorType().getAchieveableMaxTicksPerSecondRounded();
        return power * maxTicksPerSecond * 60 / pollenTicksPerRev;
    }

    // Translate RPM into a speed fraction between zero and one.
    public double getPowerForRPM(double rpm) {
        double maxRPM = getRPMForPower(1.0);
        return maxRPM > 0 ? Range.clip(rpm / maxRPM, 0, 1) : 0;
    }

    // Command zero wheel speed.
    public void stopPollenMotor() {
        pollenMotor.setVelocity(0);
    }

    // Read wheel speed in revolutions per minute.
    public double getPollenRPM() {
        return (pollenMotor.getVelocity() / pollenTicksPerRev * 60);
    }

    // Read the current motor power setting.
    public double getPollenPower(){
        return pollenMotor.getPower();
    }

    // Read the last gate position sent to the servo.
    public double getPollenServoPos(){
        return pollenServo.getPosition();
    }

    // Check whether the measured speed is within the allowed RPM difference.
    public boolean isAtSetpointRPM() {
        return (Math.abs(setpointRPM - getPollenRPM()) <= toleranceRPM);
    }

    // Send a position directly to the gate servo.
    public void setPollenServoPos(double pos){
        pollenServo.setPosition(pos);
    }
    // Move the gate to its calibrated open position.
    public void openPollenGate() {
        pollenServo.setPosition(POLLEN_OPEN);
    }

    // Move the gate to its calibrated closed position.
    public void closePollenGate() {
        pollenServo.setPosition(POLLEN_CLOSED);
    }


    // Apply the current wheel and gate modes using the default FAST speed.
    public void update() {
        updateAtRPM(POLLEN_FAST_SHOOTER_RPM);
    }

    // Apply the current modes using the supplied FAST speed.
    public void updateAtRPM(double fastRPM) {
        switch (currentPollenShooterState) {
            // Both STOPPED and IDLE give the wheel zero power.
            case STOPPED:
            case IDLE:
                setPollenPower(0);
                break;
            // Raise the requested speed gradually until it reaches the target.
            case FAST:
                double rampFraction = Math.min(1.0, fastRampTimer.seconds() / POLLEN_FAST_RAMP_SECONDS);
                setPollenRPM(fastRPM * rampFraction);
                break;
            // Leave the motor setting under manual control.
            case MANUAL:
                break;
        }

        // Move the gate to the position saved for this update.
        switch(currentPollenServoState){
            case OPEN:
                openPollenGate();
                break;
            case CLOSED:
                closePollenGate();
                break;
        }
    }

    // The available wheel modes.
    public static enum PollenShooterState {
        STOPPED,
        IDLE,
        FAST,
        MANUAL
    }

    // The two named gate positions.
    public static enum PollenServoState{
        OPEN,
        CLOSED
    }

}

