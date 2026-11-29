package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.mechanisms.Sorters;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad1 is for driving and intaking
// Gamepad2 is for sorting and scoring
public class TeleOp extends OpMode {
    Intake intake = new Intake();
    MecanumDrive drive = new MecanumDrive();
    Shooter shooter = new Shooter();
    Sorters sorters = new Sorters();


    @Override
    public void init(){
        intake.init(hardwareMap);
        drive.init(hardwareMap);
        shooter.init(hardwareMap);
        sorters.init(hardwareMap);
    }

    @Override
    public void loop(){

        if (gamepad1.a){
            intake.fastIntake();
            telemetry.addData("Intake State", "Fast Intake Active");
            telemetry.addData("Left Intake Speed", intake.getLeftIntakeSpeed());
            telemetry.addData("Right Intake Speed", intake.getRightIntakeSpeed());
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
