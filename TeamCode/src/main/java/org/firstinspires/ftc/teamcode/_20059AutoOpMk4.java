package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="20059AutoOpMk4", group="Linear Opmode")
public class _20059AutoOpMk4 extends LinearOpMode {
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
      Shooter.setPower(-0.825); //faster shoot speed
      sleep(5000); //Let shooter get up to speed
      Intake.setPower(-1); //ball 1 launch (hear me out max speed on intake for short time so it goes bam and then stops quickly)
      sleep(300);
      Intake.setPower(0);
      sleep(1000); //wait for shooter not to long tho
      Intake.setPower(-0.5); //ball 2 launch
      sleep(200); 
      Intake.setPower(0); 
      Shooter.setPower(-0.825); // lower speed bc that works sometimes?
      sleep(500);
      Intake.setPower(-0.5); // Ball 3 and 4 (might want to space these out but I think itll work)
      sleep(3000);
      Intake.setPower(0);
      Shooter.setPower(0);
      telemetry.addData("It shoulda ran", i);
      telemetry.update();
      setPowerAll(0.5, 1);
      sleep(500);
      setPowerAll(0, 1);
      setPowerStrafe(0.5, -1);
      sleep(1500);
      setPowerRotate(0.25, -1);
      sleep(400);
      setPowerAll(0.75, 1);
      sleep(1150);
      setPowerAll(0, 1);
      setPowerStrafe(0.25, -1);
      sleep(2000);
      setPowerRotate(0.25, -1);
      sleep(100);
      setPowerStrafe(0.25, 1);
      sleep(650);
      setPowerAll(0.15, 1);
      sleep(2350);
      setPowerAll(0, 1);
    }
  }
  
  private void setPowerAll(double power, int direction) {
    FL.setPower(-power*direction);
    FR.setPower(power*direction);
    BL.setPower(-power*direction);
    BR.setPower(power*direction);
  }
  
  private void setPowerRotate(double power, int direction) {
    FL.setPower(power*direction);
    FR.setPower(power*direction);
    BL.setPower(power*direction);
    BR.setPower(power*direction);
  }
  
  private void setPowerStrafe(double power, int direction) {
    FL.setPower(-power*direction);
    FR.setPower(-power*direction);
    BL.setPower(power*direction);
    BR.setPower(power*direction);
  }
}
