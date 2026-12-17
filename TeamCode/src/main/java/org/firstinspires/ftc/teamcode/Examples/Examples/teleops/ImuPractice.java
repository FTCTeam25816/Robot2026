// ImuPractice.java — Displays the robot's heading in degrees.
package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms.ImuEx;

@Disabled
public class ImuPractice extends OpMode {

    // Provides access to the practice heading sensor.
    ImuEx bench = new ImuEx();

    // Set up the heading sensor before START.
    @Override
    public void init(){
        bench.init(hardwareMap);
    }

    // Show the latest heading on the Driver Station.
    @Override
    public void loop(){
        telemetry.addData("Heading", bench.getHeading(AngleUnit.DEGREES));
    }
}
