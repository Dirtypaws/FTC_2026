package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
@TeleOp(name = "Test: ServoTest", group = "Test")
class ServoTest extends LinearOpMode {

    Servo servo;

    @Override
    public void runOpMode() {

        servo = hardwareMap.get(Servo.class, "servo0");

        while(opModeIsActive()){
            servo.setPosition(180);
        }
    }}
