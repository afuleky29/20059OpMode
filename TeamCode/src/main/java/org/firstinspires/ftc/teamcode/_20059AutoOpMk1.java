package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="20059AutoOpMk1", group="Linear Opmode")
public class _20059AutoOpMk1 extends LinearOpMode {
  private ElapsedTime runtime = new ElapsedTime();
  
  private DcMotor FL = null;//namehere//
  private DcMotor FR = null;  
  private DcMotor BL = null;
  private DcMotor BR = null;
  //map motor to variable
  @Override
  public void runOpMode() {
    FL = hardwareMap.get(DcMotor.class, "FL");
    FR = hardwareMap.get(DcMotor.class, "FR");
    BL = hardwareMap.get(DcMotor.class, "BL");
    BR = hardwareMap.get(DcMotor.class, "BR");
    
    waitForStart();
    runtime.reset();
    
    while (opModeIsActive() && (runtime.seconds() < 1.25)) {
      if (runtime.seconds() >= 1); {
        setPowerAll(0.3, 1);
        telemetry.addData("No waa", runtime.seconds());
        telemetry.update();
      }
    }
    setPowerAll(0, 0);
  }

  private void setPowerAll(double power, int direction) {
    FL.setPower(-power*direction);
    FR.setPower(power*direction);
    BL.setPower(-power*direction);
    BR.setPower(power*direction);
  }
}

