package org.firstinspires.ftc.teamcode.opModes.TeleOps;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Util.Pathing;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.RobotSubsystem;

import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "2 Person", group = "Testing")
public class Person2Auto extends NextOpMode {
    DcMotorEx FRM, FLM, RRM, RLM;
    Limelight3A limelight;
    Follower follower;
    RobotSubsystem robot;
    CommandGamepad gp1, gp2;
    Pathing pathing;
    public Person2Auto(RobotSubsystem robot) {
        super(robot, BulkReadHook.INSTANCE);
        this.robot = robot;
    }
    @Override
    public void start() {
        follower = Constants.create(hardwareMap);
        gp1 = new CommandGamepad(gamepad1);
        gp2 = new CommandGamepad(gamepad2);
        pathing = new Pathing(robot, follower);
        follower.setPose(pathing.rStartPark);
        gp1.a().toggleOnTrue(robot.intake.on());
        gp2.leftBumper().toggleOnTrue(robot.openLever());
        gp2.y().toggleOnTrue(robot.shoot());
        gp1.b().toggleOnTrue(robot.intake.reverseTake());
        robot.nOuttake.reverseMotor();
        robot.pOuttake.reverseMotor();

        //gp1.b().onTrue(instant(()-> follower.setPose(pathing.start)));
    }
    @Override
    public void periodic() {
        if(gamepad2.dpadUpWasPressed()) {
            robot.nOuttake.increaseRPM();
        }
        if(gamepad2.dpadDownWasPressed()) {
            robot.nOuttake.decreaseRPM();
        } if(gamepad2.dpadLeftWasPressed()) {
            robot.pOuttake.increaseRPM();
        } if(gamepad2.dpadRightWasPressed()) {
            robot.pOuttake.decreaseRPM();
        }
        follower.manual(-gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x);
        follower.update();
        telemetry.addData("X: ", follower.pose().x());
        telemetry.addData("Y: ", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Power", robot.pOuttake.getPower());
        telemetry.addData("Nectar RPM: ", robot.nOuttake.getRPM());
        telemetry.addData("Pollen RPM: ", robot.pOuttake.getRPM());
    }
}
