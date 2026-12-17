// OmniMotor.java — Tests the direction and power of the nectar scoring motor.
package org.firstinspires.ftc.teamcode.TuningAndTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class OmniMotor extends OpMode {
    // The connected motor used in this test.
    DcMotor motor1;
    // Reserved for the optional second motor shown in the old test code.
    DcMotor motor2;
    // Displayed direction for the connected motor.
    String motor1DirectionState = "Forward";
    // Direction label reserved for the optional second motor.
    String motor2DirectionState = "Forward";

    // Label for the motor being tested.
    String motorInUse = "motor1";

    // Amounts available for changing power with each button press.
    private double[] stepSizes = {0.1, 0.05, 0.01};

    // Current selection in the adjustment size list.
    private int stepIndex = 0;

    // Power requested for the connected motor.
    public double targetPower = 0.0;

    // Connect the nectar scoring motor as the motor under test.
    @Override
    public void init(){
        motor1 = hardwareMap.get(DcMotor.class,"nectarShooterMotor");
    }

    // Read Gamepad 1 and apply the chosen motor direction and power.
    @Override
    public void loop(){
        // Right trigger changes the motor direction.
        if (gamepad1.rightTriggerWasPressed()){
            if (motor1DirectionState.equals("Forward")){
                motor1DirectionState = "Reverse";
                motor1.setDirection(DcMotorSimple.Direction.REVERSE);
            }
            else {
                motor1DirectionState = "Forward";
                motor1.setDirection(DcMotorSimple.Direction.FORWARD);
            }
        }

        /* if (gamepad1.left_trigger_pressed){
            if (motor2DirectionState.equals("Forward")){
                motor2DirectionState = "Reverse";
                motor2.setDirection(DcMotorSimple.Direction.REVERSE);
            }
            else {
                motor2DirectionState = "Forward";
                motor2.setDirection(DcMotorSimple.Direction.FORWARD);
            }
        } */

        // B cycles through power adjustment sizes.
        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        // D-pad left decreases motor power.
        if (gamepad1.dpadLeftWasPressed()){
            targetPower -= stepSizes[stepIndex];
        }
        // D-pad right increases motor power.
        if(gamepad1.dpadRightWasPressed()){
            targetPower += stepSizes[stepIndex];
        }

        // Hold X to reset the power setting to zero.
        if(gamepad1.x){
            targetPower = 0;
            motor1.setPower(0);
        }

        motor1.setPower(targetPower);

       /* if(gamepad1.rightBumperWasPressed()){
            if(motorInUse.equals("motor1")){
                motorInUse = "motor2";
                motor2.setPower(targetPower);
            }
            else{
                motorInUse = "motor1";
                motor1.setPower(targetPower);
            }
        }
        */


        // Show the direction, power, and adjustment size.
        telemetry.addData("Motor1 Direction State (Right Trigger)", motor1DirectionState);
        telemetry.addData("Target Power (R/L DPad)", targetPower);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
        telemetry.addData("Motor Being Used (Right Bumper to Switch)", motorInUse);
        telemetry.addData("Motor1 Power", motor1.getPower());

    }

    // Cut power to the test motor when the mode ends.
    @Override
    public void stop(){
        motor1.setPower(0);
    }

}
