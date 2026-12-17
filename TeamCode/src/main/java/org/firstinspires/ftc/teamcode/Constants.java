// Constants.java — Holds shared settings for driving, the intake, scoring wheels, and gates.
package org.firstinspires.ftc.teamcode;

public class Constants {

    // Drive Constants
    // Multiplier that limits turning speed in driver-controlled mode.
    public static final double TELEOP_TURN_SCALE = 0.75;

    // Intake Constants
    // Default FAST intake speed in revolutions per minute.
    public static final double FAST_INTAKE_RPM = 51.3;
    // Fraction listed for slow intake.
    public static final double SLOW_INTAKE = 0.3;



    // Shooter Constants
    // Allowed difference between requested and measured RPM.
    public static final double toleranceRPM = 30;
    // General FAST scoring wheel speed setting in RPM.
    public static final double FAST_SHOOTER_RPM = 1500;
    // General idle speed setting in RPM.
    public static final double IDLE_RPM = 900;

    // public static final double POLLEN_IDLE_POWER = 0.1;
    // Time to raise the pollen wheel from zero to its FAST speed.
    public static final double POLLEN_FAST_RAMP_SECONDS = 0.50;
    // Default pollen wheel speed in FAST mode.
    public static final double POLLEN_FAST_SHOOTER_RPM = 36.0;
    // Upper limit for adjusting the FAST speed fraction.
    public static final double POLLEN_MAX_BOOST_POWER = 1.0;
    // Largest allowed reduction from the default FAST speed fraction.
    public static final double POLLEN_MAX_POWER_REDUCTION = 0.15;
    // Motor power used in nectar IDLE mode.
    public static final double NECTAR_IDLE_POWER = 0.1;
    // Motor power used in nectar FAST mode.
    public static final double NECTAR_FAST_SHOOTER_POWER = 0.5;

    // Gate Constants

    // Nectar release gate's open position.
    public static final double NECTAR_OPEN = 0.56; // forward
    // Nectar release gate's closed position.
    public static final double NECTAR_CLOSED = 0.73;
    // Pollen release gate's open position.
    public static final double POLLEN_OPEN = 0.43; // forward?
    // Pollen release gate's closed position.
    public static final double POLLEN_CLOSED = 0.28;
    // Pollen sorting gate's closed position.
    public static final double POLLEN_SIDE_CLOSED = 0.77; // forward
    // Pollen sorting gate's open position.
    public static final double POLLEN_SIDE_OPEN = 0.47;
    // Nectar sorting gate's closed position.
    public static final double NECTAR_SIDE_CLOSED = 0.14; //forward
    // Nectar sorting gate's open position.
    public static final double NECTAR_SIDE_OPEN = 0.46;


    // Elevator Constants


}
