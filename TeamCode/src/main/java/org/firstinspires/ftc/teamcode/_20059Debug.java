package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name = "_20059Debug", group = "Linear OpMode")
public class _20059Debug extends LinearOpMode {

    public static double speed = 1;
    public static int direction = 1;
    public static double ZPB = 1;
    public static double shooterPower = 1;
    public static double shooterRPM = 6000;
    public static double shooterTPS = 60;

    public static double rpmToTPS(double rpm) {
        double correction = (1.5 * rpm) + 750;
        return (correction / 60) * 28;
    }
    @Override
    public void runOpMode() {

        FtcDashboard dashboard = FtcDashboard.getInstance();
        telemetry = new MultipleTelemetry(telemetry, dashboard.getTelemetry());

        DcMotor FL;//namehere//
        DcMotor FR;
        DcMotor BL;
        DcMotor BR;
        DcMotor Intake;
        DcMotorEx Shooter;


        Servo Flipper;
        Servo Launch;
        //map motor to variable
        FL = hardwareMap.get(DcMotor.class, "FL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BL = hardwareMap.get(DcMotor.class, "BL");
        BR = hardwareMap.get(DcMotor.class, "BR");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        Flipper = hardwareMap.get(Servo.class, "Flipper");
        Launch = hardwareMap.get(Servo.class, "Launch");

        Shooter.setDirection(DcMotor.Direction.FORWARD);
        PIDFCoefficients pidNew = new PIDFCoefficients(-5, 0, 0, 11);
        Shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidNew);

        waitForStart();
        if (opModeIsActive()); {
            while (opModeIsActive()) {
                /*PLAY FOREVER*/
                //RUNS FOREVER (as long as programs runs)
                //joystick readouts
                float leftX = -gamepad1.left_stick_x/2;
                float leftY = -gamepad1.left_stick_y/2;
                float rightX = -gamepad1.right_stick_x/2;
                float rightY = -gamepad1.right_stick_y/2;
                float rightTrigger = -gamepad1.right_trigger;
                float leftTrigger = -gamepad1.left_trigger;

                if (leftY != 0) {
                    //foward backward
                    FL.setPower(-leftY*speed*direction);
                    FR.setPower(leftY*speed*direction);
                    BL.setPower(-leftY*speed*direction);
                    BR.setPower(leftY*speed*direction);
                } else {
                    //stopping is desirable
                    FL.setPower(0);
                    FR.setPower(0);
                    BL.setPower(0);
                    BR.setPower(0);
                    if (ZPB == 1) {
                        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                    }
                }

                if (rightX != 0) {
                    //rotate left right
                    FL.setPower(rightX*speed);
                    BL.setPower(rightX*speed);
                    FR.setPower(rightX*speed);
                    BR.setPower(rightX*speed);
                }

                if (leftX != 0) {
                    //strafe left right
                    FL.setPower(leftX*speed*direction);
                    FR.setPower(leftX*speed*direction);
                    BL.setPower(-leftX*speed*direction);
                    BR.setPower(-leftX*speed*direction);
                }

                if (gamepad1.dpad_up) {
                    Intake.setPower(-0.5);
                }
                if (gamepad1.dpad_down) {
                    Intake.setPower(0.5);
                }
                if (gamepad1.y) {
                    Intake.setPower(0);
                }

                if (gamepad1.a) {
                    //Shooter.setPower(-0.76);
                    Shooter.setVelocity(rpmToTPS(-shooterRPM));
                }
                if (gamepad1.b) {
                    //Shooter.setPower(0.1);
                    Shooter.setVelocity(2000);
                }

                if (gamepad1.x) {
                    Shooter.setPower(0);
                }
                double shooterCurrentTPS = Shooter.getVelocity();
                double shooterCurrentRPM = (shooterCurrentTPS / 28) * 60;

                telemetry.addData("TargetTPS", shooterTPS);
                telemetry.addData("TargetRPM", shooterRPM);
                telemetry.addData("CurrentTPS", shooterCurrentTPS);
                telemetry.addData("CurrentRPM", shooterCurrentRPM);
                telemetry.update();
            }
        }
    }
}

