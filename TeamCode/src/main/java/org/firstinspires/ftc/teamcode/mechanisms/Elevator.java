package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.NECTAR_SIDE_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_SIDE_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_SIDE_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_SIDE_OPEN;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Elevator {

    // Still need to figure out if we are using a touch sensor or some kind of limit switch

    private CRServo rightElevatorServo;
    private CRServo leftElevatorServo;
    private Servo nectarSideServo; // the left is the nectar out
    private Servo pollenSideServo;    // the right is the pollen out
    private DigitalChannel elevatorSensor;

    private NectarSideServoState currentNState = NectarSideServoState.CLOSED;
    private PollenSideServoState currentPState = PollenSideServoState.CLOSED;

    public void init(HardwareMap hwMap){

        // For Movement
        rightElevatorServo = hwMap.get(CRServo.class, "rightElevatorServo");
        leftElevatorServo = hwMap.get(CRServo.class, "leftElevatorServo");

        leftElevatorServo.setDirection(DcMotorSimple.Direction.REVERSE);
        // elevatorMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        // For GATES
        nectarSideServo = hwMap.get(Servo.class, "nectarSideServo");
        pollenSideServo = hwMap.get(Servo.class, "pollenSideServo");

        // Magnetic Limit Switch

       // elevatorSensor = hwMap.get(DigitalChannel.class, "magneticLimitSwitch");
    }


    // Elevator Movement Methods
    public void setElevatorPower(double power){
        rightElevatorServo.setPower(power);
        leftElevatorServo.setPower(power);
    }

    // Gate Methods

    public void setNectarSideServoPos(double pos){
        nectarSideServo.setPosition(pos);
    }

    public void setPollenSideServoPos(double pos){
        pollenSideServo.setPosition(pos);
    }
    public void openNectarSideServo(){
        nectarSideServo.setPosition(NECTAR_SIDE_OPEN);
    }

    public void closeNectarSideServo(){
        nectarSideServo.setPosition(NECTAR_SIDE_CLOSED);
    }

    public void openPollenSideServo(){
        pollenSideServo.setPosition(POLLEN_SIDE_OPEN);
    }

    public void closePollenSideServo(){
        pollenSideServo.setPosition(POLLEN_SIDE_CLOSED);
    }

    public void setNectarSideServoState(NectarSideServoState desiredState){
        currentNState = desiredState;
    }

    public void setPollenSideServoState(PollenSideServoState desiredState){
        currentPState = desiredState;
    }

    public NectarSideServoState getNectarSideServoState(){
        return currentNState;
    }

    public PollenSideServoState getPollenSideServoState(){
        return currentPState;
    }

    public double getNectarSideServoPos(){
        return nectarSideServo.getPosition();
    }

    public double getPollenSideServoPos(){
        return pollenSideServo.getPosition();
    }

    public double getRightElevatorPower(){
        return rightElevatorServo.getPower();
    }
    public double getLeftElevatorPower(){
        return leftElevatorServo.getPower();
    }



    public void update(){
        switch(currentNState){
            case OPEN:
                openNectarSideServo();
                break;
            case CLOSED:
                closeNectarSideServo();
                break;
        }

        switch(currentPState){
            case OPEN:
                openPollenSideServo();
                break;
            case CLOSED:
                closePollenSideServo();
                break;
        }
    }
    /* Magnetic Limit Switch
    public boolean isElevatorAtBottom(){
        return !elevatorSensor.getState();
    }
     */

    public static enum NectarSideServoState{
        OPEN,
        CLOSED
    }
    public static enum PollenSideServoState{
        OPEN,
        CLOSED
    }
}


