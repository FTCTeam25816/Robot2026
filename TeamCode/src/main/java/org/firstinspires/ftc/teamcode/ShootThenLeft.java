package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@Autonomous
public class ShootThenLeft extends LinearOpMode {

    PollenShooter pollenShooter = new PollenShooter();
    MecanumDrive mecanumDrive = new MecanumDrive();
    private ElapsedTime runTime = new ElapsedTime();

    @Override
    public void runOpMode(){
        mecanumDrive.init(hardwareMap);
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

        mecanumDrive.drive(0.0,-0.3,0);
        runTime.reset();
        while (opModeIsActive() && (runTime.seconds() < 1.0)){
            telemetry.addData("Path", "Leg 3: %4.1f S Elapsed", runTime.seconds());
            telemetry.update();
        }

        mecanumDrive.drive(0,0,0);
        telemetry.addData("Path", "Complete");
        telemetry.update();

        sleep(1000);

    }
}
