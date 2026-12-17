// HelloWorld.java — Shows a simple Driver Station message when the example initializes.
package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Disabled
@Autonomous
public class HelloWorld extends OpMode {

    // Display Hello World when INIT is pressed.
    @Override
    public void init(){
        telemetry.addData("Hello", "World");
    }

    // This example has no repeating actions after START.
    public void loop(){
    }

}
