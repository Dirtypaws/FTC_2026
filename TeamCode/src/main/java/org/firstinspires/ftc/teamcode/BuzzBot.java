package org.firstinspires.ftc.teamcode;

import static androidx.core.math.MathUtils.clamp;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class BuzzBot {
    private double _cannonPower=0.0;

    private boolean _isFiring = false;
    private DcMotor _leftdrive = null;
    private DcMotor _rightdrive = null;
    private DcMotor _throwingWheel= null;

    BuzzBot(HardwareMap hardwareMap) {
        _leftdrive = hardwareMap.get(DcMotor.class, Hardware.LEFT_DRIVE.asString);
        _rightdrive = hardwareMap.get(DcMotor.class, Hardware.RIGHT_DRIVE.asString);
        _throwingWheel = hardwareMap.get(DcMotor.class, Hardware.THROWING_WHEEL.asString);
        _throwingWheel.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public final void moveBot(DcMotorSimple.Direction direction, double power, long time) throws InterruptedException {
        _leftdrive.setDirection(direction);
        _rightdrive.setDirection(direction);

        _leftdrive.setPower(power);
        _rightdrive.setPower(power);

        Thread.sleep(time);

        _leftdrive.setPower(0);
        _rightdrive.setPower(0);
    }
    public final void setCannonPower(double increment){
      double power=_cannonPower+increment;
      _cannonPower=clamp(power,0.0,1.0);
    }
    public final void fire() {
        _throwingWheel.setPower(_isFiring ? 0.0 : _cannonPower);
        _isFiring = !_isFiring;
    }
}
