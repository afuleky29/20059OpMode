package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="20059ShooterEncoderTest", group="Linear Opmode")
public class _20059ShooterEncoderTest extends LinearOpMode {
    private ElapsedTime runtime = new ElapsedTime();

    private DcMotorEx Shooter = null;//namehere//
    private DcMotor Intake = null;

    //map motor to variable
    @Override
    public void runOpMode() {
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        Shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();
        runtime.reset();

        while (opModeIsActive() && (runtime.seconds() < 15)) {
            if (runtime.seconds() >= 1); {
                Shooter.setPower(-1);
                double velocity = Shooter.getVelocity();
                telemetry.addData("Velocity:", velocity);
                telemetry.update();
            }
        }
    }
}

