package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.IDLE_RPM;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.toleranceRPM;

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

    public void idleSpeed() {
        setPollenRPM(IDLE_RPM);
    }

    public void stopPollenMotor() {
        pollenMotor.setVelocity(0);
    }

    public double getPollenRPM() {
        return (pollenMotor.getVelocity() / pollenTicksPerRev * 60);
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
}

    /* public void update(){
        switch (currentState){
            case STOPPED:
                stopPollenMotor();
                closePollenGate();
                break;
            case IDLE:
                idleSpeed();
                closePollenGate();
                break;
            case SPINNING_UP:
                setPollenRPM(2000);
                closePollenGate();
                if (isAtSetpointRPM()) {
                    currentState = PShooterState.SHOOTING;
                }
                break;
            case SHOOTING:
                if (!isAtSetpointRPM()){
                    currentState = PShooterState.SPINNING_UP;
                }
                openPollenGate();
                break;
        }
    }

    public static enum PShooterState{
        STOPPED,
        IDLE,
        SPINNING_UP,
        SHOOTING,
    } */

