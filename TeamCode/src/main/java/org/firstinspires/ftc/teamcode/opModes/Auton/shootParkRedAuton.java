package org.firstinspires.ftc.teamcode.opModes.Auton;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;

import static org.firstinspires.ftc.teamcode.Util.UniConstants.*;

import org.firstinspires.ftc.teamcode.Util.Pathing;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.RobotSubsystem;

import com.pedropathing.api.PoseFactory;

import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;

@NextAutonomous(name = "redShootPark", group = "Use")
public class shootParkRedAuton extends NextOpMode {
    private Follower follower;
    RobotSubsystem robotSubsystem;
    private Pathing pathing;
    public shootParkRedAuton(RobotSubsystem robotSubsystem) {
        super(robotSubsystem, BulkReadHook.INSTANCE);
        this.robotSubsystem = robotSubsystem;
    }
    @Override
    public void start() {
        follower = Constants.create(hardwareMap);
        pathing = new Pathing(robotSubsystem, follower);
        Scheduler.reset();
        follower.setPose(pathing.redStart1);
        pathing.shootPark().schedule();
    }
    public void loop() {
        follower.update();
        Scheduler.execute();
        telemetry.addData("X: ", follower.pose().x());
        telemetry.addData("Y: ", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
    }

}
