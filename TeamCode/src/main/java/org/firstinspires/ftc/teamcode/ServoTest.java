package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous
public class ServoTest extends LinearOpMode {

    @Override
    public void waitForStart() {
        super.waitForStart();
    }

    Servo servo;
    double position =  0;

    @Override
    public void runOpMode() {

        servo = hardwareMap.get(Servo.class, "servo0");

        while(opModeIsActive()){
            position = position + 0.0027;
            servo.setPosition(position);
            sleep(500);
        }
    }}
