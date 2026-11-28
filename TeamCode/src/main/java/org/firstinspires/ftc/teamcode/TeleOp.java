package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class TeleOp extends OpMode {
    Intake intake = new Intake();

    @Override
    public void init(){
        intake.init(hardwareMap);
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



    }

    @Override
    public void stop(){
        intake.stopIntake();
    }

}
