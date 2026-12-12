// Intake.java — Runs the intake rollers, tracks their speed, and stops them if they stall.
package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.Constants.FAST_INTAKE_RPM;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

public class Intake {
    // Normal power limit used outside the driver's FAST boost.
    public static final double MAX_POWER = 0.90;
    // How strongly to correct the difference between target and actual speed.
    private static final double SPEED_KP = 0.25;
    // Fraction of the slower motor's rated speed used as the full-speed reference.
    private static final double TARGET_RPM_SCALE = 0.95;
    // Time to raise the allowed power from zero to its limit.
    private static final double POWER_RAMP_SECONDS = 0.30;
    // Minimum fraction of the target speed that counts as moving.
    private static final double MIN_SPEED_FRACTION = 0.15;
    // Time allowed below minimum speed before shutting down.
    private static final double STALL_TIMEOUT_SECONDS = 0.75;
    // Extra time allowance when the rollers must reverse.
    private static final double REVERSAL_TIMEOUT_SECONDS = 1.25;
    // Speed above which a roller still turning backward counts as a reversal.
    private static final double COASTING_RPM_THRESHOLD = 10.0;

    // The two motor connections also provide speed readings.
    private DcMotorEx leftMotor;
    private DcMotorEx rightMotor;
    // Encoder counts per turn for the left and right motors.
    private double leftTicksPerRev;
    private double rightTicksPerRev;
    // Rated top speeds from the robot configuration.
    private double leftRatedRPM;
    private double rightRatedRPM;
    // Requested roller speed and the two latest measured speeds.
    private double targetRPM;
    private double leftRPM;
    private double rightRPM;
    // Message describing the last speed fault.
    private String speedFault;
    // Track how long power has been ramping up.
    private final ElapsedTime powerRampTimer = new ElapsedTime();
    // Track how long a roller has stayed below minimum speed.
    private final ElapsedTime motionTimer = new ElapsedTime();
    // Current wait limit for a stall or a reversal.
    private double motionTimeoutSeconds = STALL_TIMEOUT_SECONDS;
    // Start with both intake rollers stopped.
    private IntakeState currentState = IntakeState.STOPPED;

    // Find both intake motors and configure them to work together.
    public void init(HardwareMap hwMap){
        leftMotor = hwMap.get(DcMotorEx.class, "leftIntakeMotor");
        rightMotor = hwMap.get(DcMotorEx.class, "rightIntakeMotor");

        // Read the encoders while controlling power directly so we can cap output.
        leftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftTicksPerRev = leftMotor.getMotorType().getTicksPerRev();
        rightTicksPerRev = rightMotor.getMotorType().getTicksPerRev();
        leftRatedRPM = leftMotor.getMotorType().getMaxRPM();
        rightRatedRPM = rightMotor.getMotorType().getMaxRPM();

        // Let the rollers coast after power is cut.
        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        leftMotor.setDirection(DcMotor.Direction.REVERSE); // Either need to reverse the left or right
        // Confirmed with testing
    }

    // Set both motors directly to the same power.
    public void setIntakePower(double power){
        leftMotor.setPower(power);
        rightMotor.setPower(power);
    }

    // Cut power to both rollers.
    public void stopIntake(){
        leftMotor.setPower(0);
        rightMotor.setPower(0);
    }

    // Read the left motor's power setting.
    public double getLeftIntakePower(){
        return leftMotor.getPower();
    }
    // Read the right motor's power setting.
    public double getRightIntakePower(){
        return rightMotor.getPower();
    }

    // Save the new mode and restart the timers when the mode changes.
    public void setState(IntakeState intakeState){
        if (intakeState != currentState) {
            double direction = Math.signum(intakeState.speedFraction);
            // Allow more time if the command or either moving roller needs to reverse.
            boolean changingDirection = direction * currentState.speedFraction < 0
                    || direction * leftRPM < -COASTING_RPM_THRESHOLD
                    || direction * rightRPM < -COASTING_RPM_THRESHOLD;
            motionTimeoutSeconds = changingDirection ? REVERSAL_TIMEOUT_SECONDS : STALL_TIMEOUT_SECONDS;
            powerRampTimer.reset();
            motionTimer.reset();
            if (intakeState != IntakeState.STOPPED) {
                speedFault = null;
            }
        }
        currentState = intakeState;
    }

    // Report the intake's current mode.
    public IntakeState getCurrentIntakeState(){
        return currentState;
    }

    // Report the same mode through this alternate method.
    public IntakeState getIntakeState (){
        return currentState;
    }

    // Run the intake using the default FAST target.
    public void update(){
        update(getSpeedFractionForRPM(FAST_INTAKE_RPM));
    }

    // Run the intake with a custom FAST setting within the normal limit.
    public void update(double fastSpeedFraction){
        updateSpeed(Range.clip(fastSpeedFraction, 0, MAX_POWER));
    }

    // Blend from default FAST speed toward full speed as the trigger is squeezed.
    public void updateWithFastBoost(double trigger) {
        double defaultSpeed = getSpeedFractionForRPM(FAST_INTAKE_RPM);
        double boostedSpeed = defaultSpeed + Range.clip(trigger, 0, 1) * (1.0 - defaultSpeed);
        updateSpeed(boostedSpeed);
    }

    // Read both rollers, check for faults, and apply the required power.
    private void updateSpeed(double fastSpeedFraction) {
        leftRPM = readRPM(leftMotor, leftTicksPerRev);
        rightRPM = readRPM(rightMotor, rightTicksPerRev);
        // When stopped, zero the target and cut power immediately.
        if (currentState == IntakeState.STOPPED) {
            targetRPM = 0;
            stopIntake();
            return;
        }

        // Stop if the configured speeds or sensor readings are invalid.
        if (!isPositiveFinite(leftRatedRPM) || !isPositiveFinite(rightRatedRPM)
                || !Double.isFinite(leftRPM) || !Double.isFinite(rightRPM)) {
            stopOnFault("Check intake motor and encoder configuration");
            return;
        }

        // Use the adjustable target for FAST and preset targets for the other modes.
        double speedFraction = currentState == IntakeState.FAST
                ? fastSpeedFraction : Range.clip(currentState.speedFraction, -MAX_POWER, MAX_POWER);
        double maxPower = Math.abs(speedFraction);
        targetRPM = getRPMForSpeedFraction(speedFraction);
        double direction = Math.signum(targetRPM);
        double minimumRPM = Math.abs(targetRPM) * MIN_SPEED_FRACTION;
        // Count a roller as moving only if it reaches minimum speed in the requested direction.
        boolean leftMoving = direction * leftRPM >= minimumRPM;
        boolean rightMoving = direction * rightRPM >= minimumRPM;
        // Restart the stall timer when both motors are moving as expected.
        if (leftMoving && rightMoving) {
            motionTimer.reset();
            motionTimeoutSeconds = STALL_TIMEOUT_SECONDS;
        } else if (motionTimer.seconds() >= motionTimeoutSeconds) {
            // Name the roller or rollers that failed the speed check.
            String motors = !leftMoving && !rightMoving ? "Both motors" : leftMoving ? "Right motor" : "Left motor";
            stopOnFault(motors + " below minimum RPM. Check encoder direction or jams.");
            return;
        }

        // Raise the power limit gradually, then adjust each motor independently.
        double rampFraction = Math.min(1.0, powerRampTimer.seconds() / POWER_RAMP_SECONDS);
        double powerLimit = maxPower * rampFraction;
        leftMotor.setPower(speedPower(leftRPM, leftRatedRPM, powerLimit));
        rightMotor.setPower(speedPower(rightRPM, rightRatedRPM, powerLimit));
    }

    // Base the target RPM on the slower of the two rated motors.
    public double getRPMForSpeedFraction(double speedFraction) {
        return speedFraction * TARGET_RPM_SCALE * Math.min(leftRatedRPM, rightRatedRPM);
    }

    // Convert a desired RPM to a fraction within the normal power limit.
    public double getSpeedFractionForRPM(double rpm) {
        double fullSpeedRPM = getRPMForSpeedFraction(1.0);
        return isPositiveFinite(fullSpeedRPM) ? Range.clip(rpm / fullSpeedRPM, 0, MAX_POWER) : 0;
    }

    // Report the requested roller speed.
    public double getTargetRPM() {
        return targetRPM;
    }

    // Report the last measured left roller speed.
    public double getLeftRPM() {
        return leftRPM;
    }

    // Report the last measured right roller speed.
    public double getRightRPM() {
        return rightRPM;
    }

    // Report the last speed fault, if one exists.
    public String getSpeedFault() {
        return speedFault;
    }

    // Estimate motor power and correct it using the measured speed.
    private double speedPower(double measuredRPM, double ratedRPM, double powerLimit) {
        double direction = Math.signum(targetRPM);
        double feedforward = Math.abs(targetRPM) / ratedRPM;
        double normalizedError = (Math.abs(targetRPM) - direction * measuredRPM) / ratedRPM;
        return direction * Range.clip(feedforward + SPEED_KP * normalizedError, 0, powerLimit);
    }

    // Convert sensor counts per second to RPM when the sensor scale is valid.
    private static double readRPM(DcMotorEx motor, double ticksPerRev) {
        return isPositiveFinite(ticksPerRev) ? motor.getVelocity() * 60 / ticksPerRev : Double.NaN;
    }

    // Accept only positive values that can be used in speed calculations.
    private static boolean isPositiveFinite(double value) {
        return value > 0 && Double.isFinite(value);
    }

    // Save the fault message and shut off both motors.
    private void stopOnFault(String message) {
        speedFault = message;
        setState(IntakeState.STOPPED);
        targetRPM = 0;
        stopIntake();
    }

    // Choose the next left motor direction from the tuner's current label.
    public void changeLeftDirection(String directionState){
        if (directionState.equals("Forward")){
            leftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        }
        else{
            leftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        }
    }

    // Choose the next right motor direction from the tuner's current label.
    public void changeRightDirection(String directionState){
        if (directionState.equals("Forward")){
            rightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        }
        else{
            rightMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        }
    }

    // Intake modes and their signed speed fractions.
    public static enum IntakeState{
        FAST (1.0),
        SLOW (0.3),
        REVERSING (-0.5),
        STOPPED (0.0);

        // Negative fractions run the rollers in reverse.
        private final double speedFraction;
        // Store the speed fraction for each mode.
        IntakeState (double speedFraction){
            this.speedFraction = speedFraction;
        }
    }

}


