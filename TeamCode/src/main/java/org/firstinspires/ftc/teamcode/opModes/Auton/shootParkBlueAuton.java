package org.firstinspires.ftc.teamcode.opModes.Auton;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.opMode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Util.Pathing;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.RobotSubsystem;

import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;
@Autonomous(name = "blueShootPark", group = "Use")
public class shootParkBlueAuton extends OpMode {
    private Follower follower;
    RobotSubsystem robotSubsystem;
    private Pathing pathing;
    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        pathing = new Pathing(robotSubsystem, follower);
        Scheduler.reset();
    }
    @Override
    public void start() {
        follower.setPose(pathing.redStart1);
        pathing.rotatePoseFactory().schedule();
        pathing.shootPark().schedule();
    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        telemetry.addData("X: ", follower.pose().x());
        telemetry.addData("Y: ", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
    }
}
