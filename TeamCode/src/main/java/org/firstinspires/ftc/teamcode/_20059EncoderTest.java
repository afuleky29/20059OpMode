package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "_20059EncoderTest", group = "Autonomous")
public class _20059EncoderTest extends LinearOpMode {


    private DcMotorEx Shooter = null;
    private static final double ticksPerRev = 383.6;
    private static final double targetRpm = 18.0;
    private DcMotor Intake = null;
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58, 8.5, 90);
    private final Pose shootingPositionPath = poseFactory.of(58, 17, 90);
    private final Pose moveLeft = poseFactory.of(20, 17, 180);
    private final Pose moveForward = poseFactory.of(20, 101, 90);
    private final Pose moveRight = poseFactory.of(14, 101, 180);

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
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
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

    public double velocity() {
        double actualTicksPerSec = Shooter.getVelocity();
        return (actualTicksPerSec / ticksPerRev) * 60.0;
    }
    public Path shootingPositionPath() {
        Paths.line(start, shootingPositionPath).constant(shootingPositionPath);
        double targetTicksPerSec = (targetRpm * ticksPerRev) / 60.0;
        Shooter.setVelocity(-targetTicksPerSec); //faster shoot speed
        sleep(7000); //Let shooter get up to speed
        double currentRPM = velocity(); //find current RPM from function above
        telemetry.addData("Target RPM", targetTicksPerSec); //target RPM set telemetry
        telemetry.addData("RPM", currentRPM); //current RPM is returned value of velocity
        Intake.setPower(1); //ball 1 launch (hear me out max speed on intake for short time so it goes bam and then stops quickly)
        sleep(200);
        Intake.setPower(0);
        sleep(750); //wait for shooter not to long tho
        currentRPM = velocity();
        telemetry.addData("RPM", currentRPM);
        Intake.setPower(1); //ball 2 launch
        sleep(200);
        Intake.setPower(0);
        sleep(750);
        currentRPM = velocity();
        telemetry.addData("RPM", currentRPM);
        Intake.setPower(1); // Ball 3 and 4 (might want to space these out but I think itll work)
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
