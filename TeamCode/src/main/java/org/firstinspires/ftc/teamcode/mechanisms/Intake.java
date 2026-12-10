package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.FAST_INTAKE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Constants;

// USING DC MOTORS WITH ENCODERS OR NOT?
// MUST CHECK

public class Intake {
    private DcMotor leftMotor;
    private DcMotor rightMotor;
    private IntakeState currentState = IntakeState.STOPPED;

    public void init(HardwareMap hwMap){
        leftMotor = hwMap.get(DcMotor.class, "leftIntakeMotor");
        rightMotor = hwMap.get(DcMotor.class, "rightIntakeMotor");

        leftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        rightMotor.setDirection(DcMotor.Direction.REVERSE); // Either need to reverse the left or right
        // Confirmed with testing
    }

    public void setIntakePower(double power){
        leftMotor.setPower(power);
        rightMotor.setPower(power);
    }

    public void stopIntake(){
        leftMotor.setPower(0);
        rightMotor.setPower(0);
    }

    // Should change to actual speed if we are connecting encoders
    public double getLeftIntakePower(){
        return leftMotor.getPower();
    }
    public double getRightIntakePower(){
        return rightMotor.getPower();
    }

    public void setState(IntakeState intakeState){
        currentState = intakeState;
    }

    public IntakeState getCurrentIntakeState(){
        return currentState;
    }

    public IntakeState getIntakeState (){
        return currentState;
    }

    public void update(){
        setIntakePower(currentState.power);
    }

    public void changeLeftDirection(String directionState){
        if (directionState.equals("Forward")){
            leftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        }
        else{
            leftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        }
    }

    public void changeRightDirection(String directionState){
        if (directionState.equals("Forward")){
            rightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        }
        else{
            rightMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        }
    }

    public static enum IntakeState{
        FAST (0.8),
        SLOW (0.3),
        REVERSING (-0.5),
        STOPPED (0.0);

        public final double power;
        IntakeState (double power){
            this.power = power;
        }
    }

}


