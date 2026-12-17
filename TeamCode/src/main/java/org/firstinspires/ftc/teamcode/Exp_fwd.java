// Exp_fwd.java — Tests driving forward in autonomous.
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@Autonomous(name = "Exp_fwd")
public class Exp_fwd extends LinearOpMode {
    // Positive matches pulling Gamepad 1's left stick down in MainTeleOp.
    private static final double FORWARD_COMMAND = 0.45;
    private static final long DRIVE_MS = 1000;

    @Override
    public void runOpMode() {
        MecanumDrive drive = new MecanumDrive();
        drive.init(hardwareMap);

        telemetry.addLine("Ready to drive toward the hive");
        telemetry.update();
        waitForStart();

        if (!opModeIsActive()) {
            return;
        }

        telemetry.addLine("Driving toward the hive");
        telemetry.update();
        try {
            drive.drive(FORWARD_COMMAND, 0, 0);
            sleep(DRIVE_MS);
        } finally {
            drive.drive(0, 0, 0);
        }
    }
}
