package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;

@TeleOp
public class ElevatorTuner extends OpMode {
    Elevator elevator = new Elevator();

    @Override
    public void init(){
        elevator.init(hardwareMap);
    }

    @Override
    public void loop(){
        if (gamepad1.dpad_up){
            if (!elevator.isElevatorAtBottom()){
                elevator.raise();
            }
        }
        if (gamepad1.aWasPressed()){
            elevator.setElevatorPower(0);
        }

    }

}
