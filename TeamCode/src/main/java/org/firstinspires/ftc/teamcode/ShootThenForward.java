// ShootThenForward.java — Scores pollen during autonomous, then drives forward.
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@Autonomous
public class ShootThenForward extends LinearOpMode {

    // Controls the pollen wheel and release gate.
    PollenShooter pollenShooter = new PollenShooter();
    // Controls the four drive wheels.
    MecanumDrive mecanumDrive = new MecanumDrive();
    // Track the elapsed time of each step.
    private ElapsedTime runTime = new ElapsedTime();

    // Set up the robot, then run this sequence after START.
    @Override
    public void runOpMode(){
        mecanumDrive.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        telemetry.addLine("Ready to Run!");
        telemetry.update();
        // Wait for the Driver Station to start autonomous.
        waitForStart();
        // Skip the next step if the mode has been stopped.
        if (!opModeIsActive()) {
            return;
        }

        // Start this step and use the cleanup block to stop the hardware afterward.
        try {
            runTime.reset();
            pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.FAST);
            pollenShooter.update();

            // Keep this phase active for two seconds unless the mode stops.
            while (opModeIsActive() && runTime.seconds() < 2.0) {
                pollenShooter.update();
                telemetry.addData("Path", "Leg 1: %4.1f S Elapsed", runTime.seconds());
                telemetry.update();
            }

            // Skip the next step if the mode has been stopped.
            if (!opModeIsActive()) {
                return;
            }

            // Attempt the shot after the timed spin-up regardless of measured RPM.
            pollenShooter.setPollenServoState(PollenShooter.PollenServoState.OPEN);
            pollenShooter.update();
            runTime.reset();

            // Keep this phase active for two seconds unless the mode stops.
            while (opModeIsActive() && runTime.seconds() < 2.0) {
                telemetry.addData("Path", "Leg 2: %4.1f S Elapsed", runTime.seconds());
                telemetry.update();
            }
        // Stop the hardware used in this step even if the step ends early.
        } finally {
            pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
            pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
            pollenShooter.update();
        }

        // Skip the next step if the mode has been stopped.
        if (!opModeIsActive()) {
            return;
        }

        // Start this step and use the cleanup block to stop the hardware afterward.
        try {
            // Drive forward for about one second.
            mecanumDrive.drive(0.3, 0, 0);
            runTime.reset();
            while (opModeIsActive() && runTime.seconds() < 1.0) {
                telemetry.addData("Path", "Leg 3: %4.1f S Elapsed", runTime.seconds());
                telemetry.update();
            }
        // Stop the hardware used in this step even if the step ends early.
        } finally {
            mecanumDrive.drive(0, 0, 0);
        }

        // Skip the next step if the mode has been stopped.
        if (!opModeIsActive()) {
            return;
        }

        telemetry.addData("Path", "Complete");
        telemetry.update();

        // Pause briefly before ending autonomous.
        sleep(1000);
    }
}
