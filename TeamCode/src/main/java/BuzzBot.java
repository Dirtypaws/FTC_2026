
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class BuzzBot {

    private DcMotor _leftdrive = null;
    private DcMotor _rightdrive = null;
    BuzzBot(HardwareMap hardwareMap){
        _leftdrive = hardwareMap.get(DcMotor.class, Hardware.LEFT_DRIVE.asString);
        _rightdrive = hardwareMap.get(DcMotor.class, Hardware.RIGHT_DRIVE.asString);
    }
}
