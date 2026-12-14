package org.firstinspires.ftc.teamcode.Util;

import static com.pedropathing.api.Paths.line;
import static org.firstinspires.ftc.teamcode.Util.UniConstants.*;
import static com.pedropathing.api.Paths.*;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;

import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.subsystems.RobotSubsystem;

public class Pathing {
    RobotSubsystem robotSubsystem;
    Follower follower;
    public Pathing(RobotSubsystem robotSubsystem, Follower follower) {
        this.robotSubsystem = robotSubsystem;
        this.follower = follower;
    }
    private final PoseFactory poseFactory = PoseFactory.radians();
    public final Pose redStart1 = poseFactory.of(59, 8.5, 90);
    private final Pose rSP1 = poseFactory.of(10, 16.75, 90);
    private final Pose rSP2 = poseFactory.of(12  , 99, 90);
    private final Pose rSP3 = poseFactory.of(15, 99, 90);
    private final Pose center = new Pose(70.75, 70.75);
    private final Pose redStart2 = poseFactory.of(30.3886, 133.1658, 90);
    private final Pose rWSP1 = poseFactory.of(29.2398, 115.6018, -90);
    private final Pose rWSP2 = poseFactory.of(56.7897, 116.2667, -90);
    private final Pose rWSP3 = poseFactory.of(13.5948, 123, -90);
    public final Pose rStartPark = poseFactory.of(5, 133.1658, -90);
    private final Pose rPark = poseFactory.of(5, 124, -90);
    //public final Pose rUpStart = poseFactory.of()
    public Path rWSP1() {return Paths.line(redStart2, rWSP1).constant(rWSP1);}
    public Path rWSP2() {return Paths.line(rWSP1, rWSP2).constant(rWSP2);}
    public Path rWSP3() {return Paths.line(rWSP2, rWSP3).constant(rWSP3);}
    public Path ShootP1() {
        return Paths.line(redStart1, rSP1).constant(rSP1);
    }
    public Path ShootP2() {return Paths.line(rSP1, rSP2).constant(rSP2);}
    public Path ShootP3() {return Paths.line(rSP2, rSP3).constant(rSP3);}
    public Path Parky() {
        return Paths.line(rStartPark, rPark).constant(rPark);
    }
    public final Pose start = poseFactory.of(8.579, 78.6544, 0);
    private final Pose park = poseFactory.of(8.1301, 97.2932, 0);

    public Path park() {
        return Paths.line(park, start).constant(park);
    }
    public Command rotatePoseFactory() {
        return instant(() -> poseFactory.rotateAround(center, 180));
    }
    public Command Park() {
        return sequential(
                follow(follower, Parky())
        );
    }
    public Command parkywarky() {
        return sequential(
                follow(follower, park())
        );
    }
    public Command shootPark() {
        return sequential(
                robotSubsystem.pOuttake.reverse(),
                robotSubsystem.closeLeverInstant(),
                robotSubsystem.openLeverInstant(),
                robotSubsystem.outtakesOnTimed(),
                robotSubsystem.intake.onInstant(),
                robotSubsystem.stall(),
                robotSubsystem.outtakesOff(),
                robotSubsystem.closeLeverInstant(),
                robotSubsystem.intake.offInstant(),
                shootParkMove()
        );
    }
    public Command shootParkMove() {
        return sequential(
            follow(follower, ShootP1()),
            follow(follower, ShootP2()),
                 follow(follower, ShootP3())
        );
    }
    public Command waitShootPark() {
        return sequential(
                follow(follower, rWSP1()),
                follow(follower, rWSP2()),
                waitMs(10000),
                robotSubsystem.outtakesOnTimed(),
                waitMs(2000),
                follow(follower, rWSP3()),
                robotSubsystem.closeLeverInstant()
        );
    }
}
