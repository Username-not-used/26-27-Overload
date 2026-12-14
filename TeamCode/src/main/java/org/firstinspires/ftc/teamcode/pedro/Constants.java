package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("FLM");
        c.frontRightName.set("FRM");
        c.backLeftName.set("RLM");
        c.backRightName.set("RRM");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("POC");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(0.6655140373650498);
        c.yPodOffset.set(1.3763324106772117);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    /*public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.25455184919175283);
                Controller secondaryTranslationalForward = Controller.proportional(0.09405010652567262);
                Controller primaryTranslationalLateral = Controller.proportional(0.4345493224176349);
                Controller secondaryTranslationalLateral = Controller.proportional(0.16055436326157138);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01719020040111664));
                c.brake.set(Controller.proportionalFeedforward(0.014611670340949142));

                c.headingFeedback.set(Controller.proportional(5.044550540496391));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.040049358346423126, 0.011682078781750087));

                c.linearBrakeCoefficients.set(Matrix.diag(0.060103255081214425, 0.06140505700724506));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.002690210979524848, 0.0019660901410390825));

                c.maxAchievableForwardVelocity.set(61.40346548236656);
                c.maxAchievableStrafeVelocity.set(45.521224876842716);
                c.naturalForwardDeceleration.set(45.52862349380629);
                c.naturalStrafeDeceleration.set(55.07507996209407);
            }
    );*/
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.26926124698346365);
                Controller secondaryTranslationalForward = Controller.proportional(0.099484835967362);
                Controller primaryTranslationalLateral = Controller.proportional(0.6696592124769838);
                Controller secondaryTranslationalLateral = Controller.proportional(0.24742118538653654);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.014766578732085681));
                c.brake.set(Controller.proportionalFeedforward(0.012551591922272828));

                c.headingFeedback.set(Controller.proportional(4.7072664480069815));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.03579066114406454, 0.011589832201900876));

                c.linearBrakeCoefficients.set(Matrix.diag(0.05897023973897397, 0.07494744453259465));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.002805179496924227, 0.001753833153667379));

                c.maxAchievableForwardVelocity.set(68.91654345783078);
                c.maxAchievableStrafeVelocity.set(52.127445228451165);
                c.naturalForwardDeceleration.set(43.63885103670046);
                c.naturalStrafeDeceleration.set(69.5859012816422);
            }
    );


}