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

    public void init(HardwareMap hwMap){

        // For Movement
        rightElevatorServo = hwMap.get(CRServo.class, "rightElevatorServo");
        leftElevatorServo = hwMap.get(CRServo.class, "leftElevatorServo");

        // elevatorMotor1.setDirection(DcMotorSimple.Direction.REVERSE);
        // elevatorMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        // For GATES
        nectarSideServo = hwMap.get(Servo.class, "nectarSideServo");
        pollenSideServo = hwMap.get(Servo.class, "pollenSideServo");
        nectarSideServo.scaleRange(NECTAR_SIDE_OPEN, NECTAR_SIDE_CLOSED);
        pollenSideServo.scaleRange(POLLEN_SIDE_OPEN, POLLEN_SIDE_CLOSED);

        // Magnetic Limit Swithc

       // elevatorSensor = hwMap.get(DigitalChannel.class, "magneticLimitSwitch");
    }


    // Elevator Movement Methods
    public void setElevatorPower(double power){
        rightElevatorServo.setPower(power);
        leftElevatorServo.setPower(power);
    }
    public void raise(){
        setElevatorPower(0.8);
    }

    public void lower(){
        setElevatorPower(-0.8);
    }

    // Gate Methods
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


    // Magnetic Limit Switch
    public boolean isElevatorAtBottom(){
        return !elevatorSensor.getState();
    }
}
