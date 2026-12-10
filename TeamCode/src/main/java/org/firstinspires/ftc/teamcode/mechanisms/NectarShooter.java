package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.NECTAR_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_FAST_SHOOTER_POWER;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_IDLE_POWER;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_OPEN;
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
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


// All speed is done in terms of RPM
// The default is encoder ticks per second
public class NectarShooter {
    private DcMotorEx nectarMotor; // The larger one
    private Servo nectarServo;
    private double nectarTicksPerRev;
    private double setpointRPM;
    private NectarShooterState currentNectarShooterState = NectarShooterState.IDLE;
    private NectarServoState currentNectarServoState = NectarServoState.CLOSED;

    public void init (HardwareMap hwMap){
        nectarMotor = hwMap.get(DcMotorEx.class, "nectarShooterMotor");
        nectarMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        nectarMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        nectarMotor.setDirection(DcMotorEx.Direction.REVERSE); // CHANGE DIRECTION
        nectarTicksPerRev = nectarMotor.getMotorType().getTicksPerRev();

        nectarServo = hwMap.get(Servo.class, "nectarShooterServo");
        // nectarServo.setDirection(Servo.Direction.REVERSE);
        nectarServo.scaleRange(POLLEN_OPEN, POLLEN_OPEN);
    }

    public void setNectarRPM (double rpm){
        setpointRPM = rpm;
        nectarMotor.setVelocity(rpm * nectarTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    public NectarServoState getCurrentNectarServoState(){
        return currentNectarServoState;
    }

    public NectarShooterState getCurrentNectarShooterState(){
        return currentNectarShooterState;
    }

    public void setNectarShooterState(NectarShooterState desiredState){
        currentNectarShooterState = desiredState;
    }
    public void setNectarServoState(NectarServoState desiredState){
        currentNectarServoState = desiredState;
    }

    public void setNectarPower(double power){
        nectarMotor.setPower(power);
    }

    public void stopNectarMotor(){
        nectarMotor.setVelocity(0);
    }

    public double getNectarRPM (){
        return (nectarMotor.getVelocity() / nectarTicksPerRev * 60);
    }

    public double getNectarPower(){
        return nectarMotor.getPower();
    }

    public boolean isAtSetpointRPM(){
        return (Math.abs(setpointRPM - getNectarRPM()) <= toleranceRPM);
    }

    public void openNectarGate(){
        nectarServo.setPosition(NECTAR_OPEN);
    }
    public void closeNectarGate(){
        nectarServo.setPosition(NECTAR_CLOSED);
    }

    public void update() {
        switch (currentNectarServoState) {
            case STOPPED:
                setNectarPower(0);
                break;
            case IDLE:
                setNectarPower(NECTAR_IDLE_POWER);
                break;
            case FAST:
                setNectarPower(NECTAR_FAST_SHOOTER_POWER);
                break;
            case MANUAL:
                break;
        }

        switch(currentNectarServoState){
            case OPEN:
                openNectarGate();
                break;
            case CLOSED:
                closeNectarGate();
                break;
        }
    }

    public static enum NectarShooterState {
        STOPPED,
        IDLE,
        FAST,
        MANUAL
    }

    public static enum NectarServoState{
        OPEN,
        CLOSED
    }




}
