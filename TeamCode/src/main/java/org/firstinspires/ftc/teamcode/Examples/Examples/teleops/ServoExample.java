// ServoExample.java — Demonstrates using Gamepad 1 to move two kinds of servo.
package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms.ServoEx;
@Disabled
@TeleOp
public class ServoExample extends OpMode {

    // Controls the two practice servos.
    ServoEx bench = new ServoEx();

    // Connect the practice servos before START.
    @Override
    public void init(){
        bench.init(hardwareMap);
    }

    // Full left is 0, full right is 1.0
    // Update both servos from Gamepad 1 buttons.
    @Override
    public void loop(){
        // Hold A to select one end of the position range and release for the other end.
        if(gamepad1.a){
            bench.setServoPos(0);
        }
        else {
            bench.setServoPos(1.0);
        }

        // Hold B to spin the continuous-rotation servo and release to stop.
        if(gamepad1.b){
            bench.setServoRot(1.0);
        }
        else{
            bench.setServoRot(0);
        }

    }
}
