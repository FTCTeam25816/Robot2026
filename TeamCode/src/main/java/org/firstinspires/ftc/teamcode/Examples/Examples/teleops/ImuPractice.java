package org.firstinspires.ftc.teamcode.Examples.Examples.teleops;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms.ImuEx;

@Disabled
public class ImuPractice extends OpMode {

    ImuEx bench = new ImuEx();

    @Override
    public void init(){
        bench.init(hardwareMap);
    }

    @Override
    public void loop(){
        telemetry.addData("Heading", bench.getHeading(AngleUnit.DEGREES));
    }
}
