package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public abstract class Drivetrain extends LinearOpMode {


    public DcMotor motorLeft;
    public DcMotor motorRight;

    public void mapMotors() {
<<<<<<< Updated upstream
<<<<<<< Updated upstream
        motorLeft = hardwareMap.get(DcMotor.class, "LeftDrive");
        motorRight = hardwareMap.get(DcMotor.class, "RightDrive");
=======
        motorLeft = hardwareMap.get(DcMotor.class, "leftDrive");
        motorRight = hardwareMap.get(DcMotor.class, "rightDrive");
>>>>>>> Stashed changes
=======
        motorLeft = hardwareMap.get(DcMotor.class, "leftDrive");
        motorRight = hardwareMap.get(DcMotor.class, "rightDrive");
>>>>>>> Stashed changes

    }
    public void updateStatus(String value){
        telemetry.addData("Status", value);
        telemetry.update();
    }
    public void initialize() {
        updateStatus("Initializing");
        waitForStart();
        updateStatus("Initialized");
    }
    }
