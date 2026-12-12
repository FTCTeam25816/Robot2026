// TrajectorySequence.java — Stores an ordered route made of drive paths, turns, and waits.
package org.firstinspires.ftc.teamcode.trajectorysequence;

import com.acmerobotics.roadrunner.geometry.Pose2d;

import org.firstinspires.ftc.teamcode.trajectorysequence.sequencesegment.SequenceSegment;

import java.util.Collections;
import java.util.List;

public class TrajectorySequence {
    private final List<SequenceSegment> sequenceList;

    // Store the route steps after checking that at least one exists.
    public TrajectorySequence(List<SequenceSegment> sequenceList) {
        if (sequenceList.size() == 0) throw new EmptySequenceException();

        this.sequenceList = Collections.unmodifiableList(sequenceList);
    }

    // Return the position and heading at the beginning of the route.
    public Pose2d start() {
        return sequenceList.get(0).getStartPose();
    }

    // Return the position and heading at the end of the route.
    public Pose2d end() {
        return sequenceList.get(sequenceList.size() - 1).getEndPose();
    }

    // Add up the planned time for every step.
    public double duration() {
        double total = 0.0;

        for (SequenceSegment segment : sequenceList) {
            total += segment.getDuration();
        }

        return total;
    }

    // Return the step at the requested place in the route.
    public SequenceSegment get(int i) {
        return sequenceList.get(i);
    }

    // Report the number of steps in the route.
    public int size() {
        return sequenceList.size();
    }
}
