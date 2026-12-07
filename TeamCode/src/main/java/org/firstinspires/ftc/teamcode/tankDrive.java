package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
    public class tankDrive extends Drivetrain {
        @Override
        public void runOpMode() {

            initialize();
            mapMotors();

            while (opModeIsActive()) {
                //TankDrive

                float leftPower;
                float rightPower;

                leftPower = gamepad1.left_stick_y;
                rightPower = -gamepad1.right_stick_y;


                motorLeft.setDirection(FORWARD);
                motorRight.setDirection(REVERSE);



                motorLeft.setPower(-leftPower);
                motorRight.setPower(rightPower);
            }
        }
    }

