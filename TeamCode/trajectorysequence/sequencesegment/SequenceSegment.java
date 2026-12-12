// SequenceSegment.java — Stores the timing, endpoints, and scheduled actions common to every route step.
package org.firstinspires.ftc.teamcode.trajectorysequence.sequencesegment;

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.trajectory.TrajectoryMarker;

import java.util.ArrayList;
import java.util.List;

public abstract class SequenceSegment {
    private final double duration;
    private final Pose2d startPose;
    private final Pose2d endPose;
    private final List<TrajectoryMarker> markers;

    // Save the details shared by a drive path, turn, or wait.
    protected SequenceSegment(
            double duration,
            Pose2d startPose, Pose2d endPose,
            List<TrajectoryMarker> markers
    ) {
        this.duration = duration;
        this.startPose = startPose;
        this.endPose = endPose;
        this.markers = new ArrayList<>(markers);
    }

    // Report how long this step is scheduled to take.
    public double getDuration() {
        return this.duration;
    }

    // Report where the robot starts and which way it faces.
    public Pose2d getStartPose() {
        return startPose;
    }

    // Report where the robot finishes and which way it faces.
    public Pose2d getEndPose() {
        return endPose;
    }

    // Return the actions scheduled to run during this step.
    public List<TrajectoryMarker> getMarkers() {
        return markers;
    }
}
