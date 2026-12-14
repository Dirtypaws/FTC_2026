package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous(name = "SwarmMode")
public class SwarmMode extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        BuzzBot bot = new BuzzBot(hardwareMap);
        bot.moveBot(DcMotorSimple.Direction.FORWARD, 1, 1000);
    }
}
