package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ServoTuner extends OpMode {
    private Servo testServo;
    private String directionState = "Forward";
    private double targetPosition = 0.5;
    private double positionAccordingToServo;

    @Override
    public void init(){
        testServo = hardwareMap.get(Servo.class, "nectarSideServo");
    }

    @Override
    public void loop(){
        if (gamepad1.right_trigger_pressed){
            if (directionState.equals("Forward")){
                directionState = "Reversed";
                testServo.setDirection(Servo.Direction.REVERSE);
            }
            else {
                directionState = "Forward";
                testServo.setDirection(Servo.Direction.FORWARD);
            }
        }

        if (gamepad1.dpadRightWasPressed()){
            targetPosition += 0.1;
        }
        if (gamepad1.dpadLeftWasPressed()){
            targetPosition -= 0.1;
        }
        if (gamepad1.dpadUpWasPressed()){
            targetPosition += 0.01;
        }
        if (gamepad1.dpadDownWasPressed()){
            targetPosition -= 0.01;
        }

        if (targetPosition < 0){
            targetPosition = 0;
        }
        else if (targetPosition > 1.0){
            targetPosition = 1;
        }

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
