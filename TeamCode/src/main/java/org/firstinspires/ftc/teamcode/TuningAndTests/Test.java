package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad1 is for driving and intaking
// Gamepad2 is for sorting and scoring

public class Test extends OpMode {

    Intake intake = new Intake();



    @Override
    public void init(){
        intake.init(hardwareMap);
    }

    @Override
    public void loop(){

        // Intake
        if (gamepad1.aWasPressed()){
            if (intake.getCurrentIntakeState() == Intake.IntakeState.STOPPED){
                telemetry.addLine("A was pressed and supposed to change to FAST");
                intake.setState(Intake.IntakeState.FAST);
            }
            else if (intake.getCurrentIntakeState() == Intake.IntakeState.FAST){
                telemetry.addLine("A was pressed and supposed to change to FAST");
                intake.setState(Intake.IntakeState.STOPPED);
            }
        }
        if (gamepad1.bWasPressed()){
            if (intake.getCurrentIntakeState() == Intake.IntakeState.STOPPED){
                telemetry.addLine("A was pressed and supposed to change to REVERSE");
                intake.setState(Intake.IntakeState.REVERSING);
            }
            else if (intake.getCurrentIntakeState() == Intake.IntakeState.REVERSING){
                telemetry.addLine("A was pressed and supposed to change to STOP");
                intake.setState(Intake.IntakeState.STOPPED);
            }
        }

        intake.update();
        telemetry.addLine("INTAKE");
        telemetry.addData("Current Intake State", intake.getCurrentIntakeState());
        telemetry.addData("Left Intake Power", intake.getLeftIntakePower());
        telemetry.addData("Right Intake Power", intake.getRightIntakePower());
        telemetry.addLine("");




    }

    @Override
    public void stop(){
        intake.setState(Intake.IntakeState.STOPPED);
        intake.update();

    }

}
