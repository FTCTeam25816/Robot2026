package org.firstinspires.ftc.teamcode.TuningAndTests;

import static org.firstinspires.ftc.teamcode.Constants.NECTAR_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_SIDE_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_SIDE_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_SIDE_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_SIDE_OPEN;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad1 is for driving and intaking
// Gamepad2 is for sorting and scoring

public class Test3 extends OpMode {
    PollenShooter pollenShooter = new PollenShooter();
    NectarShooter nectarShooter = new NectarShooter();
    Elevator elevator = new Elevator();



    @Override
    public void init(){
        elevator.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        nectarShooter.init(hardwareMap);
    }

    @Override
    public void loop(){
        // Pollen Shooter
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);

        if (gamepad2.bWasPressed()){
            nectarShooter.setNectarServoPos(NECTAR_CLOSED);
        }
        if (gamepad2.aWasPressed()){
            nectarShooter.setNectarServoPos(NECTAR_OPEN);
        }

        telemetry.addData("Current Nectar Servo Request Pos", nectarShooter.getNectarServoPos());
        telemetry.addLine("");


        // Nectar Shooter
        if (gamepad2.xWasPressed()){
            pollenShooter.setPollenServoPos(POLLEN_OPEN);
        }
        if (gamepad2.yWasPressed()){
            pollenShooter.setPollenServoPos(POLLEN_CLOSED);
        }

        telemetry.addLine("POLLEN_SHOOTER");
        telemetry.addData("Current Pollen Servo Request Pos", pollenShooter.getPollenServoPos());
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
            elevator.setNectarSideServoPos(0.30);
        }
        if (gamepad2.dpadLeftWasPressed()){
            elevator.setNectarSideServoPos(0.15);
        }

        if (gamepad2.dpadUpWasPressed()){
           elevator.setPollenSideServoPos(POLLEN_SIDE_CLOSED);
        }
        if(gamepad2.dpadDownWasPressed()){
            elevator.setPollenSideServoPos(POLLEN_SIDE_OPEN);
        }



        telemetry.addLine("ELEVATOR");
        telemetry.addData("Pollen Side Servo Pos (LEFT)", elevator.getPollenSideServoPos());
        telemetry.addData("Nectar Side Servo Pos (LEFT)", elevator.getNectarSideServoPos());
        telemetry.addData("Right Elevator Servo Power", elevator.getRightElevatorPower());
        telemetry.addData("Left Elevator Servo Power", elevator.getLeftElevatorPower());



    }

    @Override
    public void stop(){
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
