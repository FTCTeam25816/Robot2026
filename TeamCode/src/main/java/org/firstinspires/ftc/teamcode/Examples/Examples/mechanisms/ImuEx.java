// ImuEx.java — Shows how to configure the heading sensor and read the robot's heading.
package org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class ImuEx {
    // Sensor that tells which way the robot is facing.
    private IMU imu;

    // Connect to the sensor and tell it how the hub is mounted.
    public void init(HardwareMap hwMap){
        imu = hwMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
                );

        imu.initialize(new IMU.Parameters(RevOrientation));
    }
    // Read the robot's left or right rotation in the requested units.
    public double getHeading(AngleUnit angleUnit){
        return imu.getRobotYawPitchRollAngles().getYaw(angleUnit);
    }

}
