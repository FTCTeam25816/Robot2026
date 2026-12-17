// MainTeleOp.java — Runs the robot during driver control using both gamepads.
package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Constants.POLLEN_FAST_SHOOTER_RPM;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_MAX_BOOST_POWER;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_MAX_POWER_REDUCTION;
import static org.firstinspires.ftc.teamcode.Constants.TELEOP_TURN_SCALE;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad 1 drives, runs the intake, and manually opens or closes the pollen release gate.
// Gamepad 2 runs the elevator, sorting gates, and pollen wheel.
// The TeamCode readme.md lists each button and what it does.

public class MainTeleOp extends OpMode {
    // How long the gate stays open during an automatic shot.
    private static final double AUTO_SHOOT_GATE_SECONDS = 6.0;
    // How long the wheel has to reach shooting speed.
    private static final double AUTO_SHOOT_SPIN_UP_TIMEOUT_SECONDS = 3.0;
    // The wheel must reach 90 percent of target speed before the gate opens.
    private static final double AUTO_SHOOT_MIN_SPEED_FRACTION = 0.90;
    // Change the FAST speed setting by one percentage point per step.
    private static final double POLLEN_POWER_STEP = 0.01;
    // Minimum time between speed adjustments while the stick is held.
    private static final double POLLEN_ADJUST_INTERVAL_SECONDS = 0.10;
    // Stick movement needed before a speed adjustment starts.
    private static final double POLLEN_STICK_THRESHOLD = 0.50;

    // Create the drive, intake, and pollen scoring controls.
    MecanumDrive drive = new MecanumDrive();
    Intake intake = new Intake();
    PollenShooter pollenShooter = new PollenShooter();
    // Time the spin-up phase first and the open-gate phase second.
    private final ElapsedTime pollenShotTimer = new ElapsedTime();
    // Space out changes to the FAST speed setting.
    private final ElapsedTime pollenAdjustTimer = new ElapsedTime();
    // Keep the original FAST setting so the operator can restore it.
    private double pollenDefaultFastPower;
    // Operator-adjustable FAST speed setting.
    private double pollenFastPower;
    // Track whether an automatic shot is currently running.
    private boolean autoShooting;
    // Remember a spin-up timeout for the Driver Station display.
    private boolean autoShotTimedOut;
    // NectarShooter nectarShooter = new NectarShooter();
    // Create the elevator and sorting gate controls.
    Elevator elevator = new Elevator();



    // Connect the robot mechanisms when the driver presses INIT.
    @Override
    public void init(){
        elevator.init(hardwareMap);
        intake.init(hardwareMap);
        drive.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        // nectarShooter.init(hardwareMap);
    }

    // Reset timers and speed settings when the driver presses START.
    @Override
    public void start(){
        autoShooting = false;
        autoShotTimedOut = false;
        pollenDefaultFastPower = pollenShooter.getPowerForRPM(POLLEN_FAST_SHOOTER_RPM);
        pollenFastPower = pollenDefaultFastPower;
        pollenAdjustTimer.reset();
        drive.resetTurnRamp();
    }

    // Read the controllers and update the robot while the mode is running.
    @Override
    public void loop(){
        // Drive
        // Gamepad 1 uses the left stick to move and the right stick to turn.
        double forward = gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        drive.driveWithTurnRamp(forward, strafe, -gamepad1.right_stick_x, TELEOP_TURN_SCALE);


        // Intake
        // Gamepad 1 uses A to collect, B to stop, and X to reverse the rollers.
        boolean intakeFastPressed = gamepad1.aWasPressed();
        boolean intakeStopPressed = gamepad1.bWasPressed();
        boolean intakeReversePressed = gamepad1.xWasPressed();
        // When several buttons are pressed together, stop takes priority, then reverse.
        if (intakeStopPressed) {
            intake.setState(Intake.IntakeState.STOPPED);
        } else if (intakeReversePressed) {
            intake.setState(Intake.IntakeState.REVERSING);
        } else if (intakeFastPressed) {
            intake.setState(Intake.IntakeState.FAST);
        }

        // Squeezing Gamepad 1's right trigger boosts the intake in FAST mode.
        intake.updateWithFastBoost(gamepad1.right_trigger);
        // Show the intake mode, speed, motor power, and any fault on the Driver Station.
        telemetry.addLine("INTAKE");
        telemetry.addData("Current Intake State", intake.getCurrentIntakeState());
        telemetry.addData("Intake RPM", "Target %.0f | Left %.0f | Right %.0f",
                intake.getTargetRPM(), intake.getLeftRPM(), intake.getRightRPM());
        if (intake.getSpeedFault() != null) {
            telemetry.addData("Intake fault", intake.getSpeedFault());
        }
        telemetry.addData("Left Intake Power", intake.getLeftIntakePower());
        telemetry.addData("Right Intake Power", intake.getRightIntakePower());
        telemetry.addLine("G1: A for FAST; B for STOP; X for REVERSE");
        telemetry.addLine("G1: Hold RIGHT TRIGGER to boost intake in FAST");
        telemetry.addLine("");

        // The nectar scoring wheel controls below are currently disabled.
        /*
        if (gamepad2.rightTriggerWasPressed()){
            if ((nectarShooter.getCurrentNectarShooterState() == NectarShooter.NectarShooterState.IDLE) || (nectarShooter.getCurrentNectarShooterState() == NectarShooter.NectarShooterState.STOPPED)){
                nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.FAST);
            }
            else if (nectarShooter.getCurrentNectarShooterState() == NectarShooter.NectarShooterState.FAST){
                nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.IDLE);
            }
        }

        if(gamepad2.rightBumperWasPressed()){
            nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);
        }


        if (gamepad1.rightTriggerWasPressed()){
            if (nectarShooter.getCurrentNectarServoState() == NectarShooter.NectarServoState.CLOSED){
                nectarShooter.setNectarServoState(NectarShooter.NectarServoState.OPEN);
            }
            else if (nectarShooter.getCurrentNectarServoState() == NectarShooter.NectarServoState.OPEN){
                nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
            }
        }


        nectarShooter.update();
        telemetry.addLine("NECTAR_SHOOTER");
        telemetry.addData("Current Nectar Shooter State",nectarShooter.getCurrentNectarShooterState());
        telemetry.addData("Current Nectar Servo State",nectarShooter.getCurrentNectarServoState());
        telemetry.addData("Current Nectar Servo Request Pos", nectarShooter.getNectarServoPos());
        telemetry.addData("Pollen Power", nectarShooter.getNectarPower());
        telemetry.addLine("G2: RIGHT TRIGGER to toggle between FAST and IDLE");
        telemetry.addLine("G2: RIGHT BUMPER to STOP");
        telemetry.addLine("G1: RIGHT TRIGGER to toggle between CLOSED and OPEN");
        telemetry.addLine("");
         */


        // Pollen Shooter
        // Gamepad 2 moves the right stick up to raise FAST speed and down to lower it.
        double adjustStick = -gamepad2.right_stick_y;
        // Hold the right bumper and click the right stick to restore default FAST speed.
        if (gamepad2.right_bumper && gamepad2.right_stick_button) {
            pollenFastPower = pollenDefaultFastPower;
            pollenAdjustTimer.reset();
        // Restart the adjustment timer when the stick or bumper is released.
        } else if (!gamepad2.right_bumper || Math.abs(adjustStick) < POLLEN_STICK_THRESHOLD) {
            pollenAdjustTimer.reset();
        // Limit how often the setting changes and keep it inside the allowed range.
        } else if (pollenAdjustTimer.seconds() >= POLLEN_ADJUST_INTERVAL_SECONDS) {
            double minPower = Range.clip(pollenDefaultFastPower - POLLEN_MAX_POWER_REDUCTION,
                    0, pollenDefaultFastPower);
            double maxPower = Range.clip(POLLEN_MAX_BOOST_POWER, pollenDefaultFastPower, 1.0);
            double step = Math.copySign(POLLEN_POWER_STEP, adjustStick);
            pollenFastPower = Range.clip(pollenFastPower + step, minPower, maxPower);
            pollenAdjustTimer.reset();
        }
        // Gamepad 2 A starts an automatic shot.
        boolean autoShootPressed = gamepad2.aWasPressed();
        // Gamepad 2 left trigger switches the scoring wheel between FAST and IDLE.
        boolean manualFlywheelPressed = gamepad2.leftTriggerWasPressed();
        // Gamepad 1 left trigger opens or closes the gate during manual control.
        boolean manualGatePressed = gamepad1.leftTriggerWasPressed();
        // Check the requested gate position to track the current shot phase.
        boolean gateOpen = pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.OPEN;
        // Finish an automatic shot once the gate has been open long enough.
        boolean autoShotFinished = autoShooting && gateOpen
                && pollenShotTimer.seconds() >= AUTO_SHOOT_GATE_SECONDS;
        // Translate the adjustable speed setting into revolutions per minute.
        double pollenFastRPM = pollenShooter.getRPMForPower(pollenFastPower);
        // Check whether an automatic shot is still waiting for the wheel to speed up.
        boolean waitingForSpeed = autoShooting && !gateOpen;
        boolean shooterReady = waitingForSpeed
                && pollenShooter.isFastSpeedReady(pollenFastRPM, AUTO_SHOOT_MIN_SPEED_FRACTION);
        // Cancel the shot if the wheel stays too slow for too long.
        boolean spinUpTimedOut = waitingForSpeed && !shooterReady
                && pollenShotTimer.seconds() >= AUTO_SHOOT_SPIN_UP_TIMEOUT_SECONDS;

        // Stop for Gamepad 2 left bumper, a finished shot, or a spin-up timeout.
        if (gamepad2.leftBumperWasPressed() || autoShotFinished || spinUpTimedOut) {
            pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
            // Close the gate when stopping an automatic shot.
            if (autoShooting) {
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
                autoShooting = false;
                autoShotTimedOut = spinUpTimedOut;
            }
        // During an automatic shot, open the gate once the wheel reaches speed.
        } else if (autoShooting) {
            if (shooterReady) {
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.OPEN);
                pollenShotTimer.reset();
            }
        // Start the automatic shot with the wheel speeding up behind a closed gate.
        } else if (autoShootPressed) {
            pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
            pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.FAST);
            autoShooting = true;
            autoShotTimedOut = false;
            pollenShotTimer.reset();
        } else {
            // Switch the wheel from FAST to IDLE or from its current mode to FAST.
            if (manualFlywheelPressed) {
                if (pollenShooter.getCurrentPollenShooterState() == PollenShooter.PollenShooterState.FAST) {
                    pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.IDLE);
                } else {
                    pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.FAST);
                }
            }

            // Move the pollen gate to its opposite position.
            if (manualGatePressed) {
                pollenShooter.setPollenServoState(gateOpen
                        ? PollenShooter.PollenServoState.CLOSED
                        : PollenShooter.PollenServoState.OPEN);
            }
        }
        // Apply the wheel and gate commands, then show their status to the drivers.
        pollenShooter.updateAtRPM(pollenFastRPM);
        telemetry.addLine("POLLEN_SHOOTER");
        telemetry.addData("Pollen FAST RPM", "Target %.1f | Measured %.1f", pollenFastRPM, pollenShooter.getPollenRPM());
        // Tell the operators when wheel speed prevented the shot.
        if (autoShotTimedOut) {
            telemetry.addLine("Auto-shoot canceled: flywheel did not reach speed");
        }
        telemetry.addData("Current Pollen Shooter State",pollenShooter.getCurrentPollenShooterState());
        telemetry.addData("Current Pollen Servo State",pollenShooter.getCurrentPollenServoState());
        telemetry.addData("Current Pollen Servo Request Pos", pollenShooter.getPollenServoPos());
        telemetry.addData("Pollen Power", pollenShooter.getPollenPower());
        telemetry.addLine("G2: LEFT TRIGGER to toggle between FAST and IDLE");
        telemetry.addLine("G2: A to auto shoot");
        telemetry.addLine("G2: Hold RIGHT BUMPER + RIGHT STICK up/down to adjust FAST");
        telemetry.addLine("G2: Hold RIGHT BUMPER + click RIGHT STICK to reset FAST");
        telemetry.addLine("G2: LEFT BUMPER to stop or cancel auto shoot");
        telemetry.addLine("G1: LEFT TRIGGER to toggle between CLOSED and OPEN");
        telemetry.addLine("");

        // Elevator
        // Gamepad 2's left stick moves the elevator.
        double elevatorPower = -gamepad2.left_stick_y;
        // Treat slight stick movement near the center as zero.
        if (Math.abs(elevatorPower) < 0.08){
            elevator.setElevatorPower(0);
        }
        else {
            elevator.setElevatorPower(elevatorPower);
        }

        // Gamepad 2 D-pad right opens or closes the pollen sorting gate.
        if (gamepad2.dpadRightWasPressed()){
            if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.CLOSED){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.OPEN);
            }
            else if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.OPEN){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
            }
        }
        // Gamepad 2 D-pad left opens or closes the nectar sorting gate.
        if (gamepad2.dpadLeftWasPressed()){
            if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.CLOSED){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.OPEN);
            }
            else if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.OPEN){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
            }
        }

        elevator.update();


        // Show the elevator power and gate settings on the Driver Station.
        telemetry.addLine("ELEVATOR");
        telemetry.addData("Nectar Side Servo State (RIGHT)", elevator.getNectarSideServoState());
        telemetry.addData("Pollen Side Servo State (LEFT)", elevator.getPollenSideServoState());
        telemetry.addData("Pollen Side Servo Pos (LEFT)", elevator.getPollenSideServoPos());
        telemetry.addData("Nectar Side Servo Pos (LEFT)", elevator.getNectarSideServoPos());
        telemetry.addData("Right Elevator Servo Power", elevator.getRightElevatorPower());
        telemetry.addData("Left Elevator Servo Power", elevator.getLeftElevatorPower());

        telemetry.addLine("G2: LEFT on DPAD to toggle between CLOSED and OPEN for NECTAR SIDE");
        telemetry.addLine("G2: RIGHT on DPAD to toggle between CLOSED and OPEN for POLLEN SIDE");


    }

    // Stop the drive, intake, elevator, and pollen wheel, then close the gates.
    @Override
    public void stop(){
        drive.drive(0, 0, 0);
        elevator.setElevatorPower(0);
        intake.setState(Intake.IntakeState.STOPPED);
        intake.update();
        // nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
        // nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);
        // nectarShooter.update();
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
        pollenShooter.update();
        elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
        elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
        elevator.update();


    }

}
