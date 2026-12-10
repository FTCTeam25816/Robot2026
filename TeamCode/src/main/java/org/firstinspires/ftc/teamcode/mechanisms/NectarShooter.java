package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.NECTAR_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.toleranceRPM;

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

    public void setNectarPower(double power){
        nectarMotor.setPower(power);
    }

    public void stopNectarMotor(){
        nectarMotor.setVelocity(0);
    }

    public double getNectarRPM (){
        return (nectarMotor.getVelocity() / nectarTicksPerRev * 60);
    }

    public boolean isAtSetpointRPM(){
        return (Math.abs(setpointRPM - getNectarRPM()) <= toleranceRPM);
    }

    public void openNectarGate(){

        nectarServo.setPosition(NECTAR_OPEN);
    }

    public void closePollenGate(){
        nectarServo.setPosition(NECTAR_CLOSED);
    }



}
