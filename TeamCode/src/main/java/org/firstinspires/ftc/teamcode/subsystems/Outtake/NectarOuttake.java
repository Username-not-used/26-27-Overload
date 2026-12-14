package org.firstinspires.ftc.teamcode.subsystems.Outtake;

import static dev.nextftc.units.Units.Degrees;
import static dev.nextftc.units.Units.RadiansPerSecond;
import static dev.nextftc.units.Units.Rotations;
import static dev.nextftc.units.Units.RotationsPerMinute;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.util.ElapsedTime;

import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.Distance;
import dev.nextftc.units.measuretypes.LinearVelocity;
import dev.nextftc.units.measuretypes.Time;
import org.firstinspires.ftc.teamcode.Util.UniConstants;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.units.measuretypes.AngularVelocity;
public class NectarOuttake implements Mechanism {
    ElapsedTime time = new ElapsedTime();
    private double s = 0.02;
    private double v = 0.00022;
    private double a = 0.0001;
    private double p = 0.00001;
    private double i = 0.0;
    private double d = 0.0;
    private double targetRPM = 3450;
    AngularVelocity vel;
    NextMotor motor = new NextMotor(
            UniConstants.NectarOuttakeMotor,
            Degrees.of(360.0 / (28.0 * (40.0 / 14.0))) // Evaluates to 4.5 degrees
    );
    public NectarOuttake() {
        motor.setDirection(NextMotor.Direction.FORWARD); // Change to Direction.REVERSE if needed

        motor.getVelocityConstants()
                .withS(s)
                .withV(v)
                .withA(a)
                .withP(p)
                .withI(i)
                .withD(d);
    }
    private double power = 0.5;
    public Command onPID() {
        return Command.build()
                .setStart(() -> motor.setVelocitySetpoint(RotationsPerMinute.of(targetRPM)))
                .setEnd(interrupted -> motor.setThrottle(0.0))
                .requiring(this);
    }
    public Command onPIDTimed() {
        ElapsedTime timer = new ElapsedTime();
        return Command.build()
                .setStart(() -> {
                    motor.setVelocitySetpoint(RotationsPerMinute.of(targetRPM));
                    timer.reset();
                })
                .setDone(() -> timer.seconds() > 2)
                .setEnd(interrupted -> motor.setVelocitySetpoint(RotationsPerMinute.of(0))) // or motor.stop()
                .requiring(this);
    }

    public Command on() {
        return infinite(() -> motor.setThrottle(power)).setEnd(interrupted -> motor.setThrottle(0));
    }
    public Command off() {
        return infinite(() -> motor.setVelocitySetpoint(RotationsPerMinute.of(0.0)));
    }
    public double getRPM() {
        return targetRPM;
    }
    public void offTest() {
        motor.setThrottle(0.0);
    }

    public void increasePower() {
        power = Math.min(1.0, power + 0.1);
    }
    public void decreasePower() {
        power = Math.max(0.0, power - 0.1);
    }
    public void reverseMotor() {
        motor.setDirection(NextMotor.Direction.REVERSE);
    }
    public double getPower() {
        return power;
        }

    private void updateVelocityConstants() {
        motor.getVelocityConstants()
                .withS(s)
                .withV(v)
                .withA(a)
                .withP(p)
                .withI(i)
                .withD(d);
    }

    // --- S Constant ---
    public void increaseS(double step) { s += step; updateVelocityConstants(); }
    public void decreaseS(double step) { s = Math.max(0.0, s - step); updateVelocityConstants(); }
    public void increaseS() { increaseS(0.01); }
    public void decreaseS() { decreaseS(0.01); }
    public double getS() { return s; }

    // --- V Constant ---
    public void increaseV(double step) { v += step; updateVelocityConstants(); }
    public void decreaseV(double step) { v = Math.max(0.0, v - step); updateVelocityConstants(); }
    public void increaseV() { increaseV(0.0001); }
    public void decreaseV() { decreaseV(0.0001); }
    public double getV() { return v; }

    // --- A Constant ---
    public void increaseA(double step) { a += step; updateVelocityConstants(); }
    public void decreaseA(double step) { a = Math.max(0.0, a - step); updateVelocityConstants(); }
    public void increaseA() { increaseA(0.0001); }
    public void decreaseA() { decreaseA(0.0001); }
    public double getA() { return a; }

    // --- P Constant ---
    public void increaseP(double step) { p += step; updateVelocityConstants(); }
    public void decreaseP(double step) { p = Math.max(0.0, p - step); updateVelocityConstants(); }
    public void increaseP() { increaseP(0.0001); }
    public void decreaseP() { decreaseP(0.0001); }
    public double getP() { return p; }

    // --- I Constant ---
    public void increaseI(double step) { i += step; updateVelocityConstants(); }
    public void decreaseI(double step) { i = Math.max(0.0, i - step); updateVelocityConstants(); }
    public void increaseI() { increaseI(0.0001); }
    public void decreaseI() { decreaseI(0.0001); }
    public double getI() { return i; }

    // --- D Constant ---
    public void increaseD(double step) { d += step; updateVelocityConstants(); }
    public void decreaseD(double step) { d = Math.max(0.0, d - step); updateVelocityConstants(); }
    public void increaseD() { increaseD(0.0001); }
    public void decreaseD() { decreaseD(0.0001); }
    public double getD() { return d; }
    public void increaseRPM() {
        targetRPM += 50;
    }
    public void decreaseRPM() {
        targetRPM -= 50;
    }

    public String getPIDs() {
        return ("\nNectar Outtake: \nS: " + s + "\nV: " + v + "\nA: " + a + "\nP: " + p + "\nI: " + i + "\nD: " + d + "\nTarget RPM: " + targetRPM);
    }

}
