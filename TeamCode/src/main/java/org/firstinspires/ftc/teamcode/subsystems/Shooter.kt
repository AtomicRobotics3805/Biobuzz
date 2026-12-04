package org.firstinspires.ftc.teamcode.subsystems

import com.bylazar.configurables.annotations.Configurable
import com.pedropathing.ivy.Command
import com.qualcomm.robotcore.util.RobotLog
import dev.frozenmilk.sinister.SlothTeamCodeLoader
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

    @JvmField var pidThreshold = 10.0
    @JvmField
    val motor1 = NextMotor(
        "shooter1",
        anglePerCount = (2.0 * PI / 28.0).radians
    ) // back motor

    @JvmField
    val motor2 = NextMotor(
        "shooter2",
        anglePerCount = (2.0 * PI / 28.0).radians
    )

    @JvmField
    var pid1Coefficients = PIDCoefficients(0.0085,0.0,0.0)
    @JvmField
    var pid2Coefficients = PIDCoefficients(0.0085,0.0,0.0)
    @JvmField
    var ff1Coefficients = SimpleFFCoefficients(0.045,0.00019,0.0)
    @JvmField
    var ff2Coefficients = SimpleFFCoefficients(0.045,0.00019,0.0)

    init {
        motor1.zeroPowerBehavior = NextMotor.ZeroPowerBehavior.FLOAT

        motor2.zeroPowerBehavior = NextMotor.ZeroPowerBehavior.FLOAT
        AutoAimCalcs.generateShooterEquation()
    }

    fun waitUntilWithinRange() = Command.build()
        .setDone {
            motor1.velocityPID.error <= pidThreshold && motor2.velocityPID.error <= pidThreshold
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
        Allanite.telemetry.addData("Shooter 1  power: ", motor1.throttle)
        Allanite.telemetry.addData("Shooter 2 power: ", motor2.throttle)
        Allanite.telemetry.addData("Target vel: ", targetRPM)
        Allanite.telemetry.addData("Current vel 1", motor1.encoderVelocity.into(RotationsPerMinute ))
        Allanite.telemetry.addData("Current vel 2", motor2.encoderVelocity.into(RotationsPerMinute))


        motor1.velocityConstants.apply {
            this.kP = pid1Coefficients.kP
            this.kD = pid1Coefficients.kD
            this.kS = ff1Coefficients.kS
            this.kV = ff1Coefficients.kV
            this.kA = ff1Coefficients.kA
        }

        motor2.velocityConstants.apply {
            this.kP = pid2Coefficients.kP
            this.kD = pid2Coefficients.kD
            this.kS = ff2Coefficients.kS
            this.kV = ff2Coefficients.kV
            this.kA = ff2Coefficients.kA
        }
        motor1.setVelocitySetpoint(targetRPM.toDouble().rpm)
        motor2.setVelocitySetpoint(targetRPM.toDouble().rpm)

//
//        motor1.throttle = motor1.velocityPID.calculate(
//            reference = targetRPM.toDouble(),
//            measured = motor1.encoderVelocity.magnitude
//        )
//        motor2.throttle = motor2.velocityPID.calculate(
//            reference = targetRPM.toDouble(),
//            measured = motor2.encoderVelocity.magnitude
//        )
    }

}
