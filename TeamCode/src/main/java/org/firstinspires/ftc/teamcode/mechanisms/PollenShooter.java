package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.IDLE_RPM;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_FAST_SHOOTER_POWER;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_IDLE_POWER;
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


// All speed is done in terms of RPM
// The default is encoder ticks per second
public class PollenShooter {
    private DcMotorEx pollenMotor; // The smaller one
    private Servo pollenServo;
    private double pollenTicksPerRev;
    private double setpointRPM;

    private PollenShooterState currentPollenShooterState = PollenShooterState.IDLE;

    private PollenServoState currentPollenServoState = PollenServoState.CLOSED;


    public void init(HardwareMap hwMap) {
        pollenMotor = hwMap.get(DcMotorEx.class, "pollenShooterMotor");
        pollenMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        pollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        pollenMotor.setDirection(DcMotorEx.Direction.REVERSE); // CHANGE DIRECTION
        pollenTicksPerRev = pollenMotor.getMotorType().getTicksPerRev();

        pollenServo = hwMap.get(Servo.class, "pollenShooterServo");
        // pollenServo.setDirection(Servo.Direction.REVERSE);
        pollenServo.scaleRange(POLLEN_OPEN, POLLEN_OPEN);
    }

    public void setPollenRPM(double rpm) {
        setpointRPM = rpm;
        pollenMotor.setVelocity(rpm * pollenTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    public void setPollenPower(double power){
        pollenMotor.setPower(power);
    }

    public PollenServoState getCurrentPollenServoState(){
        return currentPollenServoState;
    }

    public PollenShooterState getCurrentPollenShooterState(){
        return currentPollenShooterState;
    }

    public void setPollenServoState(PollenServoState desiredState){
        currentPollenServoState = desiredState;
    }

    public void setPollenShooterState(PollenShooterState desiredState){
        currentPollenShooterState = desiredState;
    }
    public void stopPollenMotor() {
        pollenMotor.setVelocity(0);
    }

    public double getPollenRPM() {
        return (pollenMotor.getVelocity() / pollenTicksPerRev * 60);
    }

    public double getPollenPower(){
        return pollenMotor.getPower();
    }

    public double getPollenServoPos(){
        return pollenServo.getPosition();
    }

    public boolean isAtSetpointRPM() {
        return (Math.abs(setpointRPM - getPollenRPM()) <= toleranceRPM);
    }

    public void openPollenGate() {
        pollenServo.setPosition(POLLEN_OPEN);
    }

    public void closePollenGate() {
        pollenServo.setPosition(POLLEN_CLOSED);
    }


    public void update() {
        switch (currentPollenShooterState) {
            case STOPPED:
                setPollenPower(0);
                break;
            case IDLE:
                setPollenPower(POLLEN_IDLE_POWER);
                break;
            case FAST:
                setPollenPower(POLLEN_FAST_SHOOTER_POWER);
                break;
            case MANUAL:
                break;
        }

        switch(currentPollenServoState){
            case OPEN:
                openPollenGate();
                break;
            case CLOSED:
                closePollenGate();
                break;
        }
    }

    public static enum PollenShooterState {
        STOPPED,
        IDLE,
        FAST,
        MANUAL
    }

    public static enum PollenServoState{
        OPEN,
        CLOSED
    }

}

