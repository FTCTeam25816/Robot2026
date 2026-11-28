package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


// All speed is done in terms of RPM
// The default is encoder ticks per second
public class Shooter {
    DcMotorEx nectarMotor; // The larger one
    DcMotorEx pollenMotor; // The smaller one

    double nectarTicksPerRev;
    double pollenTicksPerRev;

    public void init (HardwareMap hwMap){
        nectarMotor = hwMap.get(DcMotorEx.class, "nectarMotor");
        pollenMotor = hwMap.get(DcMotorEx.class, "pollenMotor");

        nectarMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        pollenMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        nectarMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        pollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        nectarMotor.setDirection(DcMotorEx.Direction.REVERSE); // CHANGE DIRECTION
        pollenMotor.setDirection(DcMotorEx.Direction.REVERSE); // CHANGE DIRECTION

        nectarTicksPerRev = nectarMotor.getMotorType().getTicksPerRev();
        pollenTicksPerRev = pollenMotor.getMotorType().getTicksPerRev();
    }

    public void setNectarRPM (double rpm){
        nectarMotor.setVelocity(rpm * nectarTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    public void setPollenRPM (double rpm){
        pollenMotor.setVelocity(rpm * nectarTicksPerRev / 60);
        // Have to convert from RPM to ticks per second
    }

    public void stopNectarMotor(){
        nectarMotor.setVelocity(0);
    }

    public void stopPollenMotor(){
        pollenMotor.setVelocity(0);
    }

    public double getNectarRPM (){
        return (nectarMotor.getVelocity() / nectarTicksPerRev * 60);
    }

    public double getPollenRPM (){
        return (nectarMotor.getVelocity() / nectarTicksPerRev * 60);
    }
}
