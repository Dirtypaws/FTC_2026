import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class BuzzBot {

    private DcMotor _leftdrive = null;
    private DcMotor _rightdrive = null;

    BuzzBot(HardwareMap hardwareMap) {
        _leftdrive = hardwareMap.get(DcMotor.class, Hardware.LEFT_DRIVE.asString);
        _rightdrive = hardwareMap.get(DcMotor.class, Hardware.RIGHT_DRIVE.asString);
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
}