// GamePadPractice.java — Displays Gamepad 1 inputs and simple calculations on the Driver Station.
package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
public class GamePadPractice extends OpMode {

    // This example has no hardware to prepare.
    @Override
    public void init(){
    }

    // Read and display Gamepad 1 inputs while the mode runs.
    @Override
    public void loop(){
        // runs 50* a second
        // Flip and halve the left stick's vertical reading.
        double speedForward = -gamepad1.left_stick_y/ 2.0; // Don't want to drive full power
        // Find the difference between the two sticks' horizontal readings.
        double diffXJoysticks = gamepad1.left_stick_x - gamepad1.right_stick_x;
        // Add the two trigger readings.
        double sumTriggers = gamepad1.left_trigger + gamepad1.right_trigger;

        // Show the sticks, buttons, and calculated values.
        telemetry.addData("left x", gamepad1.left_stick_x);
        telemetry.addData("left y", speedForward);
        telemetry.addData("right x", gamepad1.right_stick_x);
        telemetry.addData("right y", gamepad1.right_stick_y);

        telemetry.addData("a", gamepad1.a);
        telemetry.addData("b", gamepad1.b);

        telemetry.addData("Difference",diffXJoysticks);
        telemetry.addData("Sum", sumTriggers);
    }
}
