import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public abstract class Base extends LinearOpMode {
     private static final String LEFT_DRIVE= "left_drive";
     private static final String RIGHT_DRIVE= "right_drive";
    private DcMotor _leftDrive = null;

    public DcMotor get_leftDrive() {
        if(_leftDrive==null) {
            _leftDrive = hardwareMap.get(DcMotor.class, LEFT_DRIVE);
        }
        return _leftDrive;
    }

    private DcMotor _rightDrive = null;

    public DcMotor get_rightDrive() {
        if(_rightDrive==null) {
            _rightDrive = hardwareMap.get(DcMotor.class, RIGHT_DRIVE);
        }
        return _rightDrive;
    }
    public final void updateStatus(String value) {
        telemetry.addData("status", value);
        telemetry.update();
    }
}
