package org.firstinspires.ftc.teamcode.opModes.teleops

import com.bylazar.gamepad.PanelsGamepad
import com.bylazar.telemetry.JoinedTelemetry
import dev.nextftc.robot.coroutine.command
import dev.nextftc.robot.opmode.NextOpMode
import dev.nextftc.robot.opmode.NextTeleop
import org.firstinspires.ftc.teamcode.Allanite
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.GlobalVars
import org.firstinspires.ftc.teamcode.Paths
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain
import org.firstinspires.ftc.teamcode.subsystems.Gate
import org.firstinspires.ftc.teamcode.subsystems.Gate.instant
import org.firstinspires.ftc.teamcode.subsystems.Intake
import org.firstinspires.ftc.teamcode.subsystems.LED
import org.firstinspires.ftc.teamcode.subsystems.MechanismRoutines
import org.firstinspires.ftc.teamcode.subsystems.Shooter
import org.firstinspires.ftc.teamcode.subsystems.Transfer

@NextTeleop("TeleOp")
class TeleOp(val robot: Allanite) : NextOpMode(robot) {

    val g1 = PanelsGamepad.firstManager
    val driver = CommandGamepad(gamepad1)
    val operator = CommandGamepad(gamepad2)

    init {
        Allanite.globalOnInit(JoinedTelemetry(telemetry))
    }

    override fun start() {
        Allanite.globalOnStart()
        buildDriverControls()

    }

    fun buildDriverControls() {
        Drivetrain.mecanumDriveFieldCentric(
            Drivetrain.frontLeft,
            Drivetrain.frontRight,
            Drivetrain.backLeft,
            Drivetrain.backRight,
            Drivetrain.imu,
            gamepad1
        ).schedule()



        driver.rightStickButton.toggleOnTrue(
            instant {
                Drivetrain.imu.resetYaw()
            }
        ) // Reset IMU

        driver.a.toggleOnTrue(
            instant {
                Allanite.follower.setPose(Paths.factory.of(8.21, 135.79, 0.0))
            }
        )

        operator.rightTrigger.isOver(0.5).toggleOnTrue(MechanismRoutines.Intake() ).toggleOnFalse(MechanismRoutines.StopIntake() )

        operator.leftTrigger.isOver(0.5).toggleOnTrue(Intake.reverse() ).toggleOnFalse( Intake.slowOut() )

        operator.leftBumper.toggleOnTrue(MechanismRoutines.BeginShoot() ).toggleOnFalse(MechanismRoutines.StopIntake() )

        operator.rightBumper.toggleOnTrue(
            command {
                await(Intake.start())
                await(Transfer.slowOut())
            }).toggleOnFalse(MechanismRoutines.StopIntake())

        operator.a.whileTrue(command {GlobalVars.AUTO_AIM = false}).whileFalse(command { GlobalVars.AUTO_AIM = true })
    }

    override fun end() {
        Shooter.stop()
    }
}