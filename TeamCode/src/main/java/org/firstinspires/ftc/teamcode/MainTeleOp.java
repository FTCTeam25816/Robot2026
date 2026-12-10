package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;



// Gamepad1 is for driving and intaking
// Gamepad2 is for sorting and scoring
@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class MainTeleOp extends OpMode {
    MecanumDrive drive = new MecanumDrive();
    private double forward, strafe, rotate;
    Intake intake = new Intake();
    PollenShooter pollenShooter = new PollenShooter();
    NectarShooter nectarShooter = new NectarShooter();
    Elevator elevator = new Elevator();



    @Override
    public void init(){
        elevator.init(hardwareMap);
        intake.init(hardwareMap);
        drive.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        nectarShooter.init(hardwareMap);
    }

    @Override
    public void loop(){
        // Drive
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        drive.driveFieldRelative(forward, strafe, rotate);


        // Intake
        if (gamepad1.aWasPressed()){
            if (intake.getCurrentIntakeState() == Intake.IntakeState.STOPPED){
                intake.setState(Intake.IntakeState.FAST);
            }
            if (intake.getCurrentIntakeState() == Intake.IntakeState.FAST){
                intake.setState(Intake.IntakeState.STOPPED);
            }
        }
        if (gamepad1.bWasPressed()){
            if (intake.getCurrentIntakeState() == Intake.IntakeState.STOPPED){
                intake.setState(Intake.IntakeState.REVERSING);
            }
            if (intake.getCurrentIntakeState() == Intake.IntakeState.REVERSING){
                intake.setState(Intake.IntakeState.STOPPED);
            }
        }

        intake.update();
        telemetry.addLine("INTAKE");
        telemetry.addData("Current Intake State", intake.getCurrentIntakeState());
        telemetry.addData("Left Intake Power", intake.getLeftIntakePower());
        telemetry.addData("Right Intake Power", intake.getRightIntakePower());
        telemetry.addLine(" ");

        // Pollen Shooter
        if (gamepad2.aWasPressed()){
            if (nectarShooter.getCurrentNectarShooterState() == NectarShooter.NectarShooterState.IDLE){
                nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.FAST);
            }
            if (nectarShooter.getCurrentNectarShooterState() == NectarShooter.NectarShooterState.FAST){
                nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.IDLE);
            }
        }

        if (gamepad2.bWasPressed()){
            if (nectarShooter.getCurrentNectarServoState() == NectarShooter.NectarServoState.CLOSED){
                nectarShooter.setNectarServoState(NectarShooter.NectarServoState.OPEN);
            }
            if (nectarShooter.getCurrentNectarServoState() == NectarShooter.NectarServoState.OPEN){
                nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
            }
        }
        nectarShooter.update();
        telemetry.addLine("NECTAR_SHOOTER");
        telemetry.addData("Current Nectar Shooter State",nectarShooter.getCurrentNectarShooterState());
        telemetry.addData("Current Nectar Servo State",nectarShooter.getCurrentNectarServoState());
        telemetry.addData("Nectar Servo Requested Pos", nectarShooter.getNectarServoPos());
        telemetry.addData("Pollen Power", nectarShooter.getNectarPower());
        telemetry.addLine(" ");

        // Nectar Shooter
        if (gamepad2.xWasPressed()){
            if (pollenShooter.getCurrentPollenShooterState() == PollenShooter.PollenShooterState.IDLE){
                pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.FAST);
            }
            if (pollenShooter.getCurrentPollenShooterState() == PollenShooter.PollenShooterState.FAST){
                pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.IDLE);
            }
        }

        if (gamepad2.yWasPressed()){
            if (pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.CLOSED){
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.OPEN);
            }
            if (pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.OPEN){
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
            }
        }
        pollenShooter.update();
        telemetry.addLine("POLLEN_SHOOTER");
        telemetry.addData("Current Pollen Shooter State",pollenShooter.getCurrentPollenShooterState());
        telemetry.addData("Current Pollen Servo State",pollenShooter.getCurrentPollenServoState());
        telemetry.addData("Pollen Servo Requested Pos", pollenShooter.getPollenServoPos());
        telemetry.addData("Pollen Power", pollenShooter.getPollenPower());
        telemetry.addLine(" ");

        // Elevator
        double elevatorPower = -gamepad2.right_stick_y;
        if (Math.abs(elevatorPower) > 0.08){
            elevator.setElevatorPower(elevatorPower);
        }

        if (gamepad2.dpadRightWasPressed()){
            if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.CLOSED){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.OPEN);
            }
            if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.OPEN){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
            }
        }
        if (gamepad2.dpadLeftWasPressed()){
            if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.CLOSED){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.OPEN);
            }
            if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.OPEN){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
            }
        }

        elevator.update();


        telemetry.addLine("ELEVATOR");
        telemetry.addData("Nectar Side Servo State (RIGHT)", elevator.getNectarSideServoState());
        telemetry.addData("Nectar Side Servo Requested Pos", elevator.getNectarSideServoPos());
        telemetry.addData("Pollen Side Servo State (LEFT)", elevator.getPollenSideServoState());
        telemetry.addData("Pollen Side Servo Requested Pos", elevator.getPollenSideServoPos());
        telemetry.addData("Right Elevator Servo Power", elevator.getRightElevatorPower());
        telemetry.addData("Left Elevator Servo Power", elevator.getLeftElevatorPower());



    }

    @Override
    public void stop(){
        intake.setState(Intake.IntakeState.STOPPED);
        intake.update();
        nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
        nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);
        nectarShooter.update();
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
        pollenShooter.update();
        elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
        elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
        elevator.update();


    }

}
