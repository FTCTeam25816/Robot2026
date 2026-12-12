// TouchSensorPractice.java — Shows how a touch sensor reading is displayed on the Driver Station.
package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms.TouchSensorEx;

@Disabled
@TeleOp
public class TouchSensorPractice extends OpMode {

    // Provides access to the practice touch sensor.
    TouchSensorEx bench = new TouchSensorEx();
    // Set up the sensor before START.
    @Override
    public void init(){
        bench.init(hardwareMap);
    }

    // Check the touch sensor and display a message.
    @Override
    public void loop(){
        // This example displays Pressed when the sensor reports released.
        if (bench.isTouchSensorReleased()){
            telemetry.addData("Touch Sensor State", "Pressed!");
        }
        else {
            telemetry.addData("Touch Sensor State", "Not Pressed!");
        }
    }

}
