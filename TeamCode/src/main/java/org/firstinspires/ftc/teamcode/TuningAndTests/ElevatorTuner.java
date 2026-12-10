package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;

@TeleOp
public class ElevatorTuner extends OpMode {
    Elevator elevator = new Elevator();
    double elevatorPower;

    @Override
    public void init(){
        elevator.init(hardwareMap);
    }

    @Override
    public void loop(){
        elevatorPower = -gamepad1.right_stick_y;
        if (Math.abs(elevatorPower) < 0.08){
            elevatorPower = 0.03;
        }
        if(gamepad1.xWasPressed()){
            elevatorPower += 0.01;
        }
        if(gamepad1.yWasPressed()){
            elevatorPower -= 0.01;
        }
        elevator.setElevatorPower(elevatorPower);
        telemetry.addData("Target Elevator Power (Right Joystick Up/Down)", elevatorPower);
    }

}
