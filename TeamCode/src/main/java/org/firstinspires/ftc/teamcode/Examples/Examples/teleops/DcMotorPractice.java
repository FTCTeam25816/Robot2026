// DcMotorPractice.java — Demonstrates motor power, rotation counts, and brake or coast settings.
package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms.Combined;

@Disabled
public class DcMotorPractice extends OpMode {
    // Connects this practice mode to the sensor and motor.
    Combined bench = new Combined();

    // Prepare the practice hardware when INIT is pressed.
    @Override
    public void init(){
        bench.init(hardwareMap);
    }

    // Read the sensor and gamepad while practice mode runs.
    @Override
    public void loop(){
        // Try switching the motor on or off using the touch sensor.
        if (bench.getTouchSensorState()){
            bench.setMotorSpeed(0.5);
        }
        else {
            bench.setMotorSpeed(0);
        }


        // This fixed command overrides the switch-based power above.
        bench.setMotorSpeed(0.5);
        // Display the number of turns reported by the motor encoder.
        telemetry.addData("Motor Revs", bench.getMotorRevs());

        // double motorSpeed = gamepad1.left_stick_y;
        // bench.setMotorSpeed(motorSpeed);

        // Hold Gamepad 1 A to select braking at zero power.
        if (gamepad1.a){
            bench.setBrakeMode();
        }
        // Hold Gamepad 1 B to select coasting at zero power.
        if (gamepad1.b){
            bench.setFloatMode();
        }
    }
}
