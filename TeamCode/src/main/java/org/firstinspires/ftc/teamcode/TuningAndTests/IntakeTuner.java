package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp
public class IntakeTuner extends OpMode {
    Intake intake = new Intake();
    String leftMotorDirectionState = "REVERSE";
    String rightMotorDirectionState = "Forward";
    MecanumDrive drive = new MecanumDrive();

    private double[] stepSizes = {0.1, 0.05, 0.01};

    private int stepIndex = 0;

    public double targetPower = 0.0;

    @Override
    public void init(){
        intake.init(hardwareMap);
        drive.init(hardwareMap);
    }

    @Override
    public void loop(){

        double forward = gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;

        drive.drive(forward, strafe, rotate);

        if (gamepad1.right_trigger_pressed){
            intake.changeRightDirection(rightMotorDirectionState);
            if (rightMotorDirectionState.equals("Forward")){
                rightMotorDirectionState = "Reverse";
            }
            else {
                rightMotorDirectionState = "Forward";
            }
        }

        if (gamepad1.left_trigger_pressed){
            intake.changeLeftDirection(leftMotorDirectionState);
            if (leftMotorDirectionState.equals("Forward")){
                leftMotorDirectionState = "Reverse";
            }
            else {
                leftMotorDirectionState = "Forward";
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

        intake.setIntakePower(targetPower);


        telemetry.addData("Right Direction State (Right Trigger)", rightMotorDirectionState);
        telemetry.addData("Left Direction State (Left Trigger)", leftMotorDirectionState);
        telemetry.addData("Target Power (R/L DPad)", targetPower);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);

    }

    @Override
    public void stop(){
        intake.setIntakePower(0);
    }

}
