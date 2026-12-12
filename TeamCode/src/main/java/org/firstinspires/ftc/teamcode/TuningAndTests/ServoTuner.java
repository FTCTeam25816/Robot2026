// ServoTuner.java — Tests nectar sorting gate positions and movement direction.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ServoTuner extends OpMode {
    // The nectar sorting gate servo being tested.
    private Servo testServo;
    // Current label for the servo's movement direction.
    private String directionState = "Forward";
    // Requested gate position on a zero-to-one scale.
    private double targetPosition = 0.5;
    // Last position reported by the servo controller.
    private double positionAccordingToServo;

    // Find the nectar sorting gate servo in the robot configuration.
    @Override
    public void init(){
        testServo = hardwareMap.get(Servo.class, "nectarSideServo");
    }

    // Use Gamepad 1 to select and apply a test gate position.
    @Override
    public void loop(){
        // Toggle the servo direction once per right-trigger press.
        if (gamepad1.rightTriggerWasPressed()){
            if (directionState.equals("Forward")){
                directionState = "Reversed";
                testServo.setDirection(Servo.Direction.REVERSE);
            }
            else {
                directionState = "Forward";
                testServo.setDirection(Servo.Direction.FORWARD);
            }
        }

        // Right adds one tenth to the position.
        if (gamepad1.dpadRightWasPressed()){
            targetPosition += 0.1;
        }
        // Left subtracts one tenth from the position.
        if (gamepad1.dpadLeftWasPressed()){
            targetPosition -= 0.1;
        }
        // Up adds one hundredth to the position.
        if (gamepad1.dpadUpWasPressed()){
            targetPosition += 0.01;
        }
        // Down subtracts one hundredth from the position.
        if (gamepad1.dpadDownWasPressed()){
            targetPosition -= 0.01;
        }

        // Keep the requested position between zero and one.
        if (targetPosition < 0){
            targetPosition = 0;
        }
        else if (targetPosition > 1.0){
            targetPosition = 1;
        }

        // Send the position to the servo and read back the command.
        testServo.setPosition(targetPosition);
        positionAccordingToServo = testServo.getPosition();

        telemetry.addData("Current Target Position", targetPosition);
        telemetry.addData("Position According to Servo", positionAccordingToServo);
        telemetry.addData("Current Direction", directionState);
        telemetry.addLine("Use right trigger to change direction");
        telemetry.addLine("R/L DPad for 0.1");
        telemetry.addLine("U/D DPad for 0.01");

    }

}
