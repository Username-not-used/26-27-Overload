package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import static dev.nextftc.units.Units.RotationsPerMinute;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Innards.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake.NectarLever;
import org.firstinspires.ftc.teamcode.subsystems.Outtake.NectarOuttake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake.PollenLever;
import org.firstinspires.ftc.teamcode.subsystems.Outtake.PollenOuttake;

import java.util.Set;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class RobotSubsystem implements NextRobot {
    public Intake intake = new Intake();
    public NectarOuttake nOuttake = new NectarOuttake();
    public PollenOuttake pOuttake = new PollenOuttake();
    public NectarLever nLever = new NectarLever();
    public PollenLever pLever = new PollenLever();
    public Command shoot() {
        return parallel(
                pOuttake.onPID(),
                nOuttake.onPID()
        );
    }
    public Command openLever() {
        return parallel(
                pLever.on(),
                nLever.on()
        );
    }
    public Command closeLever() {
        return parallel(
                pLever.off(),
                nLever.off()
        );
    }
    public Command outtakesOff() {
        return parallel(
                pOuttake.off(),
                nOuttake.off()
        );
    }
    public Command outtakesOnTimed() {
        return sequential(
                pOuttake.onPIDInstant(),
                stall()
        );
    }
    public Command openLeverInstant() {
        return sequential(
                pLever.onInstant(),
                nLever.onInstant()
        );
    }
    public Command closeLeverInstant() {
        return sequential(
                pLever.offInstant(),
                nLever.offInstant()
        );
    }
    public Command onPID() {
        return parallel(
                pOuttake.onPID(),
                nOuttake.onPID()
        );
    }
    public Command stall() {
        ElapsedTime timer = new ElapsedTime();
        return Command.build()
                .setStart(() -> {
                    timer.reset();
                })
                .setDone(() -> timer.seconds() > 7);
    }

    @NonNull
    @Override
    public Set<Mechanism> getMechanisms() { return Set.of(intake, pOuttake, pLever, nOuttake, nLever); }
}