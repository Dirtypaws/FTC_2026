package org.firstinspires.ftc.teamcode;

import static androidx.core.math.MathUtils.clamp;
import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class BuzzBot {
    private double _cannonPower=0.0;

    private boolean _isFiring = false;
    private boolean _isLoading = false;
    private DcMotor _leftDrive = null;
    private DcMotor _rightDrive = null;
    private DcMotor _throwingWheel= null;
    private DcMotor _collector = null;

    BuzzBot(HardwareMap hardwareMap) {
        _leftDrive = hardwareMap.get(DcMotor.class, Hardware.LEFT_DRIVE.asString);
        _rightDrive = hardwareMap.get(DcMotor.class, Hardware.RIGHT_DRIVE.asString);
        _throwingWheel = hardwareMap.get(DcMotor.class, Hardware.THROWING_WHEEL.asString);
        _throwingWheel.setDirection(DcMotorSimple.Direction.FORWARD);
        _collector = hardwareMap.get(DcMotor.class, Hardware.COLLECTOR.asString);
        _collector.setDirection(DcMotorSimple.Direction.FORWARD);
    }
    public void setRightPower(DcMotorSimple.Direction direction,double power){
        _rightDrive.setDirection(direction);
        _rightDrive.setPower(power);
    }
    public void setLeftPower(DcMotorSimple.Direction direction,double power){
        _leftDrive.setDirection(direction);
        _leftDrive.setPower(power);
    }
    public final void moveBot(DcMotorSimple.Direction direction, double power, long time) throws InterruptedException {
        _leftDrive.setDirection(direction);
        _rightDrive.setDirection(direction);

        _leftDrive.setPower(power);
        _rightDrive.setPower(power);

        Thread.sleep(time);

        _leftDrive.setPower(0);
        _rightDrive.setPower(0);
    }
    public final void setCannonPower(double increment){
        double power=_cannonPower+increment;
        _cannonPower=clamp(power,0.0,1.0);
    }
    public final void startFiring() {
        if(!_isFiring){
            _isFiring = true;
            _throwingWheel.setPower(_cannonPower);
        }
    }
    public final void endFiring() {
        if(_isFiring){
            _isFiring = false;
            _throwingWheel.setPower(0);
        }
    }
    public final void startLoading() {
        if(!_isLoading){
            _isLoading = true;
            _collector.setPower(1);
        }
    }
    public final void endLoading() {
        if(_isLoading) {
            _isLoading = false;
            _collector.setPower(0);
        }

    }
}