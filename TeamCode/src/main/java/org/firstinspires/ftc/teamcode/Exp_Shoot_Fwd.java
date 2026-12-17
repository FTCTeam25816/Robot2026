// Exp_Shoot_Fwd.java — Tests a timed pollen shot followed by a short forward drive in autonomous.
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenServoState;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenShooterState;

@Autonomous(name = "Exp_Shoot_Fwd")
public class Exp_Shoot_Fwd extends LinearOpMode {
    // Time allowed for the scoring wheel to spin up.
    private static final double SPIN_UP_SECONDS = 2.0;
    // How long the release gate stays open, in milliseconds.
    private static final long GATE_OPEN_MS = 6000;
    // Forward movement command sent to the drive.
    private static final double FORWARD_COMMAND = 0.45;
    // How long the robot drives forward, in milliseconds.
    private static final long FORWARD_DRIVE_MS = 1000;

    // Set up the robot, then run this sequence after START.
    @Override
    public void runOpMode() {
        MecanumDrive drive = new MecanumDrive();
        PollenShooter shooter = new PollenShooter();
        drive.init(hardwareMap);
        shooter.init(hardwareMap);
        shooter.setPollenShooterState(PollenShooterState.STOPPED);
        shooter.update();

        telemetry.addLine("Ready to shoot, then drive forward");
        telemetry.update();
        // Wait for the Driver Station to start autonomous.
        waitForStart();
        // Skip the next step if the mode has been stopped.
        if (!opModeIsActive()) {
            return;
        }

        try {
            // Start speeding up the scoring wheel with the gate closed.
            shooter.setPollenShooterState(PollenShooterState.FAST);
            ElapsedTime spinUpTimer = new ElapsedTime();
            // Keep updating the wheel through the timed spin-up.
            while (opModeIsActive() && spinUpTimer.seconds() < SPIN_UP_SECONDS) {
                shooter.update();
                telemetry.addData("Spin-up seconds", "%.1f", spinUpTimer.seconds());
                telemetry.update();
            }

            // Skip the next step if the mode has been stopped.
            if (!opModeIsActive()) {
                return;
            }

            telemetry.addLine("Shooting");
            telemetry.update();
            // Open the gate to release pollen game pieces.
            shooter.setPollenServoState(PollenServoState.OPEN);
            shooter.update();
            sleep(GATE_OPEN_MS);
        } finally {
            // Close the gate and turn off the scoring wheel at the end of the shot.
            shooter.setPollenServoState(PollenServoState.CLOSED);
            shooter.setPollenShooterState(PollenShooterState.STOPPED);
            shooter.update();
        }

        // Skip the next step if the mode has been stopped.
        if (!opModeIsActive()) {
            return;
        }

        telemetry.addLine("Driving forward");
        telemetry.update();
        try {
            // Drive forward at the chosen setting for one second.
            drive.drive(FORWARD_COMMAND, 0, 0);
            sleep(FORWARD_DRIVE_MS);
        } finally {
            // Stop all four wheels at the end of the drive.
            drive.drive(0, 0, 0);
        }
    }
}
