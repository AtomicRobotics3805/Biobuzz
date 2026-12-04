package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.TwoWheelConfig;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("LF");
        c.frontRightName.set("RF");
        c.backLeftName.set("LB");
        c.backRightName.set("RB");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
    public static TwoWheelConfig localizerConfig = new TwoWheelConfig(c -> {
        c.xPodName.set("LF");
        c.yPodName.set("LB");
        c.imuName.set("imu");
        c.xPodOffset.set(-2.9882074227717412);
        c.yPodOffset.set(3.8838831446220308);
        c.forwardTicksToInches.set(0.0019014702041465232);
        c.strafeTicksToInches.set(0.0027518269929558553);
        c.xPodDirection.set(Encoder.REVERSE);
        c.yPodDirection.set(Encoder.FORWARD);
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD
        )));
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.4248558935149846);
                Controller secondaryTranslationalForward = Controller.proportional(0.1569729002952327);
                Controller primaryTranslationalLateral = Controller.proportional(1.202463247657365);
                Controller secondaryTranslationalLateral = Controller.proportional(0.4442780395996647);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.009525611861598447));
                c.brake.set(Controller.proportionalFeedforward(0.00809677008235868));

                c.headingFeedback.set(Controller.proportional(6.289246747680867));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04216809368605891, -0.0019009758221220315));

                c.linearBrakeCoefficients.set(Matrix.diag(0.041999734818455085, 0.04050199988323754));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0013037352111738263, 0.0011557467830706856));

                c.maxAchievableForwardVelocity.set(100.8538990896044);
                c.maxAchievableStrafeVelocity.set(76.57758718906042);
                c.naturalForwardDeceleration.set(119.65964267928865);
                c.naturalStrafeDeceleration.set(179.66535488472107);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new TwoWheelLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}