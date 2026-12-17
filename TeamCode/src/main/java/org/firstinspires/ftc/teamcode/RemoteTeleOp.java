package org.firstinspires.ftc.teamcode;

import static java.lang.Math.abs;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

// Need decorators (HINT: @)
public class RemoteTeleOp extends OpMode {
    private BuzzBot _buzzBot=null;

    @Override
    public void init() {
        _buzzBot=new BuzzBot(hardwareMap);
    }

    @Override
    public void loop() {
        _buzzBot.setLeftPower(gamepad1.left_stick_y > 0.0? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD, abs(gamepad1.left_stick_y));
        _buzzBot.setRightPower(gamepad1.right_stick_y > 0.0? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD, abs(gamepad1.right_stick_y));
    }
}
