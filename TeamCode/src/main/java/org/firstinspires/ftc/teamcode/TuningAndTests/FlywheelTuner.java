package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class FlywheelTuner extends OpMode {
    private DcMotorEx flywheelMotor;

    double ticksPerRev;

    double power;
    // RPM
    private double highRPM = 1500;
    private double lowRPM = 900;
    private double curTargetRPM = highRPM;
    private double F = 0;
    private double P = 0;

    private double[] stepSizes = {10.0,1.0,0.1,0.001,0.0001};

    private int stepIndex = 0;

    private String directionState = "Forward";

    @Override
    public void init(){
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "nectarMotor");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        ticksPerRev = flywheelMotor.getMotorType().getTicksPerRev();

        telemetry.addLine("Init Complete");
    }

    @Override
    public void loop(){

        // get all our gamepad commands

        if (gamepad1.right_trigger_pressed){
            if (directionState.equals("Forward")){
                flywheelMotor.setDirection(DcMotor.Direction.REVERSE);
            }
            else{
                flywheelMotor.setDirection(DcMotorSimple.Direction.FORWARD);
            }
        }

        if(gamepad1.yWasPressed()){
            if (curTargetRPM == highRPM){
                curTargetRPM = lowRPM;
            }
            else {
                curTargetRPM = highRPM;
            }
        }

        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed()){
            F -= stepSizes[stepIndex];
        }
        if(gamepad1.dpadRightWasPressed()){
            F += stepSizes[stepIndex];
        }
        if(gamepad1.dpadUpWasPressed()){
            P += stepSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed()){
            P -= stepSizes[stepIndex];
        }

        // set the PIDF coefficients
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        // set velocity
        power = curTargetRPM * ticksPerRev / 60;
        flywheelMotor.setVelocity(power);
        double curRPM = flywheelMotor.getVelocity() / ticksPerRev * 60;
        double error = curTargetRPM - curRPM;

        telemetry.addData("Current Direction (Use Right Trigger)", directionState);
        telemetry.addData("Target RPM", curTargetRPM);
        telemetry.addData("Current RPM", "%.2f", curRPM);
        telemetry.addData("Current Power", "%.2f",power);
        telemetry.addData("Error", "%.2f", curRPM);
        telemetry.addData("Error", "%.2f", error);
        telemetry.addData("Tuning P", "%.4f (DPad U/D)", P);
        telemetry.addData("Tuning F", "%.4f (DPad L/R)", F);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
    }

}
