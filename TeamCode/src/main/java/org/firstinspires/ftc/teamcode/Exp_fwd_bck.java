// Exp_fwd_bck.java — Tests driving forward, pausing, and driving backward in autonomous.
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@Autonomous(name = "Exp_fwd_bck")
public class Exp_fwd_bck extends LinearOpMode {
    // Positive matches pulling Gamepad 1's left stick down in MainTeleOp.
    // Movement command used for each leg of the test.
    private static final double FORWARD_COMMAND = 0.45;
    // Length of each driving leg in milliseconds.
    private static final long DRIVE_MS = 1000;
    // Time between forward and backward travel in milliseconds.
    private static final long REVERSAL_PAUSE_MS = 250;

    // Set up the robot, then run this sequence after START.
    @Override
    public void runOpMode() {
        MecanumDrive drive = new MecanumDrive();
        drive.init(hardwareMap);

        telemetry.addLine("Ready to drive toward the hive, then reverse");
        telemetry.update();
        // Wait for the Driver Station to start autonomous.
        waitForStart();

        // Move toward the hive first.
        driveLeg(drive, FORWARD_COMMAND, "Driving toward the hive");
        if (opModeIsActive()) {
            sleep(REVERSAL_PAUSE_MS);
        }
        // Use the opposite command to drive back.
        driveLeg(drive, -FORWARD_COMMAND, "Driving backward");
    }

    // Run one timed movement and then stop the wheels.
    private void driveLeg(MecanumDrive drive, double command, String status) {
        // Skip the next step if the mode has been stopped.
        if (!opModeIsActive()) {
            return;
        }
        telemetry.addLine(status);
        telemetry.update();
        try {
            drive.drive(command, 0, 0);
            sleep(DRIVE_MS);
        // Stop the wheels even if this leg ends early.
        } finally {
            drive.drive(0, 0, 0);
        }
    }
}
