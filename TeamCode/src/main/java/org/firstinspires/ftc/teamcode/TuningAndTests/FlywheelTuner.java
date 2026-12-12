// FlywheelTuner.java — Tests pollen wheel speeds and adjusts the motor's speed-control settings.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import static org.firstinspires.ftc.teamcode.Constants.POLLEN_FAST_SHOOTER_RPM;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp(name = "Pollen Flywheel PIDF Tuner", group = "Tuning")
public class FlywheelTuner extends OpMode {
    // Name of the wheel motor in the robot configuration.
    private static final String MOTOR_NAME = "pollenShooterMotor";
    // Target speeds to try in revolutions per minute.
    private static final double[] RPM_PRESETS = {36.5, POLLEN_FAST_SHOOTER_RPM, 35.5, 37.0, 37.5};
    // The four adjustable speed-control settings.
    private static final String[] GAIN_NAMES = {"P", "I", "D", "F"};
    // Amounts available for each button press to change a setting.
    private static final double[] STEP_SIZES = {0.1, 0.01, 0.001, 0.0001, 1.0};

    private DcMotorEx flywheelMotor;
    // Settings to restore when the tuner ends.
    private PIDFCoefficients originalGains;
    // Working copy of the four speed-control settings.
    private double[] gains;
    // Encoder counts per motor revolution.
    private double ticksPerRev;
    // Current selection in the speed preset list.
    private int rpmPresetIndex;
    // Which speed-control setting will be changed next.
    private int selectedGain;
    // Current selection in the step size list.
    private int stepIndex;
    // Whether the tuner is commanding a wheel speed.
    private boolean running;

    // Connect the wheel motor and save its original speed-control settings.
    @Override
    public void init() {
        flywheelMotor = hardwareMap.get(DcMotorEx.class, MOTOR_NAME);
        flywheelMotor.setPower(0);
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = flywheelMotor.getMotorType().getTicksPerRev();
        originalGains = flywheelMotor.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
        gains = new double[]{originalGains.p, originalGains.i, originalGains.d, originalGains.f};
        telemetry.addData("Motor", "%s (port %d)", MOTOR_NAME, flywheelMotor.getPortNumber());
        telemetry.addData("Encoder ticks/rev", ticksPerRev);
    }

    // Read the controls, apply the selected settings, and show the wheel speed.
    @Override
    public void loop() {
        // Gamepad 1 X stops the wheel and A starts it if the encoder is configured.
        if (gamepad1.xWasPressed()) {
            running = false;
        } else if (gamepad1.aWasPressed() && ticksPerRev > 0) {
            running = true;
        }

        // Gamepad 1 Y chooses the next speed preset.
        if (gamepad1.yWasPressed()) {
            rpmPresetIndex = (rpmPresetIndex + 1) % RPM_PRESETS.length;
        }
        // Gamepad 1 B chooses the next adjustment step size.
        if (gamepad1.bWasPressed()) {
            stepIndex = (stepIndex + 1) % STEP_SIZES.length;
        }
        // D-pad left or right selects which speed-control setting to adjust.
        if (gamepad1.dpadLeftWasPressed()) {
            selectedGain = (selectedGain + GAIN_NAMES.length - 1) % GAIN_NAMES.length;
        }
        if (gamepad1.dpadRightWasPressed()) {
            selectedGain = (selectedGain + 1) % GAIN_NAMES.length;
        }

        // D-pad up or down increases or decreases the selected setting.
        double gainChange = 0;
        if (gamepad1.dpadUpWasPressed()) {
            gainChange += STEP_SIZES[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed()) {
            gainChange -= STEP_SIZES[stepIndex];
        }

        if (!running) {
            flywheelMotor.setPower(0);
        }
        // Apply the new setting and keep it at or above zero.
        if (gainChange != 0) {
            gains[selectedGain] = Math.max(0, gains[selectedGain] + gainChange);
            flywheelMotor.setVelocityPIDFCoefficients(gains[0], gains[1], gains[2], gains[3]);
        }
        double targetRPM = RPM_PRESETS[rpmPresetIndex];
        // Convert RPM to encoder counts per second for the motor controller.
        double targetTicksPerSecond = targetRPM * ticksPerRev / 60;
        if (running) {
            flywheelMotor.setVelocity(targetTicksPerSecond);
        }

        // Report the measured speed and how it compares with the target.
        double velocity = flywheelMotor.getVelocity();
        telemetry.addData("Motor", "%s (port %d)", MOTOR_NAME, flywheelMotor.getPortNumber());
        telemetry.addLine("A: Run | X: Stop | Y: Next RPM preset | B: Change gain step");
        telemetry.addLine("D-pad left/right: Select gain | up/down: Adjust gain");
        telemetry.addData("Selected gain", "%s, step %.4f", GAIN_NAMES[selectedGain], STEP_SIZES[stepIndex]);
        telemetry.addData("PIDF", "P %.4f | I %.4f | D %.4f | F %.4f", gains[0], gains[1], gains[2], gains[3]);
        telemetry.addData("RPM preset", "%d/%d: %.1f (%s)",
                rpmPresetIndex + 1, RPM_PRESETS.length, targetRPM, running ? "running" : "stopped");
        double maxTicksPerSecond = flywheelMotor.getMotorType().getAchieveableMaxTicksPerSecondRounded();
        if (maxTicksPerSecond > 0 && ticksPerRev > 0) {
            telemetry.addData("Speed setting", "%.3f", targetTicksPerSecond / maxTicksPerSecond);
        }
        telemetry.addData("Encoder", "%d ticks, %.1f ticks/sec", flywheelMotor.getCurrentPosition(), velocity);
        if (ticksPerRev > 0) {
            double actualRPM = velocity * 60 / ticksPerRev;
            telemetry.addData("Measured RPM", "%.1f", actualRPM);
            telemetry.addData("RPM error", "%.1f", (running ? targetRPM : 0) - actualRPM);
        } else {
            telemetry.addLine("Select the correct motor type in the Robot Controller configuration.");
        }
    }

    // Stop the wheel and restore the original speed-control settings.
    @Override
    public void stop() {
        if (flywheelMotor != null) {
            flywheelMotor.setPower(0);
            if (originalGains != null) {
                flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, originalGains);
            }
        }
    }
}
