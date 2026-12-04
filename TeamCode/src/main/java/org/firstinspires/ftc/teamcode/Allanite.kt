package org.firstinspires.ftc.teamcode

import com.bylazar.field.FieldManager
import com.bylazar.field.PanelsField
import com.bylazar.opmodecontrol.ActiveOpMode
import com.bylazar.panels.Panels
import com.bylazar.panels.PanelsConfig
import com.bylazar.telemetry.JoinedTelemetry
import com.bylazar.telemetry.PanelsTelemetry
import com.bylazar.telemetry.TelemetryManager
import com.pedropathing.follower.Follower
import dev.nextftc.hardware.RobotController
import dev.nextftc.hardware.RobotController.hardwareMap
import dev.nextftc.robot.Mechanism
import dev.nextftc.robot.NextRobot
import dev.nextftc.telemetry.Telemetry
import dev.nextftc.units.Degrees
import dev.nextftc.units.unittypes.AngleUnit
import org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry
import org.firstinspires.ftc.teamcode.GlobalVars.OPMODE_START_TIME
import org.firstinspires.ftc.teamcode.pedro.Constants
import org.firstinspires.ftc.teamcode.pedro.DrivetrainCommands
import org.firstinspires.ftc.teamcode.subsystems.Gate
import org.firstinspires.ftc.teamcode.subsystems.Intake
import org.firstinspires.ftc.teamcode.subsystems.LED
import org.firstinspires.ftc.teamcode.subsystems.Shooter
import org.firstinspires.ftc.teamcode.subsystems.Transfer
import org.firstinspires.ftc.teamcode.subsystems.Turret
import org.opencv.android.Utils
import kotlin.math.cos
import kotlin.math.sin

object Allanite : NextRobot {
    override val mechanisms by lazy { setOf(Gate, Intake, Shooter, Turret, Transfer) }
    val panelsField = PanelsField.field
    lateinit var telemetry: org.firstinspires.ftc.robotcore.external.Telemetry

    init {
        panelsField.init()
        panelsField.setOffsets(PanelsField.presets.PEDRO_PATHING)
    }


    private var _follower: Follower? = null

    val follower: Follower
        get() {
            if (_follower == null) {
                _follower = Constants.create(hardwareMap)
            }
            return _follower!!
        }

    fun globalOnInit(telemetry: org.firstinspires.ftc.robotcore.external.Telemetry) {
        this.telemetry = telemetry
    }


    fun globalOnStart() {
        OPMODE_START_TIME = System.currentTimeMillis()
        DrivetrainCommands.initCommands(this)
    }

    override fun periodic() {
        follower.update()
        GlobalVars.SHOOTER_AIM = AutoAimCalcs.calculateAim(follower.pose())
        telemetry.update()
//        Logger.log(
//            System.currentTimeMillis() - OPMODE_START_TIME,
//            follower.pose(),
//            Turret.targetPosition.into(Degrees),
//            Turret.turretPos.into(Degrees),
//            Shooter.targetRPM,
//            Shooter.motor.encoderVelocity.magnitude,
//            Shooter.motor.throttle
//        )
        panelsField.cursorX = follower.pose().x()
        panelsField.cursorY = follower.pose().y()
        panelsField.cursorHeading = follower.pose().heading()
        panelsField.alignedRect( 14.42149,16.05929)
        panelsField.update()
    }

    /**
     * Aligned rectangle that uses cursorX, cursorY, and cursorHeading
     */
    fun FieldManager.alignedRect(w: Double, h: Double) {
        val h = Math.toRadians(this.cursorHeading)

        val halfWidth = w / 2.0
        val halfHeight = h / 2.0

        val dx = cos(h) * halfWidth
        val dy = sin(h) * halfWidth

        val px = -sin(h) * halfHeight
        val py = cos(h) * halfHeight

        val corners = listOf(
            Pair(cursorX - dx - px, cursorY - dy - py),
            Pair(cursorX + dx - px, cursorY + dy - py),
            Pair(cursorX + dx + px, cursorY + dy + py),
            Pair(cursorX - dx + px, cursorY - dy + py)
        )

        corners.forEach {
            line(it.first, it.second)
        }
    }
}

