package org.firstinspires.ftc.teamcode.subsystems

import com.bylazar.configurables.annotations.Configurable
import com.qualcomm.robotcore.util.RobotLog
import dev.nextftc.control.feedback.PIDCoefficients
import dev.nextftc.control.feedback.PIDController
import dev.nextftc.control.feedforward.SimpleFFCoefficients
import dev.nextftc.control.feedforward.SimpleFeedforward
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.RotationsPerMinute
import dev.nextftc.units.Unit
import dev.nextftc.units.gradians
import dev.nextftc.units.measuretypes.AngularVelocity
import dev.nextftc.units.radians
import dev.nextftc.units.rotations
import dev.nextftc.units.rpm
import dev.nextftc.units.unittypes.AngularVelocityUnit
import org.firstinspires.ftc.teamcode.Allanite
import org.firstinspires.ftc.teamcode.AutoAimCalcs
import org.firstinspires.ftc.teamcode.GlobalVars
import org.firstinspires.ftc.teamcode.GlobalVars.AUTO_DISTANCING
import org.firstinspires.ftc.teamcode.GlobalVars.SHOOTING
import kotlin.math.PI

@Configurable
object Shooter : Mechanism {

    @JvmField var targetRPM = 2500

    @JvmField val motor1 = NextMotor("shooter1")
    @JvmField val motor2 = NextMotor("shooter2")

    @JvmField var p1 = 0.0
    @JvmField var d1 = 0.0
    @JvmField var s1 = 0.0
    @JvmField var v1 = 0.0
    @JvmField var a1 = 0.0

    @JvmField var p2 = 0.0
    @JvmField var d2 = 0.0
    @JvmField var s2 = 0.0
    @JvmField var v2 = 0.0
    @JvmField var a2 = 0.0

    init {
        motor1.zeroPowerBehavior = NextMotor.ZeroPowerBehavior.FLOAT

        motor2.zeroPowerBehavior = NextMotor.ZeroPowerBehavior.FLOAT
        AutoAimCalcs.generateShooterEquation()
    }

    fun start() = instant {
            SHOOTING = true
        }

    fun stop() =  instant {
            SHOOTING = false
        }

    override fun periodic() {

        if (AUTO_DISTANCING) {
            targetRPM = AutoAimCalcs.calculateRPM(SHOOTING, GlobalVars.SHOOTER_AIM.distanceInches)
        }
        Allanite.telemetry.addData("Shooter power: ", motor1.throttle)
        Allanite.telemetry.addData("Target vel: ", targetRPM)
        Allanite.telemetry.addData("Current vel", motor1.encoderVelocity.magnitude)

        motor1.velocityConstants.apply {
            this.kP = p1
            this.kD = d1
            this.kS = s1
            this.kV = v1
            this.kA = a1
        }

        motor2.velocityConstants.apply {
            this.kP = p2
            this.kD = d2
            this.kS = s2
            this.kV = v2
            this.kA = a2
        }
    }

}
