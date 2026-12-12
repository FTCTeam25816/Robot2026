package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad1 is for driving and intaking
// Gamepad2 is for sorting and scoring

public class MainTeleOp extends OpMode {
    MecanumDrive drive = new MecanumDrive();
    private double forward, strafe, rotate;
    Intake intake = new Intake();
    PollenShooter pollenShooter = new PollenShooter();
    // NectarShooter nectarShooter = new NectarShooter();
    Elevator elevator = new Elevator();



    @Override
    public void init(){
        elevator.init(hardwareMap);
        intake.init(hardwareMap);
        drive.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        // nectarShooter.init(hardwareMap);
    }

    @Override
    public void loop(){
        // Drive
        double forward = gamepad1.left_stick_y;
        double strafe = -gamepad1.left_stick_x;
        double rotate = -gamepad1.right_stick_x;

        drive.drive(forward, strafe, rotate);


        // Intake
        if (gamepad1.aWasPressed()){
            intake.setState(Intake.IntakeState.FAST);
        }
        if (gamepad1.bWasPressed()){
            intake.setState(Intake.IntakeState.STOPPED);
        }
        if (gamepad1.xWasPressed()){
            intake.setState(Intake.IntakeState.REVERSING);
        }

        intake.update();
        telemetry.addLine("INTAKE");
        telemetry.addData("Current Intake State", intake.getCurrentIntakeState());
        telemetry.addData("Left Intake Power", intake.getLeftIntakePower());
        telemetry.addData("Right Intake Power", intake.getRightIntakePower());
        telemetry.addLine("G1: A for FAST; B for STOP; X for REVERSE");
        telemetry.addLine("");

        // Nectar Shooter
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
        if (gamepad2.leftTriggerWasPressed()){
            if ((pollenShooter.getCurrentPollenShooterState() == PollenShooter.PollenShooterState.IDLE) || (pollenShooter.getCurrentPollenShooterState() == PollenShooter.PollenShooterState.STOPPED)){
                pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.FAST);
            }
            else if (pollenShooter.getCurrentPollenShooterState() == PollenShooter.PollenShooterState.FAST){
                pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.IDLE);
            }
        }

        if (gamepad2.leftBumperWasPressed()){
            pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        }

        if (gamepad1.leftTriggerWasPressed()){
            if (pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.CLOSED){
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.OPEN);
            }
            else if (pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.OPEN){
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
            }
        }
        pollenShooter.update();
        telemetry.addLine("POLLEN_SHOOTER");
        telemetry.addData("Current Pollen Shooter State",pollenShooter.getCurrentPollenShooterState());
        telemetry.addData("Current Pollen Servo State",pollenShooter.getCurrentPollenServoState());
        telemetry.addData("Current Pollen Servo Request Pos", pollenShooter.getPollenServoPos());
        telemetry.addData("Pollen Power", pollenShooter.getPollenPower());
        telemetry.addLine("G2: LEFT TRIGGER to toggle between FAST and IDLE");
        telemetry.addLine("G2: LEFT BUMPER to STOP");
        telemetry.addLine("G1: LEFT TRIGGER to toggle between CLOSED and OPEN");
        telemetry.addLine("");

        // Elevator
        double elevatorPower = -gamepad2.left_stick_y;
        if (Math.abs(elevatorPower) < 0.08){
            elevator.setElevatorPower(0);
        }
        else {
            elevator.setElevatorPower(elevatorPower);
        }

        if (gamepad2.dpadRightWasPressed()){
            if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.CLOSED){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.OPEN);
            }
            else if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.OPEN){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
            }
        }
        if (gamepad2.dpadLeftWasPressed()){
            if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.CLOSED){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.OPEN);
            }
            else if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.OPEN){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
            }
        }

        elevator.update();


        telemetry.addLine("ELEVATOR");
        telemetry.addData("Nectar Side Servo State (RIGHT)", elevator.getNectarSideServoState());
        telemetry.addData("Pollen Side Servo State (LEFT)", elevator.getPollenSideServoState());
        telemetry.addData("Pollen Side Servo Pos (LEFT)", elevator.getPollenSideServoPos());
        telemetry.addData("Nectar Side Servo Pos (LEFT)", elevator.getNectarSideServoPos());
        telemetry.addData("Right Elevator Servo Power", elevator.getRightElevatorPower());
        telemetry.addData("Left Elevator Servo Power", elevator.getLeftElevatorPower());

        telemetry.addLine("G2: LEFT on DPAD to toggle between CLOSED and OPEN for NECTAR SIDE");
        telemetry.addLine("G2: LEFT on DPAD to toggle between CLOSED and OPEN for POLLEN SIDE");


    }

    @Override
    public void stop(){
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
