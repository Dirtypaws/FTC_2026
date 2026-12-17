package org.firstinspires.ftc.robotcontroller.external.samples.ftc37234;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;

/**
 * AprilTag test OpMode.
 * The goal of this OpMode is to test using a camera to get AprilTag data, and use that data to determine the robot's global position.
 *
 *
 * @todo Should we get a coprocessor to use for this? How do we use a coprocessor with the FTC SDK?
 * @todo Maybe just fully port PoseEstimator from WPILib.
 *
 * @author Zack
 */
@TeleOp(name="AprilTag Localization Test")
public class AprilTagTest extends OpMode {

    AprilTagProcessor processor;
    VisionPortal portal;
    WebcamName camera;

    AprilTagProcessor[] allProcessors = new AprilTagProcessor[1];

    @Override
    public void init() {
        camera = hardwareMap.get(WebcamName.class, "Webcam 1");
        processor = AprilTagProcessor.easyCreateWithDefaults();
        allProcessors[0] = processor;

        portal = VisionPortal.easyCreateWithDefaults(camera, allProcessors);

        portal.setProcessorEnabled(processor, true);

        telemetry.addData("Position", "NULL");
        telemetry.update();
    }

    @Override
    public void loop() {
        getLocalizedAprilTagPosition();

        telemetry.addData("Position", String.format("%f %f %f", _aprilTagPosition.x, _aprilTagPosition.y,_aprilTagPosition.z));

        telemetry.update();
    }

    private double _weightsTotal = 0.0; // This is not a common way to do this. I will probably fix this later.
    private Position _aprilTagPosition = new Position();

    /**
     * Uses AprilTag data to get a new position reading.
     * Should approach zero as _weightsTotal increases. Stores position in _aprilTagPosition.
     * @return
     */
    Position getLocalizedAprilTagPosition() {
        // Filled with questionable math and two magic numbers.
        // All of this can almost certainly be optimized.

        // TUNE ME!!!!!!
        final double error1 = 4.0;
        // TUNE ME!!!!!!
        final double error2 = 2.0;


        double x = 0, y = 0, z = 0;
        // We don't use the heading, so we only store the position.
        ArrayList<Position> positions = new ArrayList<Position>();
        // Time that the tag was acquired, in nanoseconds.
        // We don't want to value a hypothetical 5-minute-old reading.
        // Note: Position.acquisitionTime() exists, but I don't know if that is filled by the AprilTagProcessor.
        ArrayList<Long> frameTimes = new ArrayList<Long>();

        ArrayList<AprilTagDetection> detections = processor.getFreshDetections();
        if (detections == null) return null;


        for (AprilTagDetection detection : detections) {
            // Average the positions of the april tag detections.

            if (!(detection instanceof AprilTagSingleDetection)) continue; // Might also be a cluster detection, I guess.
            detection = (AprilTagSingleDetection) detection;

            // @todo This is really annoying. FRC provides Pose3D.plus(), .minus(), etc. Gold star to anyone who makes a wrapper for those.
            Position p = detection.robotPose.getPosition();
            // It's probably not a good idea to use the yaw value from this reading.
            // It's liable to jitter and generally not be very usable, especially with only one camera. This is what the gyroscope is for.
            // FRC did this in 2026 and had lots of issues.

            // This probably has some precision loss, but hopefully it's negligible.
            x += p.x;
            y += p.y;
            z += p.z;

            positions.add(p);

            frameTimes.add(detection.frameAcquisitionNanoTime);
        }

        if (positions.isEmpty()) return null;

        // Find the center
        x /= (double) positions.size();
        y /= (double) positions.size();
        z /= (double) positions.size();

        long now = System.nanoTime();

        // Final position
        double fx = 0, fy = 0, fz = 0;

        // A weight representing how reliable each pose estimation is.
        // WPILib uses a three-component vector representing standard deviations, presumably for a similar purpose to
        // our two error constants. Again, I will work on properly porting this.
        double weightsTotal = 0.0;

        for (int i = 0; i < positions.size(); i++) {
            Position p = positions.get(i);

            double distance = Math.sqrt(
                    (p.x-x)*(p.x-x) +
                    (p.y-y)*(p.y-y) +
                    (p.z-z)*(p.z-z)
            );

            // TUNE ME!!!!!!
            // This formula is vaguely based on the PhotonLib example that FRC used in 2026:
            // https://github.com/OHS-Robotics/Spartobots-2026/blob/northern-lights/src/main/java/com/team4687/frc2026/subsystems/vision/VisionSubsystem.java#L40
            double weight =
                    error1 /
                            (1.0 +
                            Math.pow(error2, (double) ((now-frameTimes.get(i))/10e8)) +
                            distance*distance
                        );


            weightsTotal += weight;
            fx += p.x*weight;
            fy += p.y*weight;
            fz += p.z*weight;
        }

        // Sanity check to avoid zero division, probably hopefully maybe shouldn't happen
        if (weightsTotal == 0) return null;

        fx /= weightsTotal;
        fy /= weightsTotal;
        fz /= weightsTotal;

        _weightsTotal = weightsTotal;
        _aprilTagPosition = new Position(DistanceUnit.METER, fx, fy, fz, now);

        return _aprilTagPosition;
    }
}
