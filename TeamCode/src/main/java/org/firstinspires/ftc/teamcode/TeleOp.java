package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad1 is for driving and intaking
// Gamepad2 is for sorting and scoring

public class TeleOp extends OpMode {
    Elevator elevator = new Elevator();
    Intake intake = new Intake();
    MecanumDrive drive = new MecanumDrive();

    PollenShooter pollenShooter = new PollenShooter();

    NectarShooter nectarShooter = new NectarShooter();



    @Override
    public void init(){
        elevator.init(hardwareMap);
        intake.init(hardwareMap);
        drive.init(hardwareMap);
        pollenShooter.init(hardwareMap);
        nectarShooter.init(hardwareMap);
    }

    @Override
    public void loop(){

        if (gamepad1.a){
            intake.fastIntake();
            telemetry.addData("Intake State", "Fast Intake Active");
            telemetry.addData("Left Intake Speed", intake.getLeftIntakePower());
            telemetry.addData("Right Intake Speed", intake.getRightIntakePower());
        }
        else {
            intake.stopIntake();
            telemetry.addData("Intake State", "Stopped");
        }

        if (gamepad2.a){

        }

    }

    @Override
    public void stop(){

        intake.stopIntake();
    }

}
