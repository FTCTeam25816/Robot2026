package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class OmniMotor extends OpMode {
    DcMotor motor1;
    DcMotor motor2;
    String motor1DirectionState = "Forward";
    String motor2DirectionState = "Forward";

    String motorInUse = "motor1";

    private double[] stepSizes = {0.1, 0.05, 0.01};

    private int stepIndex = 0;

    public double targetPower = 0.0;

    @Override
    public void init(){
        motor1 = hardwareMap.get(DcMotor.class,"nectarShooterMotor");
        motor2 = hardwareMap.get(DcMotor.class,"pollenShooterMotor");
    }

    @Override
    public void loop(){
        if (gamepad1.right_trigger_pressed){
            if (motor1DirectionState.equals("Forward")){
                motor1DirectionState = "Reverse";
                motor1.setDirection(DcMotorSimple.Direction.REVERSE);
            }
            else {
                motor1DirectionState = "Forward";
                motor1.setDirection(DcMotorSimple.Direction.FORWARD);
            }
        }

        if (gamepad1.left_trigger_pressed){
            if (motor2DirectionState.equals("Forward")){
                motor2DirectionState = "Reverse";
                motor2.setDirection(DcMotorSimple.Direction.REVERSE);
            }
            else {
                motor2DirectionState = "Forward";
                motor2.setDirection(DcMotorSimple.Direction.FORWARD);
            }
        }

        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed()){
            targetPower -= stepSizes[stepIndex];
        }
        if(gamepad1.dpadRightWasPressed()){
            targetPower += stepSizes[stepIndex];
        }

        if(gamepad1.x){
            targetPower = 0;
            motor1.setPower(0);
            motor2.setPower(0);
        }

        if(gamepad1.rightBumperWasPressed()){
            if(motorInUse.equals("motor1")){
                motorInUse = "motor2";
                motor2.setPower(targetPower);
            }
            else{
                motorInUse = "motor1";
                motor1.setPower(targetPower);
            }
        }

        telemetry.addData("Motor1 Direction State (Right Trigger)", motor1DirectionState);
        telemetry.addData("Motor2 Direction State (Left Trigger)", motor2DirectionState);
        telemetry.addData("Target Power (R/L DPad)", targetPower);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
        telemetry.addData("Motor Being Used (Right Bumper to Switch)", motorInUse);
    }

    @Override
    public void stop(){
        motor1.setPower(0);
    }

}
