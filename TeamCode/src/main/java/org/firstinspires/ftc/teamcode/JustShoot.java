package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@Autonomous
public class JustShoot extends LinearOpMode {

    PollenShooter pollenShooter = new PollenShooter();
    private ElapsedTime runTime = new ElapsedTime();

    @Override
    public void runOpMode(){

        pollenShooter.init(hardwareMap);
        telemetry.addLine("Ready to Run!");
        telemetry.update();
        waitForStart();

        runTime.reset();
        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.FAST);
        pollenShooter.update();

        while (opModeIsActive() && (runTime.seconds() < 2.0)){
            telemetry.addData("Path", "Leg 1: %4.1f S Elapsed", runTime.seconds());
            telemetry.update();
        }

        pollenShooter.setPollenServoState(PollenShooter.PollenServoState.OPEN);
        pollenShooter.update();
        runTime.reset();

        while (opModeIsActive() && (runTime.seconds() < 2.0)){
            telemetry.addData("Path", "Leg 2: %4.1f S Elapsed", runTime.seconds());
            telemetry.update();
        }

        pollenShooter.setPollenShooterState(PollenShooter.PollenShooterState.STOPPED);
        pollenShooter.setPollenServoState(PollenShooter.PollenServoState.CLOSED);
        pollenShooter.update();
        runTime.reset();
        sleep(1000);

    }
}
