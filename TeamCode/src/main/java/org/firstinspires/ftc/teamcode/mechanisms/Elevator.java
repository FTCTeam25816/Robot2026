package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_ENTRANCE_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_ENTRANCE_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_EXIT_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_EXIT_OPEN;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Elevator {

    // Still need to figure out if we are using a touch sensor or some kind of limit switch

    private CRServo elevatorServo1;
    private CRServo elevatorServo2;
    private Servo elevatorEntranceServo;
    private Servo elevatorExitServo;
    private DigitalChannel elevatorSensor;

    public void init(HardwareMap hwMap){

        // For Movement
        elevatorServo1 = hwMap.get(CRServo.class, "elevatorMotor1");
        elevatorServo2 = hwMap.get(CRServo.class, "elevatorMotor2");

        // elevatorMotor1.setDirection(DcMotorSimple.Direction.REVERSE);
        // elevatorMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        // For GATES
        elevatorEntranceServo = hwMap.get(Servo.class, "elevatorEntranceServo");
        elevatorExitServo = hwMap.get(Servo.class, "elevatorExitServo");
        elevatorEntranceServo.scaleRange(ELEVATOR_ENTRANCE_OPEN, ELEVATOR_ENTRANCE_CLOSED);
        elevatorExitServo.scaleRange(ELEVATOR_EXIT_OPEN, ELEVATOR_EXIT_CLOSED);

        // Magnetic Limit Swithc

        elevatorSensor = hwMap.get(DigitalChannel.class, "magneticLimitSwitch");
    }


    // Elevator Movement Methods

    public void setElevatorPower(double power){
        elevatorServo1.setPower(power);
        elevatorServo2.setPower(power);
    }
    public void raise(){
        setElevatorPower(0.8);
    }

    public void lower(){
        setElevatorPower(-0.8);
    }

    // Gate Methods
    public void openElevatorEntranceGate(){
        elevatorEntranceServo.setPosition(ELEVATOR_ENTRANCE_OPEN);
    }

    public void closeElevatorEntranceGate(){
        elevatorEntranceServo.setPosition(ELEVATOR_ENTRANCE_CLOSED);
    }

    public void openElevatorExitGate(){
        elevatorExitServo.setPosition(ELEVATOR_EXIT_OPEN);
    }

    public void closeElevatorExitGate(){
        elevatorExitServo.setPosition(ELEVATOR_EXIT_CLOSED);
    }


    // Magnetic Limit Switch
    public boolean isElevatorAtBottom(){
        return !elevatorSensor.getState();
    }
}
