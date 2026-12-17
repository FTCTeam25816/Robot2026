// IntakeSpeedTuner.java — Finds a useful FAST intake speed for the shared robot settings.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import static org.firstinspires.ftc.teamcode.Constants.FAST_INTAKE_RPM;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Intake.IntakeState;

@TeleOp(name = "Intake Speed Tuner", group = "Tuning")
public class IntakeSpeedTuner extends OpMode {
    // Amount to change the speed setting per button press.
    private static final double SPEED_STEP = 0.01;

    // Controls the two intake rollers.
    private final Intake intake = new Intake();
    // Current test speed as a fraction of rated speed.
    private double speedFraction;

    // Prepare the intake and load its default FAST setting.
    @Override
    public void init() {
        intake.init(hardwareMap);
        speedFraction = intake.getSpeedFractionForRPM(FAST_INTAKE_RPM);
        intake.stopIntake();
    }

    // Adjust the target, run the rollers, and show the measured speeds.
    @Override
    public void loop() {
        // Gamepad 1 D-pad left lowers the speed and right raises it.
        boolean decreasePressed = gamepad1.dpadLeftWasPressed();
        boolean increasePressed = gamepad1.dpadRightWasPressed();
        // Change the setting only when one direction is pressed.
        if (decreasePressed != increasePressed) {
            double adjustedSpeed = speedFraction + (increasePressed ? SPEED_STEP : -SPEED_STEP);
            speedFraction = Range.clip(Math.round(adjustedSpeed * 100) / 100.0, 0, Intake.MAX_POWER);
        }

        // Gamepad 1 X stops the intake and A starts it above zero.
        if (gamepad1.xWasPressed() || speedFraction == 0) {
            intake.setState(IntakeState.STOPPED);
        } else if (gamepad1.aWasPressed()) {
            intake.setState(IntakeState.FAST);
        }

        // Apply the chosen speed to the intake.
        intake.update(speedFraction);

        // Show the controls and the target RPM to copy into Constants.java.
        telemetry.addLine("A: Run | X: Stop");
        telemetry.addLine("D-pad left/right: Change speed setting by 0.01");
        telemetry.addLine("Copy into Constants.java");
        telemetry.addData("FAST_INTAKE_RPM", "%.1f", intake.getRPMForSpeedFraction(speedFraction));
        telemetry.addData("Intake state", intake.getCurrentIntakeState());
        telemetry.addData("Intake RPM", "Target %.0f | Left %.0f | Right %.0f",
                intake.getTargetRPM(), intake.getLeftRPM(), intake.getRightRPM());
        if (intake.getSpeedFault() != null) {
            telemetry.addData("Intake fault", intake.getSpeedFault());
        }
    }

    // Cut power to the rollers when the mode ends.
    @Override
    public void stop() {
        intake.stopIntake();
    }
}
