package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_ENTRANCE_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_ENTRANCE_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_EXIT_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.ELEVATOR_EXIT_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.NECTAR_OPEN;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_CLOSED;
import static org.firstinspires.ftc.teamcode.Constants.POLLEN_OPEN;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Sorters {
    private Servo nectarServo;
    private Servo pollenServo;
    private Servo elevatorEntranceServo;
    private Servo elevatorExitServo;

    public void init (HardwareMap hwMap) {
        nectarServo = hwMap.get(Servo.class, "nectarServo");
        pollenServo = hwMap.get(Servo.class, "pollenServo");
        elevatorEntranceServo = hwMap.get(Servo.class, "elevatorEntranceServo");
        elevatorExitServo = hwMap.get(Servo.class, "elevatorExitServo");

        // nectarServo.setDirection(Servo.Direction.REVERSE);
        // pollenServo.setDirection(Servo.Direction.REVERSE);
        // elevatorEntranceServo.setDirection(Servo.Direction.REVERSE);
        // elevatorExitServo.setDirection(Servo.Direction.REVERSE);

        // A range from 0.0 to 1.0, representing 0 to 180˚
        // Must change these values!
        nectarServo.scaleRange(NECTAR_OPEN, NECTAR_CLOSED);
        pollenServo.scaleRange(POLLEN_OPEN, POLLEN_OPEN);
        elevatorEntranceServo.scaleRange(ELEVATOR_ENTRANCE_OPEN, ELEVATOR_ENTRANCE_CLOSED);
        elevatorExitServo.scaleRange(ELEVATOR_EXIT_OPEN, ELEVATOR_EXIT_CLOSED);
    }

    public void openNectarGate(){
        nectarServo.setPosition(NECTAR_OPEN);
    }

    public void closeNectarGate(){
        nectarServo.setPosition(NECTAR_CLOSED);
    }

    public void openPollenGate(){
        pollenServo.setPosition(POLLEN_OPEN);
    }

    public void closePollenGate(){
        pollenServo.setPosition(POLLEN_CLOSED);
    }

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

}
