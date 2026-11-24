package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "_20059OdomTest", group = "Autonomous")
public class _20059OdomTest extends LinearOpMode {


    private DcMotor Shooter = null;
    private DcMotor Intake = null;
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58, 8.5, 90);
    private final Pose shootingPositionPath = poseFactory.of(58, 17, 90);
    private final Pose moveLeft = poseFactory.of(28, 17, 180);
    private final Pose moveForward = poseFactory.of(28, 103, 90);
    private final Pose moveRight = poseFactory.of(14, 103, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, shootingPositionPath()),
                follow(follower, moveLeft()),
                follow(follower, moveForward()),
                follow(follower, moveRight())
        );
    }

    @Override
    public void runOpMode() {
        DcMotorEx Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        Shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path shootingPositionPath() {
        Paths.line(start, shootingPositionPath).constant(shootingPositionPath);
        double shooterSpeed = (4800 / 60.0) * 28;
        Shooter.setPower(shooterSpeed); //faster shoot speed
        sleep(5000); //Let shooter get up to speed
        Intake.setPower(-1); //ball 1 launch (hear me out max speed on intake for short time so it goes bam and then stops quickly)
        sleep(200);
        Intake.setPower(0);
        sleep(750); //wait for shooter not to long tho
        Intake.setPower(-1); //ball 2 launch
        sleep(200);
        Intake.setPower(0);
        sleep(750);
        Intake.setPower(-1); // Ball 3 and 4 (might want to space these out but I think itll work)
        sleep(3000);
        Intake.setPower(0);
        Shooter.setPower(0);
        return Paths.line(start, shootingPositionPath).constant(shootingPositionPath);
    }

    public Path moveLeft() {
        return Paths.line(shootingPositionPath, moveLeft).tangent();
    }

    public Path moveForward() {
        return Paths.line(moveLeft, moveForward).tangent();
    }

    public Path moveRight() {
        return Paths.line(moveForward, moveRight).tangent();
    }
}
