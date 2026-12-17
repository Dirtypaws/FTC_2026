package org.firstinspires.ftc.teamcode;

import static java.lang.Math.abs;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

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
        if (gamepad1.right_bumper) {
            _buzzBot.startLoading();
        } else {
            _buzzBot.endLoading();
        }
        if (gamepad1.right_trigger > 0){
            _buzzBot.startFiring();
        } else {
            _buzzBot.endFiring();
        }
        if (gamepad1.left_bumper) {
            _buzzBot.setCannonPower(0.1);
        }
        if(gamepad1.left_trigger > 0){
            _buzzBot.setCannonPower(-0.1);
        }
    }
}