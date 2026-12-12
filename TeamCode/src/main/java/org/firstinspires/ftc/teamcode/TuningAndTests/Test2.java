// Test2.java — Tests the two release gates, elevator, and sorting gates on Gamepad 2.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad 2 controls the elevator and both pairs of gates in this test.
// Both scoring wheels stay stopped while testing the release gates.

public class Test2 extends OpMode {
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

    // Read Gamepad 2 to test gate movement and the elevator.
    @Override
    public void loop(){
        // Request stopped mode for the pollen wheel.
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        // Request stopped mode for the nectar wheel.
        nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);

        // B opens or closes the nectar release gate.
        if (gamepad2.bWasPressed()){
            if (nectarShooter.getCurrentNectarServoState() == NectarShooter.NectarServoState.CLOSED){
                nectarShooter.setNectarServoState(NectarShooter.NectarServoState.OPEN);
            }
            else if (nectarShooter.getCurrentNectarServoState() == NectarShooter.NectarServoState.OPEN){
                nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
            }
        }
        nectarShooter.update();
        telemetry.addLine("NECTAR_SHOOTER");
        telemetry.addData("Current Nectar Servo State",nectarShooter.getCurrentNectarServoState());
        telemetry.addData("Current Nectar Servo Request Pos", nectarShooter.getNectarServoPos());
        telemetry.addLine("");


        // Y opens or closes the pollen release gate.
        if (gamepad2.yWasPressed()){
            if (pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.CLOSED){
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.OPEN);
            }
            else if (pollenShooter.getCurrentPollenServoState() == PollenShooter.PollenServoState.OPEN){
                pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
            }
        }
        pollenShooter.update();
        telemetry.addLine("POLLEN_SHOOTER");
        telemetry.addData("Current Pollen Servo State",pollenShooter.getCurrentPollenServoState());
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

        // D-pad right opens or closes the pollen sorting gate.
        if (gamepad2.dpadRightWasPressed()){
            if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.CLOSED){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.OPEN);
            }
            else if (elevator.getPollenSideServoState() == Elevator.PollenSideServoState.OPEN){
                elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
            }
        }

        // D-pad left opens or closes the nectar sorting gate.
        if (gamepad2.dpadLeftWasPressed()){
            if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.CLOSED){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.OPEN);
            }
            else if (elevator.getNectarSideServoState() == Elevator.NectarSideServoState.OPEN){
                elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
            }
        }
        // Apply the requested positions to both sorting gates.
        elevator.update();


        // Show the gate positions and elevator power.
        telemetry.addLine("ELEVATOR");
        telemetry.addData("Nectar Side Servo State (RIGHT)", elevator.getNectarSideServoState());
        telemetry.addData("Pollen Side Servo State (LEFT)", elevator.getPollenSideServoState());
        telemetry.addData("Pollen Side Servo Pos (LEFT)", elevator.getPollenSideServoPos());
        telemetry.addData("Nectar Side Servo Pos (LEFT)", elevator.getNectarSideServoPos());
        telemetry.addData("Right Elevator Servo Power", elevator.getRightElevatorPower());
        telemetry.addData("Left Elevator Servo Power", elevator.getLeftElevatorPower());



    }

    // Put the mechanisms used by this test back into their stopped settings.
    @Override
    public void stop(){
        nectarShooter.setNectarServoState(NectarShooter.NectarServoState.CLOSED);
        // Request stopped mode for the nectar wheel.
        nectarShooter.setNectarShooterState(NectarShooter.NectarShooterState.STOPPED);
        nectarShooter.update();
        // Request stopped mode for the pollen wheel.
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
        pollenShooter.update();
        elevator.setNectarSideServoState(Elevator.NectarSideServoState.CLOSED);
        elevator.setPollenSideServoState(Elevator.PollenSideServoState.CLOSED);
        // Apply the requested positions to both sorting gates.
        elevator.update();


    }

}
