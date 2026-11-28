package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

// USING DC MOTORS WITH ENCODERS OR NOT?
// MUST CHECK

public class Intake {
    private DcMotor leftMotor;
    private DcMotor rightMotor;

    public void init(HardwareMap hwMap){
        leftMotor = hwMap.get(DcMotor.class, "leftIntakeMotor");
        rightMotor = hwMap.get(DcMotor.class, "rightIntakeMotor");

        leftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        leftMotor.setDirection(DcMotor.Direction.REVERSE); // Either need to reverse the left or right
    }

    public void setIntakePower(double power){
        leftMotor.setPower(power);
        rightMotor.setPower(power);
    }

    public void stopIntake(){
        leftMotor.setPower(0);
        rightMotor.setPower(0);
    }

    public void fastIntake(){
        setIntakePower(0.8);
    }


    // Should change to actual speed if we are connecting encoders
    public double getLeftIntakeSpeed(){
        return leftMotor.getPower();
    }
    public double getRightIntakeSpeed(){
        return rightMotor.getPower();
    }
}
