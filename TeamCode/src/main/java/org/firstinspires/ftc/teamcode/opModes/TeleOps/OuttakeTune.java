package org.firstinspires.ftc.teamcode.opModes.TeleOps;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Util.Pathing;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.RobotSubsystem;

import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "Outtake Tune", group = "Test")
public class OuttakeTune extends NextOpMode {
    DcMotorEx FRM, FLM, RRM, RLM;
    Limelight3A limelight;
    public boolean nectarSelect;
    int outtake;
    Follower follower;
    RobotSubsystem robot;
    CommandGamepad gp1, gp2;
    Pathing pathing;
    public OuttakeTune(RobotSubsystem robot) {
        super(robot, BulkReadHook.INSTANCE);
        this.robot = robot;
    }
    @Override
    public void start() {
        outtake = 0;
        follower = Constants.create(hardwareMap);
        nectarSelect = false;
        gp1 = new CommandGamepad(gamepad1);
        gp2 = new CommandGamepad(gamepad2);
        pathing = new Pathing(robot, follower);
        follower.setPose(pathing.rStartPark);
        gp1.a().toggleOnTrue(robot.intake.on());
        gp1.rightBumper().toggleOnTrue(robot.onPID());
        gp1.leftBumper().toggleOnTrue(robot.openLever());
        gp1.b().toggleOnTrue(robot.intake.reverseTake());
        robot.nOuttake.reverseMotor();
        robot.pOuttake.reverseMotor();
        //gp1.b().onTrue(instant(()-> follower.setPose(pathing.start)));
    }
    @Override
    public void periodic() {
        if(gamepad1.dpadUpWasPressed()) {
            robot.nOuttake.increasePower();
            robot.pOuttake.increasePower();
        }
        if(gamepad1.dpadDownWasPressed()) {
            robot.nOuttake.decreasePower();
            robot.pOuttake.decreasePower();
        }
        if(nectarSelect) {
            if(gamepad2.aWasPressed()) {
                robot.nOuttake.increaseP();
            } if(gamepad2.yWasPressed()) {
                robot.nOuttake.decreaseP();
            } if(gamepad2.xWasPressed()) {
                robot.nOuttake.increaseRPM();
            } if(gamepad2.bWasPressed()) {
                robot.nOuttake.decreaseRPM();
            } if(gamepad2.dpadUpWasPressed()) {
                robot.nOuttake.increaseV();
            } if(gamepad2.dpadDownWasPressed()) {
                robot.nOuttake.decreaseV();
            }
        } else {
            if(gamepad2.aWasPressed()) {
                robot.pOuttake.increaseP();
            } if(gamepad2.yWasPressed()) {
                robot.pOuttake.decreaseP();
            } if(gamepad2.xWasPressed()) {
                robot.pOuttake.increaseRPM();
            } if(gamepad2.bWasPressed()) {
                robot.pOuttake.decreaseRPM();
            } if(gamepad2.dpadUpWasPressed()) {
                robot.pOuttake.increaseV();
            } if(gamepad2.dpadDownWasPressed()) {
                robot.pOuttake.decreaseV();
            }
        }
        if(gamepad2.right_trigger_pressed) {
            nectarSelect = !nectarSelect;
        }
        follower.manual(-gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x);
        follower.update();
        telemetry.addData("X: ", follower.pose().x());
        telemetry.addData("Y: ", follower.pose().y());
        telemetry.addData("Heading: ", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Power: ", robot.pOuttake.getPower());
        telemetry.addData("Nectar Select: ", nectarSelect);
        telemetry.addData("NectarSpeed: ", robot.nOuttake.getRPM());
        telemetry.addData("Outtake: ", outtake);
        telemetry.addLine(robot.pOuttake.getPIDs());
        telemetry.addLine(robot.nOuttake.getPIDs());

    }
}
