package org.firstinspires.ftc.teamcode.opModes.autos

import com.bylazar.telemetry.JoinedTelemetry
import com.pedropathing.ivy.Command
import com.pedropathing.math.Pose
import dev.nextftc.robot.coroutine.command
import dev.nextftc.robot.opmode.NextAutonomous
import dev.nextftc.robot.opmode.NextOpMode
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.Allanite
import org.firstinspires.ftc.teamcode.AutoRoutines
import org.firstinspires.ftc.teamcode.GlobalVars
import org.firstinspires.ftc.teamcode.Paths
import org.firstinspires.ftc.teamcode.subsystems.Shooter

@NextAutonomous()
class AutoTest(robot: Allanite) : NextOpMode(robot) {
    init {
        Allanite.globalOnInit(JoinedTelemetry(telemetry))
        autoSelection(CommandGamepad(gamepad1)).schedule()
    }

    override fun start() {
        Allanite.globalOnStart()

        Paths.initialize(autoStartPos)
        selectedAuto().schedule()
    }

    override fun end() {
        Shooter.stop()
        GlobalVars.FINAL_AUTO_POS = Allanite.follower.pose()
    }
}

var nextSelectionStep = "Alliance"

var autoStartPos: Pose = Paths.factory.of(0.0,0.0,0.0)

fun selectedAuto(): Command {
    return when (GlobalVars.AUTO_SIDE) {
        "Left" ->
            AutoRoutines.leftAuto()
        "Right" if !GlobalVars.RIGHT_AUTO_PARK ->
            AutoRoutines.rightAuto()
        "Right" ->
            AutoRoutines.rightAuto().then(AutoRoutines.leftAuto()) //Run the right auto, then park
        else -> command {  }
    }
}
fun autoSelection(gamepad: CommandGamepad): Command = Command.build()
    .setStart { nextSelectionStep = "Alliance" }
    .setExecute {
        if (nextSelectionStep == "Alliance") {
            Allanite.telemetry.addLine("Are you on the red alliance?")
            Allanite.telemetry.addLine("Press A 5 times if you are, press B 5 times if you are not")
            if (gamepad.a.multiPress(5, 3.0).getAsBoolean()) {
                GlobalVars.RED_ALLIANCE = true
                nextSelectionStep = "Side"
            } else if (gamepad.b.multiPress(5,3.0).getAsBoolean()) {
                GlobalVars.RED_ALLIANCE = false
                nextSelectionStep = "Side"
            }
        }
        if (nextSelectionStep == "Side") {
            Allanite.telemetry.addLine("Are you on the left side?")
            Allanite.telemetry.addLine("Press A 5 times if you are, press B 5 times if you are not")
            if (gamepad.a.multiPress(5, 3.0).getAsBoolean()) {
                GlobalVars.AUTO_SIDE = "Left"
                Paths.initialize(Paths.factory.of(Paths.leftStartPos.x(), Paths.leftStartPos.y(), Paths.leftStartPos.heading()))
                nextSelectionStep = "Delay"
            } else if (gamepad.b.multiPress(5, 3.0).getAsBoolean()) {
                GlobalVars.AUTO_SIDE = "Right"
                Paths.initialize(Paths.factory.of(Paths.rightStartPos.x(), Paths.rightStartPos.y(), Paths.rightStartPos.heading()))
                nextSelectionStep = "Park"
            }
        }

        if (nextSelectionStep == "Park") {
            Allanite.telemetry.addLine("Do you wish to park?")
            Allanite.telemetry.addLine("Press A 5 times if you do, press B 5 times if you don't")
            if (gamepad.a.multiPress(5, 3.0).getAsBoolean()) {
                GlobalVars.RIGHT_AUTO_PARK = true
                nextSelectionStep = "Done"
            } else if (gamepad.b.multiPress(5, 3.0).getAsBoolean()) {
                GlobalVars.RIGHT_AUTO_PARK = false
                nextSelectionStep = "Done"
            }
        }

        if (nextSelectionStep == "Delay") {
            Allanite.telemetry.addLine("Set the delay before shooting")
            Allanite.telemetry.addLine("Press dpadUp to increase delay, press dpadDown to decrease delay")
            Allanite.telemetry.addLine("Press Back 5 times to confirm")
            if (gamepad.dpadUp.debounce(1.0).getAsBoolean()) {
                AutoRoutines.leftAutoDelay += 1.0
            } else if (gamepad.dpadDown.debounce(1.0).getAsBoolean()) {
                AutoRoutines.leftAutoDelay -= 1.0
            } else if (gamepad.back.multiPress(5, 3.0).getAsBoolean()) {
                nextSelectionStep = "Done"
            }
        }

        Allanite.telemetry.update()
    }
    .setDone {
        nextSelectionStep == "Done"

    }
    .setEnd {
        Allanite.telemetry.clear()
        Allanite.telemetry.addLine("Selection Complete")
        Allanite.telemetry.addLine("READY!")
        Allanite.telemetry.update()
    }