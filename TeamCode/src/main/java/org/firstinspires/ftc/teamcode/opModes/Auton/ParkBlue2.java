package org.firstinspires.ftc.teamcode.opModes.Auton;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Util.Pathing;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.RobotSubsystem;

@Autonomous(name = "bluePark2", group = "Use")
public class ParkBlue2 extends OpMode {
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
        follower.setPose(pathing.start);
        pathing.rotatePoseFactory().schedule();
        pathing.parkywarky().schedule();
    }
    @Override
    public void loop() {
        follower.update();
        telemetry.addData("X: ", follower.pose().x());
        telemetry.addData("Y: ", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        Scheduler.execute();
    }
}
