// NectarShooter.java — Controls the nectar scoring wheel and its release gate.
package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.NECTAR_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_FAST_SHOOTER_POWER;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_IDLE_POWER;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.toleranceRPM;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


// For nectar from 2 blocks away, 0.71 power

// All speed is done in terms of RPM
// The default is encoder ticks per second
public class NectarShooter {
    // Motor that spins the nectar scoring wheel.
    private DcMotorEx nectarMotor; // The larger one
    // Position-controlled motor that moves the release gate.
    private Servo nectarServo;
    // Number of sensor counts per motor revolution.
    private double nectarTicksPerRev;
    // Last requested speed in revolutions per minute.
    private double setpointRPM;
    // Wheel mode to apply on the next update.
    private NectarShooterState currentNectarShooterState = NectarShooterState.IDLE;
    // Gate position to apply on the next update.
    private NectarServoState currentNectarServoState = NectarServoState.CLOSED;

    // Find and configure the wheel motor and release gate.
    public void init (HardwareMap hwMap){
        nectarMotor = hwMap.get(DcMotorEx.class, "nectarShooterMotor");
        nectarMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        nectarMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        nectarMotor.setDirection(DcMotorEx.Direction.REVERSE); // CHANGE DIRECTION
        nectarTicksPerRev = nectarMotor.getMotorType().getTicksPerRev();

        nectarServo = hwMap.get(Servo.class, "nectarShooterServo");
        // nectarServo.setDirection(Servo.Direction.REVERSE);
    }

    // Convert the requested speed to sensor counts per second.
    public void setNectarRPM (double rpm){
        setpointRPM = rpm;
        nectarMotor.setVelocity(rpm * nectarTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    // Report the requested gate state.
    public NectarServoState getCurrentNectarServoState(){
        return currentNectarServoState;
    }

    // Report the requested wheel mode.
    public NectarShooterState getCurrentNectarShooterState(){
        return currentNectarShooterState;
    }

    // Save the wheel mode for the next update.
    public void setNectarShooterState(NectarShooterState desiredState){
        currentNectarShooterState = desiredState;
    }
    // Save the gate position for the next update.
    public void setNectarServoState(NectarServoState desiredState){
        currentNectarServoState = desiredState;
    }

    // Set wheel motor power directly.
    public void setNectarPower(double power){
        nectarMotor.setPower(power);
    }

    // Command zero wheel speed.
    public void stopNectarMotor(){
        nectarMotor.setVelocity(0);
    }

    // Read wheel speed in revolutions per minute.
    public double getNectarRPM (){
        return (nectarMotor.getVelocity() / nectarTicksPerRev * 60);
    }

    // Read the current wheel motor power setting.
    public double getNectarPower(){
        return nectarMotor.getPower();
    }

    // Read the last gate position sent to the servo.
    public double getNectarServoPos(){
        return nectarServo.getPosition();
    }

    // Check how close the measured speed is to the last requested RPM.
    public boolean isAtSetpointRPM(){
        return (Math.abs(setpointRPM - getNectarRPM()) <= toleranceRPM);
    }

    // Send a position directly to the gate servo.
    public void setNectarServoPos(double pos){
        nectarServo.setPosition(pos);
    }
    // Move the gate to its calibrated open position.
    public void openNectarGate(){
        nectarServo.setPosition(NECTAR_OPEN);
    }
    // Move the gate to its calibrated closed position.
    public void closeNectarGate(){
        nectarServo.setPosition(NECTAR_CLOSED);
    }

    // Apply the saved wheel mode and gate position.
    public void update() {
        switch (currentNectarShooterState) {
            case STOPPED:
                setNectarPower(0);
                break;
            case IDLE:
                setNectarPower(NECTAR_IDLE_POWER);
                break;
            case FAST:
                setNectarPower(NECTAR_FAST_SHOOTER_POWER);
                break;
            // Leave the wheel power at its last setting.
            case MANUAL:
                break;
        }

        // Send the saved open or closed position to the gate.
        switch(currentNectarServoState){
            case OPEN:
                openNectarGate();
                break;
            case CLOSED:
                closeNectarGate();
                break;
        }
    }

    // The available wheel modes.
    public static enum NectarShooterState {
        STOPPED,
        IDLE,
        FAST,
        MANUAL
    }

    // The two named gate positions.
    public static enum NectarServoState{
        OPEN,
        CLOSED
    }

}
