// IntakeTuner.java — Tests intake motor direction and power while allowing basic driving.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp
public class IntakeTuner extends OpMode {
    // Controls the intake motors directly for this test.
    Intake intake = new Intake();
    // Labels used by the tuner for each motor's direction.
    String leftMotorDirectionState = "REVERSE";
    String rightMotorDirectionState = "Forward";
    // Controls forward, sideways, and turning movement.
    MecanumDrive drive = new MecanumDrive();

    // Available amounts for changing power with each button press.
    private double[] stepSizes = {0.1, 0.05, 0.01};

    // Which adjustment amount is selected.
    private int stepIndex = 0;

    // Power sent directly to both intake motors.
    public double targetPower = 0.0;

    // Connect the drive and intake motors.
    @Override
    public void init(){
        intake.init(hardwareMap);
        drive.init(hardwareMap);
    }

    // Read Gamepad 1 to drive and change how the rollers run.
    @Override
    public void loop(){

        // Use the left stick to move and the right stick to turn.
        double forward = gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;

        drive.drive(forward, strafe, rotate);

        // Right trigger changes the right intake motor direction.
        if (gamepad1.rightTriggerWasPressed()){
            intake.changeRightDirection(rightMotorDirectionState);
            if (rightMotorDirectionState.equals("Forward")){
                rightMotorDirectionState = "Reverse";
            }
            else {
                rightMotorDirectionState = "Forward";
            }
        }

        // Left trigger changes the left intake motor direction.
        if (gamepad1.leftTriggerWasPressed()){
            intake.changeLeftDirection(leftMotorDirectionState);
            if (leftMotorDirectionState.equals("Forward")){
                leftMotorDirectionState = "Reverse";
            }
            else {
                leftMotorDirectionState = "Forward";
            }
        }

        // B cycles through the adjustment sizes.
        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        // D-pad left decreases intake power.
        if (gamepad1.dpadLeftWasPressed()){
            targetPower -= stepSizes[stepIndex];
        }
        // D-pad right increases intake power.
        if(gamepad1.dpadRightWasPressed()){
            targetPower += stepSizes[stepIndex];
        }

        intake.setIntakePower(targetPower);


        // Show the current direction, power, and step size.
        telemetry.addData("Right Direction State (Right Trigger)", rightMotorDirectionState);
        telemetry.addData("Left Direction State (Left Trigger)", leftMotorDirectionState);
        telemetry.addData("Target Power (R/L DPad)", targetPower);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);

    }

    // Cut power to the intake when the mode ends.
    @Override
    public void stop(){
        intake.setIntakePower(0);
    }

}
