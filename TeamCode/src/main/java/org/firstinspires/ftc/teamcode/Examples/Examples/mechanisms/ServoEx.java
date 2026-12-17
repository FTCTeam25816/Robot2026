// ServoEx.java — Shows how to control a position servo and a continuous-rotation servo.
package org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class ServoEx {
    // Servo that moves to a selected position.
    private Servo servoPos;
    // Servo that keeps spinning while power is applied.
    private CRServo servoRot;

    // Find both servos in the robot configuration.
    public void init(HardwareMap hwMap){
        servoPos = hwMap.get(Servo.class, "servo_pos");
        // Limit position movement to the upper half of the servo's travel.
        servoPos.scaleRange(0.5,1);
        // Reverse the direction used for position commands.
        servoPos.setDirection(Servo.Direction.REVERSE);

        servoRot = hwMap.get(CRServo.class, "servo_rot");
    }

    // Move the position servo to the requested point in its range.
    public void setServoPos(double angle){
        servoPos.setPosition(angle);
    }

    // Set how fast and in which direction the rotation servo spins.
    public void setServoRot(double power) {
        servoRot.setPower(power);
    }

}
