package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "_20059TeleOpMk1", group = "Linear OpMode")
public class _20059TeleOpMk1 extends LinearOpMode {

  public static double shooterRPM = rpmToTPS(3325);
  public static double shooterTPS = 60;

  public static double rpmToTPS(double rpm) {
    return (rpm / 60) * 28;
  }
  //telemetry.addLine("A/B for On/Off Instructions");
  //telemetry.addLine("X/Y for On/Off ZPB");
  @Override
  public void runOpMode() {
    /*INITIALIZATION*/
    //RUNS ONCE on INT (Before run)
    //motor & variable definitions

    int instructions = 1; //turn on off instructions
    int ZPB = 1; //turn on off fast stop (Zero Power Behavior)
    int debug = 0;
    double speed = 1; //0-1
    int direction = 1;
    int servoLoop = 0;
    double shooterPower = 0;

    DcMotor FL;//name here//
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

    //don't EVER touch these I will personally murder you (looking at you Gabe)
    PIDFCoefficients pidNew = new PIDFCoefficients(12, 0.5, 5, 10);
    Shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidNew);

    telemetry.addData("Instructions", instructions);
    telemetry.addData("ZPB", ZPB);
    telemetry.addLine("B for On/Off Instructions");
    telemetry.addLine("X for On/Off ZPB");
    telemetry.addLine("Y for On/Off Debug");

    telemetry.update();
    while (opModeInInit()) {
      //buggiest code i've ever written the bot doesn't like it
      if (gamepad1.b) {
        if (instructions == 1) {
          instructions = 0;
        } else {
          instructions = 1;
        }
      }
      if (gamepad1.x) {
        if (ZPB == 1) {
          ZPB = 0;
        } else {
          ZPB = 1;
        }
      }
      if (gamepad1.y) {
        if (debug == 1) {
          debug = 0;
        } else {
          debug = 1;
        }
      }
      telemetry.addLine("B for On/Off Instructions");
      telemetry.addLine("X for On/Off ZPB");
      telemetry.addLine("Y for On/Off Debug");
      telemetry.addData("Instructions", instructions);
      telemetry.addData("ZPB", ZPB);
      telemetry.addData("Debug", debug);
      telemetry.update();
    }

    waitForStart();
    if (opModeIsActive()); {
      /*PLAY ONCE*/
      // RUNS ONCE on PLAY (After run)
      String zpbMode = "On";
      if (ZPB == 1) {
        zpbMode = "On";
      } else {
        zpbMode = "Off";
      }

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

        //rpm counts
        double shooterCurrentTPS = Shooter.getVelocity();
        double shooterCurrentRPM = (shooterCurrentTPS / 28) * 60;

        //speed controls
        if (gamepad1.b) {
          // start the servo off at closed position (0)
          // move the servo to out (60)
          // return
          while (servoLoop < 3) {
            Flipper.setPosition(0);
            Flipper.setPosition(0.333);
            sleep(500);
            Flipper.setPosition(0);
            sleep(250);
            servoLoop += 1;
          }
          servoLoop = 0;
        }

        if (leftY != 0) {
          //forward backward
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
          double compensationRight = 0;
          if (leftX*speed < 0.8*speed) {
            compensationRight = 0.18*speed;
          }
          FL.setPower(rightX*speed);
          FR.setPower(rightX*speed);
          BL.setPower(rightX*speed-compensationRight);
          BR.setPower(rightX*speed-compensationRight);
        }

        if (leftX != 0) {
          //strafe left right
          double compensationLeft = 0;
          if (leftX*speed > 0.8*speed) {
            compensationLeft = 0.28*speed;
          }
          FL.setPower(leftX*speed*direction);
          FR.setPower(leftX*speed*direction);
          BL.setPower(-leftX*speed*direction+compensationLeft);
          BR.setPower(-leftX*speed*direction+compensationLeft);
        }

        if (gamepad1.dpad_up) {
          Intake.setPower(-0.4);
        } else if (gamepad1.dpad_down) {
          Intake.setPower(0.4);
        } else if (gamepad1.y) {
          Intake.setPower(0);
        }

        if (gamepad1.a) {
          Shooter.setVelocity(-shooterRPM);
        } else if (gamepad1.b) {
          Shooter.setPower(0.4);
        }

        if (gamepad1.x) {
          Shooter.setPower(0);
        }

        shooterCurrentTPS = Shooter.getVelocity(); //refresh rpm count for auto shoot
        shooterCurrentRPM = (shooterCurrentTPS / 28) * 60;

        //Somewhat Auto shoot (test)
        if (-shooterCurrentTPS >= shooterRPM - 100 && gamepad1.dpad_right) {
          Intake.setPower(0.4);
        }


        //TELEMETRY (read the readme)
        //text on side is telemetry
        //no I did not repeat a word dumb Android Studio (remove this line to see error)
        //telemetry.addData("-----------------");
        if (instructions == 1) {
          telemetry.addLine("CSM stands for 'Current Speed Mode'");
          telemetry.addData("ZPB stands for 'Zero Power Behavior' (Auto Dampeners)", zpbMode);
          telemetry.addLine("----------");
        }

        if (debug == 1) {
          telemetry.addLine("----------");
          telemetry.addData("Gamepad 1 LeftX", leftX);
          telemetry.addData("Gamepad 1 LeftY", leftY);
          telemetry.addData("Gamepad 1 RightX", rightX);
          telemetry.addData("Gamepad 1 RightY", rightY);
        }
        shooterCurrentTPS = Shooter.getVelocity();
        shooterCurrentRPM = (shooterCurrentTPS / 28) * 60;

        telemetry.addData("Good f-ing luck", 1);
        telemetry.addData("", "");
        telemetry.addData("CurrentRPM", shooterCurrentRPM);
        telemetry.addLine("----------");

        telemetry.addData("TargetTPS", shooterTPS);
        telemetry.addData("TargetRPM", shooterRPM);
        telemetry.addData("CurrentTPS", shooterCurrentTPS);
        telemetry.addData("CurrentRPM", shooterCurrentRPM);
        telemetry.update();
      }
    }
  }
}