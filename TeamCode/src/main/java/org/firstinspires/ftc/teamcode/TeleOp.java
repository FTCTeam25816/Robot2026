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
    MecanumDrive drive = new MecanumDrive();
    private double forward, strafe, rotate;
    Intake intake = new Intake();
    PollenShooter pollenShooter = new PollenShooter();

    NectarShooter nectarShooter = new NectarShooter();
    Elevator elevator = new Elevator();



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
        // Drive
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        drive.driveFieldRelative(forward, strafe, rotate);


        // Intake
        if (gamepad1.a){
            intake.setState(Intake.IntakeState.FAST);
        }
        else if (gamepad1.a && (gamepad1.right_trigger > 0.1)){
            intake.setState(Intake.IntakeState.REVERSING);
        }
        else {
            intake.setState(Intake.IntakeState.STOPPED);
        }
        intake.update();

        // Pollen Shooter

        // Nectar Shooter

        // Elevator


        //


    }

    @Override
    public void stop(){

        intake.stopIntake();
    }

}
