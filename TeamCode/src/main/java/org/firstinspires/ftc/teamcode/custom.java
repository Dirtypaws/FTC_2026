package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;



public abstract class custom extends LinearOpMode {

    DcMotor leftDrive = hardwareMap.get(DcMotor.class, "left_drive");
    DcMotor rightDrive = hardwareMap.get(DcMotor.class, "right_drive");

    /*@Override
    public void runOpMode() throws InterruptedException {
    leftDrive.setPower(0.90);
     */
    }

