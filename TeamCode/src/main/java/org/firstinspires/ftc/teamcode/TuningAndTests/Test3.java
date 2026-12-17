// Test3.java — Tests direct gate positions and elevator movement on Gamepad 2.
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

// Gamepad 2 commands gate positions directly and controls the elevator.

public class Test3 extends OpMode {
    // Connects to the pollen release gate and its wheel.
    PollenShooter pollenShooter = new PollenShooter();
    // Connects to the nectar release gate and its wheel.
    NectarShooter nectarShooter = new NectarShooter();
    // Controls the elevator and its sorting gates.
    Elevator elevator = new Elevator();



    // Connect the mechanisms used by this test.
    @Override
    public void init(){
        elevator.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        nectarShooter.init(hardwareMap);
    }

    // Use Gamepad 2 to move gates to presets and run the elevator.
    @Override
    public void loop(){
        // Store stopped as the requested pollen wheel mode.
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        // Store stopped as the requested nectar wheel mode.
        nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);

        // B closes the nectar release gate.
        if (gamepad2.bWasPressed()){
            nectarShooter.setNectarServoPos(NECTAR_CLOSED);
        }
        // A opens the nectar release gate.
        if (gamepad2.aWasPressed()){
            nectarShooter.setNectarServoPos(NECTAR_OPEN);
        }

        telemetry.addData("Current Nectar Servo Request Pos", nectarShooter.getNectarServoPos());
        telemetry.addLine("");


        // X opens the pollen release gate.
        if (gamepad2.xWasPressed()){
            pollenShooter.setPollenServoPos(POLLEN_OPEN);
        }
        // Y closes the pollen release gate.
        if (gamepad2.yWasPressed()){
            pollenShooter.setPollenServoPos(POLLEN_CLOSED);
        }

        telemetry.addLine("POLLEN_SHOOTER");
        telemetry.addData("Current Pollen Servo Request Pos", pollenShooter.getPollenServoPos());
        telemetry.addLine("");

        // Elevator
        // Use the left stick to move the elevator and ignore small motions near center.
        double elevatorPower = -gamepad2.left_stick_y;
        if (Math.abs(elevatorPower) < 0.08){
            elevator.setElevatorPower(0);
        }
        else {
            elevator.setElevatorPower(elevatorPower);
        }

        // D-pad right sends the nectar sorting gate to position 0.30.
        if (gamepad2.dpadRightWasPressed()){
            elevator.setNectarSideServoPos(0.30);
        }
        // D-pad left sends the nectar sorting gate to position 0.15.
        if (gamepad2.dpadLeftWasPressed()){
            elevator.setNectarSideServoPos(0.15);
        }

        // D-pad up closes the pollen sorting gate.
        if (gamepad2.dpadUpWasPressed()){
           elevator.setPollenSideServoPos(POLLEN_SIDE_CLOSED);
        }
        // D-pad down opens the pollen sorting gate.
        if(gamepad2.dpadDownWasPressed()){
            elevator.setPollenSideServoPos(POLLEN_SIDE_OPEN);
        }



        // Show both gate positions and elevator power.
        telemetry.addLine("ELEVATOR");
        telemetry.addData("Pollen Side Servo Pos (LEFT)", elevator.getPollenSideServoPos());
        telemetry.addData("Nectar Side Servo Pos (LEFT)", elevator.getNectarSideServoPos());
        telemetry.addData("Right Elevator Servo Power", elevator.getRightElevatorPower());
        telemetry.addData("Left Elevator Servo Power", elevator.getLeftElevatorPower());



    }

    // Put the mechanisms used by this test back into their stopped settings.
    @Override
    public void stop(){
        nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
        // Store stopped as the requested nectar wheel mode.
        nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);
        nectarShooter.update();
        // Store stopped as the requested pollen wheel mode.
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
        pollenShooter.update();
        elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
        elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
        elevator.update();


    }

}
