// MecanumDrive.java — Drives the four wheels to move forward, sideways, or turn.
package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumDrive {

    // Time allowed for the turn command to change by one full unit.
    private static final double TURN_RAMP_SECONDS = 0.30;
    // Current smoothed turn command.
    private double rampedTurn;
    // Time of the previous turn update.
    private long lastTurnUpdateNanos;

    // The four motors that move the robot.
    private DcMotor frontLeftMotor, backLeftMotor, frontRightMotor, backRightMotor;
    // The sensor that reports which way the robot is facing.
    private IMU imu;
    // Connect the four motors and set up the heading sensor.
    public void init(HardwareMap hwMap){

        // MAKE SURE TO CHANGE NAMES
        frontLeftMotor = hwMap.get(DcMotor.class, "frontLeftDriveMotor");
        backLeftMotor = hwMap.get(DcMotor.class, "backLeftDriveMotor");
        frontRightMotor = hwMap.get(DcMotor.class, "frontRightDriveMotor");
        backRightMotor = hwMap.get(DcMotor.class, "backRightDriveMotor");

        // Reverse the left motors to account for their mirrored mounting.
        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);

        // Make the wheels resist rolling when power is cut.
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        // Control wheel power directly without using encoder feedback.
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        imu = hwMap.get(IMU.class, "imu");

        // Tell the heading sensor how the hub is mounted.
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.LEFT
        ); // MUST CHANGE USB ORIENTATION

        imu.initialize(new IMU.Parameters(RevOrientation));
    }


    // Start the smoothed turn command at zero.
    public void resetTurnRamp() {
        rampedTurn = 0;
        lastTurnUpdateNanos = System.nanoTime();
    }

    // Limit how quickly the robot starts, stops, or changes a turn.
    public void driveWithTurnRamp(double forward, double strafe, double turnInput, double turnScale) {
        long now = System.nanoTime();
        double elapsedSeconds = (now - lastTurnUpdateNanos) / 1_000_000_000.0;
        lastTurnUpdateNanos = now;

        // Allow more change when more time has passed since the last update.
        double maxTurnChange = elapsedSeconds / TURN_RAMP_SECONDS;
        double turnChange = turnInput - rampedTurn;
        rampedTurn += Math.max(-maxTurnChange, Math.min(maxTurnChange, turnChange));

        drive(forward, strafe, rampedTurn * turnScale);
    }

    // Robot Oriented Drive
    // Mix forward, sideways, and turning inputs for the four wheels.
    public void drive(double forward, double strafe, double rotate){

        double frontLeftPower = forward + strafe + rotate;
        double backLeftPower = forward - strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backRightPower = forward + strafe - rotate;



        // Start with the normal maximum power of one.
        double maxPower = 1.0;

        /* Constrains all values back down. If pushing all joysticks
        you could be sending a value of one to the forward, strafe, and rotate, meaning you could
        actually give it a power of 3. If you do not clamp it back down to 1, calculations would be
        incorrect
        */

        double maxSpeed = 0.8;
        /* Good for outreach events; you can change max speed to something lower
        like 0.3 so kids don't drive so fast
         */

        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        /*
        Checks which motor has the absolute max power to see what the ratio we need to scale
        everything else down on so we know how fast to send individual ones
         */

        // Keep the wheel power ratios while limiting the overall speed.
        frontLeftMotor.setPower(maxSpeed * (frontLeftPower/maxPower));
        backLeftMotor.setPower(maxSpeed * (backLeftPower/maxPower));
        frontRightMotor.setPower(maxSpeed * (frontRightPower/maxPower));
        backRightMotor.setPower(maxSpeed * (backRightPower / maxPower));
    }

    // Field Oriented Drive
    // Use robot heading so stick directions stay aligned with the field.
    public void driveFieldRelative(double forward, double strafe, double rotate){

        // Gets in terms of polar coordinates
        double theta = Math.atan2(forward, strafe);
        double r = Math.hypot(strafe, forward); // distance

        // Subtract the robot's heading from the intended travel direction.
        theta = AngleUnit.normalizeRadians(theta -
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        // Converts back to Cartesian coordinates (regular)
        double newForward = r * Math.sin(theta);
        double newStrafe = r * Math.cos(theta);

        this.drive(newForward, newStrafe, rotate);
    }

}
