// PollenPowerTuner.java — Tests pollen wheel speed settings and the release gate.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import static org.firstinspires.ftc.teamcode.Constants.POLLEN_FAST_SHOOTER_RPM;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenServoState;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter.PollenShooterState;

@TeleOp(name = "Pollen Shooter Power Tuner", group = "Tuning")
public class PollenPowerTuner extends OpMode {
    // Amount to change the speed setting per button press.
    private static final double POWER_STEP = 0.01;

    // Controls the pollen scoring wheel and release gate.
    private final PollenShooter pollenShooter = new PollenShooter();
    // Chosen speed as a fraction of the motor's maximum.
    private double targetPower;

    // Connect the wheel and gate and load the default speed setting.
    @Override
    public void init() {
        pollenShooter.init(hardwareMap);
        targetPower = pollenShooter.getPowerForRPM(POLLEN_FAST_SHOOTER_RPM);
        pollenShooter.update();
    }

    // Adjust the speed, run the wheel, and test the gate.
    @Override
    public void loop() {
        // Gamepad 1 D-pad left lowers speed and right raises it.
        boolean decreasePressed = gamepad1.dpadLeftWasPressed();
        boolean increasePressed = gamepad1.dpadRightWasPressed();
        // Apply one speed step when only one direction is pressed.
        if (decreasePressed != increasePressed) {
            double adjustedPower = targetPower + (increasePressed ? POWER_STEP : -POWER_STEP);
            targetPower = Range.clip(Math.round(adjustedPower * 1000) / 1000.0, 0, 1);
        }

        // Gamepad 1 left trigger requests a gate change.
        boolean gateTogglePressed = gamepad1.leftTriggerWasPressed();
        // X or a zero target stops the wheel and closes the gate.
        if (gamepad1.xWasPressed() || targetPower == 0) {
            pollenShooter.setPollenShooterState(PollenShooterState.STOPPED);
            pollenShooter.setPollenServoState(PollenServoState.CLOSED);
        // A starts the wheel speeding up in FAST mode.
        } else if (gamepad1.aWasPressed()) {
            pollenShooter.setPollenShooterState(PollenShooterState.FAST);
        // Allow manual gate movement after the FAST ramp finishes.
        } else if (gateTogglePressed && pollenShooter.isFastRampComplete()) {
            boolean gateOpen = pollenShooter.getCurrentPollenServoState() == PollenServoState.OPEN;
            pollenShooter.setPollenServoState(gateOpen ? PollenServoState.CLOSED : PollenServoState.OPEN);
        }

        // Convert the setting to RPM and update the wheel and gate.
        double targetRPM = pollenShooter.getRPMForPower(targetPower);
        pollenShooter.updateAtRPM(targetRPM);

        // Show the controls and the target RPM to copy into Constants.java.
        telemetry.addLine("A: Run | X: Stop and close gate");
        telemetry.addLine("D-pad left/right: Change speed by 0.01");
        telemetry.addLine("Left trigger: Toggle gate after spin-up ramp");
        telemetry.addLine("Copy into Constants.java");
        telemetry.addData("POLLEN_FAST_SHOOTER_RPM", "%.1f", targetRPM);
        telemetry.addData("Speed setting", "%.3f", targetPower);
        telemetry.addData("Shooter / gate", "%s / %s",
                pollenShooter.getCurrentPollenShooterState(), pollenShooter.getCurrentPollenServoState());
        telemetry.addData("Current speed command", "%.3f", pollenShooter.getPollenPower());
        telemetry.addData("Measured RPM", "%.0f", pollenShooter.getPollenRPM());
    }

    // Stop the wheel and close its gate when the mode ends.
    @Override
    public void stop() {
        pollenShooter.setPollenShooterState(PollenShooterState.STOPPED);
        pollenShooter.setPollenServoState(PollenServoState.CLOSED);
        pollenShooter.update();
    }
}
