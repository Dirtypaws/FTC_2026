import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class SwarmMode extends Base
{

    @Override
    public void runOpMode() throws InterruptedException {
        BuzzBot bot = new BuzzBot(hardwareMap);
        updateStatus("Initializing...  ");
        waitForStart();
        updateStatus("Initialization complete!");

        DcMotor leftDrive = get_leftDrive();
        DcMotor rightDrive = get_rightDrive();
        //Good job Carter
        leftDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        rightDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        rightDrive.setPower(1);
        leftDrive.setPower(1);
        wait(667);
        rightDrive.setPower(0);
        leftDrive.setPower(0);
    }
}
