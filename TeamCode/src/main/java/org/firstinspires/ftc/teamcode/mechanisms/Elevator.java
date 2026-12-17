// Elevator.java — Moves game pieces and controls the nectar and pollen sorting gates.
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

    // The two continuous-rotation servos move the elevator together.
    private CRServo rightElevatorServo;
    private CRServo leftElevatorServo;
    // The two position-controlled servos move the sorting gates.
    private Servo nectarSideServo; // the left is the nectar out
    private Servo pollenSideServo;    // the right is the pollen out
    // Reserved for a possible elevator limit switch.
    private DigitalChannel elevatorSensor;

    // Both gates start with a closed request.
    private NectarSideServoState currentNState = NectarSideServoState.CLOSED;
    private PollenSideServoState currentPState = PollenSideServoState.CLOSED;

    // Find both elevator servos and both gate servos by name.
    public void init(HardwareMap hwMap){

        // For Movement
        rightElevatorServo = hwMap.get(CRServo.class, "rightElevatorServo");
        leftElevatorServo = hwMap.get(CRServo.class, "leftElevatorServo");

        // Reverse one mirrored servo so both move the elevator together.
        leftElevatorServo.setDirection(DcMotorSimple.Direction.REVERSE);
        // elevatorMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        // For GATES
        nectarSideServo = hwMap.get(Servo.class, "nectarSideServo");
        pollenSideServo = hwMap.get(Servo.class, "pollenSideServo");

        // Magnetic Limit Switch

       // elevatorSensor = hwMap.get(DigitalChannel.class, "magneticLimitSwitch");
    }


    // Elevator Movement Methods
    // Send the same movement command to both elevator servos.
    public void setElevatorPower(double power){
        rightElevatorServo.setPower(power);
        leftElevatorServo.setPower(power);
    }

    // Gate Methods

    // Set the nectar gate to a specific position.
    public void setNectarSideServoPos(double pos){
        nectarSideServo.setPosition(pos);
    }

    // Set the pollen gate to a specific position.
    public void setPollenSideServoPos(double pos){
        pollenSideServo.setPosition(pos);
    }
    // Move the nectar gate to its calibrated open position.
    public void openNectarSideServo(){
        nectarSideServo.setPosition(NECTAR_SIDE_OPEN);
    }

    // Move the nectar gate to its calibrated closed position.
    public void closeNectarSideServo(){
        nectarSideServo.setPosition(NECTAR_SIDE_CLOSED);
    }

    // Move the pollen gate to its calibrated open position.
    public void openPollenSideServo(){
        pollenSideServo.setPosition(POLLEN_SIDE_OPEN);
    }

    // Move the pollen gate to its calibrated closed position.
    public void closePollenSideServo(){
        pollenSideServo.setPosition(POLLEN_SIDE_CLOSED);
    }

    // Save the requested nectar gate state.
    public void setNectarSideServoState(NectarSideServoState desiredState){
        currentNState = desiredState;
    }

    // Save the requested pollen gate state.
    public void setPollenSideServoState(PollenSideServoState desiredState){
        currentPState = desiredState;
    }

    // Report the requested nectar gate state.
    public NectarSideServoState getNectarSideServoState(){
        return currentNState;
    }

    // Report the requested pollen gate state.
    public PollenSideServoState getPollenSideServoState(){
        return currentPState;
    }

    // Read the last position sent to the nectar gate.
    public double getNectarSideServoPos(){
        return nectarSideServo.getPosition();
    }

    // Read the last position sent to the pollen gate.
    public double getPollenSideServoPos(){
        return pollenSideServo.getPosition();
    }

    // Read the right elevator servo's power setting.
    public double getRightElevatorPower(){
        return rightElevatorServo.getPower();
    }
    // Read the left elevator servo's power setting.
    public double getLeftElevatorPower(){
        return leftElevatorServo.getPower();
    }



    // Move each sorting gate to its requested position.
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

    // The named positions of the nectar sorting gate.
    public static enum NectarSideServoState{
        OPEN,
        CLOSED
    }
    // The named positions of the pollen sorting gate.
    public static enum PollenSideServoState{
        OPEN,
        CLOSED
    }
}


