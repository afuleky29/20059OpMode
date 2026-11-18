package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="20059AutoOpMk2", group="Linear Opmode")
public class _20059AutoOpMk2 extends LinearOpMode {
  private ElapsedTime runtime = new ElapsedTime();
  
  private DcMotor FL = null;//namehere//
  private DcMotor FR = null;  
  private DcMotor BL = null;
  private DcMotor BR = null;
  private DcMotor Shooter = null;
  private DcMotor Intake = null;
  int i = 1;
  
  //map motor to variable
  @Override
  public void runOpMode() {
    FL = hardwareMap.get(DcMotor.class, "FL");
    FR = hardwareMap.get(DcMotor.class, "FR");
    BL = hardwareMap.get(DcMotor.class, "BL");
    BR = hardwareMap.get(DcMotor.class, "BR");
    Shooter = hardwareMap.get(DcMotor.class, "Shooter");
    Intake = hardwareMap.get(DcMotor.class, "Intake");
    
    waitForStart();
    runtime.reset();
    
    while (opModeIsActive() && (runtime.seconds() < 1)) {
      setPowerAll(0.05, 1);
    }
    setPowerAll(0, 0);
    
    if (opModeIsActive() && (runtime.seconds() > 1)) {
      Shooter.setPower(-0.8);
      sleep(3000);
      while (i<=3) {
        Intake.setPower(-0.5);
        if (i >= 2) {
          sleep(1500);
        } else {
          sleep(375);
        }
        Intake.setPower(0);
        i += 1;
        sleep(2000);
        telemetry.addData("I: ", i);
        telemetry.addData("Runtime", runtime.seconds());
        telemetry.update();
      }
      Intake.setPower(0);
      Shooter.setPower(0);
      if (runtime.seconds() >= 10 && runtime.seconds() <= 18) {
        telemetry.addData("It shoulda ran", i);
        telemetry.update();
        setPowerRotate(0.25, 1, 10, 14.1);
        while (runtime.seconds() > 14 && runtime.seconds() < 16) {
          setPowerAll(.65, 1);
        }
        while (runtime.seconds() >= 16 && runtime.seconds() < 16.5) {
          setPowerAll(.25, -1);
        }
        while (runtime.seconds() >= 16.5 && runtime.seconds() < 18) {
          setPowerRotate(0.25, -1, 16.5, 17.5);
          setPowerAll(0.5, 1);
        }
        setPowerAll(0, 1);
        sleep(500);
      }
    }
  }
  
  private void setPowerAll(double power, int direction) {
    FL.setPower(-power*direction);
    FR.setPower(power*direction);
    BL.setPower(-power*direction);
    BR.setPower(power*direction);
  }
  
  private void setPowerRotate(double power, int direction, double startTime, double endTime) {
    while (runtime.seconds() >= startTime && runtime.seconds() <= endTime) {
      FL.setPower(power*direction);
      FR.setPower(power*direction);
      BL.setPower(power*direction);
      BR.setPower(power*direction);
    }
  }
}

