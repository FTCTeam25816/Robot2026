// Combined.java — Demonstrates reading a touch sensor and controlling a motor.
package org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Combined {
    // Input that reports whether the touch sensor is pressed.
    private DigitalChannel touchSensor;
    // Motor controlled by this example.
    private DcMotor motor;
    // Number of sensor counts per motor revolution.
    private double ticksPerRev;

    // Find the hardware used by this example and configure the motor.
    public void init(HardwareMap hwMap){

        // Touch Sensor
        touchSensor = hwMap.get(DigitalChannel.class, "touch_sensor");
        touchSensor.setMode(DigitalChannel.Mode.INPUT);

        // DC Motor
        motor = hwMap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = motor.getMotorType().getTicksPerRev();
        // Make the motor resist turning when power is cut.
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setDirection(DcMotor.Direction.REVERSE);
    }

    // ------------- Touch Sensor
    // Report a press when the sensor signal is low.
    public boolean getTouchSensorState(){
        return !touchSensor.getState();
    }

    // A high signal means the touch sensor is released.
    public boolean isTouchSensorReleased(){
        return touchSensor.getState();
    }

    // --------------- DC Motor
    // Set speed and direction using a signed power value.
    public void setMotorSpeed(double speed){
        // accepts values from -1.0 to 1.0
        motor.setPower(speed);
    }

    // Convert accumulated encoder counts into motor revolutions.
    public double getMotorRevs(){
        return motor.getCurrentPosition() / ticksPerRev; // normalizes ticks to revolutions
    }

    // Make the motor resist turning at zero power.
    public void setBrakeMode(){
        // Make the motor resist turning when power is cut.
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    // Let the motor coast at zero power.
    public void setFloatMode(){
        // Make the motor resist turning when power is cut.
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    // A separate example that controls the motor without reading the touch sensor.
    public static class DcMotorEx {
        // Motor controlled by this example.
        private DcMotor motor; //
        // Number of sensor counts per motor revolution.
        private double ticksPerRev;

        // Find the hardware used by this example and configure the motor.
        public void init(HardwareMap hwMap){

            motor = hwMap.get(DcMotor.class, "motor");
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            ticksPerRev = motor.getMotorType().getTicksPerRev();
        }

        // Set speed and direction using a signed power value.
        public void setMotorSpeed(double speed){
            // accepts values from -1.0 to 1.0
            // Limit the nested example to half of the requested power.
            motor.setPower(speed/2);
        }

        // Convert accumulated encoder counts into motor revolutions.
        public double getMotorRevs(){
            return motor.getCurrentPosition() / ticksPerRev; // normalizes ticks to revolutions
        }

        // motor.getCurrentPosition() gets the current tick count relative to the encoder zero.
        // It accumulates over time

        // If we had a 2:1 gear ratio, we'd multiply that line of code by 2.
        // It means that the motor turns twice for every one turn of the mechanism

    }
}
