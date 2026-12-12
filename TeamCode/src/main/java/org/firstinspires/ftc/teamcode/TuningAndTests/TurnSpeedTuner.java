// TurnSpeedTuner.java — Tests turning in place and adjusts how strongly the stick turns the robot.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import static org.firstinspires.ftc.teamcode.Constants.TELEOP_TURN_SCALE;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp(name = "Turn Speed Tuner", group = "Tuning")
public class TurnSpeedTuner extends OpMode {
    // Amount to change the turn scale per button press.
    private static final double SCALE_STEP = 0.05;

    // Controls the wheels for the turn test.
    private final MecanumDrive drive = new MecanumDrive();
    // Fraction of the turn command used in this test.
    private double turnScale = TELEOP_TURN_SCALE;

    // Connect the drive motors and heading sensor.
    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    // Begin with the smoothed turn command at zero.
    @Override
    public void start() {
        drive.resetTurnRamp();
    }

    // Use the right stick to turn in place at the selected scale.
    @Override
    public void loop() {
        // Gamepad 1 D-pad left lowers the turn scale and right raises it.
        boolean decreasePressed = gamepad1.dpadLeftWasPressed();
        boolean increasePressed = gamepad1.dpadRightWasPressed();
        // Apply one adjustment if only one direction is pressed.
        if (decreasePressed != increasePressed) {
            double adjustedScale = turnScale + (increasePressed ? SCALE_STEP : -SCALE_STEP);
            turnScale = Range.clip(Math.round(adjustedScale * 100) / 100.0, 0, 1);
        }

        // Smooth turning with zero forward and sideways movement.
        drive.driveWithTurnRamp(0, 0, -gamepad1.right_stick_x, turnScale);

        // Show the controls and the turn scale to copy into Constants.java.
        telemetry.addLine("Right stick left/right: Spin in place");
        telemetry.addLine("D-pad left/right: Change turn scale by 0.05");
        telemetry.addLine("Copy into Constants.java");
        telemetry.addData("TELEOP_TURN_SCALE", "%.2f", turnScale);
    }

    // Stop all four drive wheels.
    @Override
    public void stop() {
        drive.drive(0, 0, 0);
    }
}
