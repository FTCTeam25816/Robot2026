package org.firstinspires.ftc.teamcode;

public class Constants {

    // Intake Constants
    public static final double FAST_INTAKE = 0.8;
    public static final double SLOW_INTAKE = 0.3;

    public static enum IntakeState{
        FAST (0.8),
        SLOW (0.3),
        REVERSING (-0.5),
        STOPPED (0.0);

        public final double power;
        IntakeState (double power){
            this.power = power;
        }
    }


    // Shooter Constants
    public static final double toleranceRPM = 100;
    public static final double FAST_SHOOTER = 1500;
    public static final double IDLE_RPM = 900;

    // Gate Constants

    public static final double NECTAR_OPEN = 0;
    public static final double NECTAR_CLOSED = 0;
    public static final double POLLEN_OPEN = 0;
    public static final double POLLEN_CLOSED = 0;
    public static final double ELEVATOR_ENTRANCE_OPEN = 0;
    public static final double ELEVATOR_ENTRANCE_CLOSED = 0;
    public static final double ELEVATOR_EXIT_OPEN = 0;
    public static final double ELEVATOR_EXIT_CLOSED = 0;


    // Elevator Constants


}
