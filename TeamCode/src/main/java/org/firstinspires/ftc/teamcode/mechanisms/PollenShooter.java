package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_OPEN;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


// All speed is done in terms of RPM
// The default is encoder ticks per second
public class PollenShooter {
    DcMotorEx pollenMotor; // The smaller one
    private Servo pollenServo;
    double pollenTicksPerRev;

    public void init (HardwareMap hwMap){
        pollenMotor = hwMap.get(DcMotorEx.class, "pollenMotor");
        pollenMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        pollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        pollenMotor.setDirection(DcMotorEx.Direction.REVERSE); // CHANGE DIRECTION
        pollenTicksPerRev = pollenMotor.getMotorType().getTicksPerRev();

        pollenServo = hwMap.get(Servo.class, "pollenServo");
        // pollenServo.setDirection(Servo.Direction.REVERSE);
        pollenServo.scaleRange(POLLEN_OPEN, POLLEN_OPEN);
    }

    public void setPollenRPM (double rpm){
        pollenMotor.setVelocity(rpm * pollenTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    public void stopPollenMotor(){
        pollenMotor.setVelocity(0);
    }
    
    public double getPollenRPM (){
        return (pollenMotor.getVelocity() / pollenTicksPerRev * 60);
    }

    public void openPollenGate(){
        pollenServo.setPosition(POLLEN_OPEN);
    }

    public void closePollenGate(){
        pollenServo.setPosition(POLLEN_CLOSED);
    }

    // public boolean shooterAtSpeed(){}
}
