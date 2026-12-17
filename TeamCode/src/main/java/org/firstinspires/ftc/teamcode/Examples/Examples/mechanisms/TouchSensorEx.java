// TouchSensorEx.java — Shows how to check whether a touch sensor is pressed or released.
package org.firstinspires.ftc.teamcode.Examples.Examples.mechanisms;

import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TouchSensorEx {
    // Digital input assigned to the touch sensor.
    private DigitalChannel touchSensor;
    // Find the touch sensor and set its port to read input.
    public void init(HardwareMap hwMap){
        touchSensor = hwMap.get(DigitalChannel.class, "touch_sensor");
        touchSensor.setMode(DigitalChannel.Mode.INPUT);
    }

    // A low signal means the button is pressed.
    public boolean isTouchSensorPressed(){
        return !touchSensor.getState();
    }

    // Returns false when pressed and true when not pressed

    // A high signal means the button is released.
    public boolean isTouchSensorReleased(){
        return touchSensor.getState();
    }
}
