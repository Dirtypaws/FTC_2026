import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class SwarmMode extends Base
{

    @Override
    public void runOpMode() throws InterruptedException {
        BuzzBot bot = new BuzzBot(hardwareMap);
        bot.moveBot(DcMotorSimple.Direction.FORWARD, 1, 1000);
    }
}
