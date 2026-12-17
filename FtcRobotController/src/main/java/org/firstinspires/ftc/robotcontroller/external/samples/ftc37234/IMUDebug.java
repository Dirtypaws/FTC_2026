package org.firstinspires.ftc.robotcontroller.external.samples.ftc37234;




import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

/**
 * IMU test OpMode.
 * The goal of this OpMode is to read the gyroscope's yaw and output it to the Driver Station.
 *
 * I originally planned on trying to use the accelerometer to get linear acceleration information.
 * After a bit of looking, this doesn't seem to be something that we can do on our hardware (BHI260AP).
 * This Reddit post claims that the Robot Hub is too slow for this to be usable; I don't know how true that is,
 * but it seems to be more trouble than it's worth:
 * https://www.reddit.com/r/FTC/comments/1abkfur/getting_the_linear_acceleration_using_bhi260_imu/
 * @author Zack
 */
@TeleOp(name="IMU Debug")
public class IMUDebug extends OpMode {
    IMU imu;

    @Override
    public void init() {
        imu = hardwareMap.get(IMU.class, "imu");

        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                new Orientation(
                        AxesReference.INTRINSIC,
                        AxesOrder.ZYX,
                        AngleUnit.DEGREES,
                        90, // Todo: Check if this is correct
                        0,
                        -45,
                        0
                )
        ));


        imu.initialize(parameters);
        telemetry.addData("Status", "Initialized");
        telemetry.addData("Yaw", 0.0);
        telemetry.update();
    }

    @Override
    public void loop() {
        YawPitchRollAngles orientation;
        orientation = imu.getRobotYawPitchRollAngles();

        telemetry.addData("Yaw", orientation.getYaw());
        telemetry.update();
    }
}
