// ElevatorTuner.java — Tests elevator movement and displays the requested power.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;

@TeleOp
public class ElevatorTuner extends OpMode {
    // Controls the practice elevator.
    Elevator elevator = new Elevator();
    // Current movement power requested by the stick.
    double elevatorPower;

    // Connect both elevator drive servos and sorting gates.
    @Override
    public void init(){
        elevator.init(hardwareMap);
    }

    // Read Gamepad 1 and send the requested elevator power.
    @Override
    public void loop(){
        elevatorPower = -gamepad1.right_stick_y;
        // Use five percent power when the stick is close to center.
        if (Math.abs(elevatorPower) < 0.08){
            elevatorPower = 0.05;
        }
        elevator.setElevatorPower(elevatorPower);
        // Show the requested power on the Driver Station.
        telemetry.addData("Target Elevator Power (Right Joystick Up/Down)", elevatorPower);
    }

}
