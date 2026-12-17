// MecanumFieldOrientedOpMode.java — Tests driving with stick directions aligned to the field.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp
public class MecanumFieldOrientedOpMode extends OpMode {
    // Controls the four wheels using the robot heading.
    MecanumDrive drive = new MecanumDrive();
    // Store the three movement requests from the sticks.
    double forward, strafe, rotate;

    // Connect the wheels and the robot heading sensor.
    @Override
    public void init(){
        drive.init(hardwareMap);
    }

    // Use Gamepad 1's left stick to move along the field axes and the right stick to turn.
    @Override
    public void loop(){
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        // Adjust travel direction for the robot's current heading.
        drive.driveFieldRelative(forward, strafe, rotate);
    }

}
