// TrajectorySegment.java — Wraps a Road Runner drive path as one step in a route.
package org.firstinspires.ftc.teamcode.trajectorysequence.sequencesegment;

import com.acmerobotics.roadrunner.trajectory.Trajectory;

import java.util.Collections;

public final class TrajectorySegment extends SequenceSegment {
    private final Trajectory trajectory;

    // Use the planned path for this step's start, end, and duration.
    public TrajectorySegment(Trajectory trajectory) {
        // Note: Markers are already stored in the `Trajectory` itself.
        // This class should not hold any markers
        super(trajectory.duration(), trajectory.start(), trajectory.end(), Collections.emptyList());
        this.trajectory = trajectory;
    }

    // Return the drive path for the route runner.
    public Trajectory getTrajectory() {
        return this.trajectory;
    }
}
