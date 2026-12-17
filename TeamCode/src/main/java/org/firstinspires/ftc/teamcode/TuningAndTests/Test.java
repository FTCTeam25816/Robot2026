// Test.java — Tests switching the intake between stopped, fast, and reverse.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Elevator;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.NectarShooter;
import org.firstinspires.ftc.teamcode.mechanisms.PollenShooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp

// Gamepad 1 controls the intake in this test.

public class Test extends OpMode {

    // Controls the two intake rollers.
    Intake intake = new Intake();



    // Connect the mechanisms used by this test.
    @Override
    public void init(){
        intake.init(hardwareMap);
    }

    // Read Gamepad 1 and show what the intake is doing.
    @Override
    public void loop(){

        // Intake
        // A switches between stopped and FAST.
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
        // B switches between stopped and reverse.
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

        // Apply the current intake mode to the rollers.
        intake.update();
        // Show the intake mode and both power settings.
        telemetry.addLine("INTAKE");
        telemetry.addData("Current Intake State", intake.getCurrentIntakeState());
        telemetry.addData("Left Intake Power", intake.getLeftIntakePower());
        telemetry.addData("Right Intake Power", intake.getRightIntakePower());
        telemetry.addLine("");




    }

    // Put the mechanisms used by this test back into their stopped settings.
    @Override
    public void stop(){
        intake.setState(Intake.IntakeState.STOPPED);
        // Apply the current intake mode to the rollers.
        intake.update();

    }

}
