//package org.firstinspires.ftc.teamcode.opModes.autos
//
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous
//import dev.nextftc.robot.opmode.NextAutonomous
//import dev.nextftc.robot.opmode.NextOpMode
//import org.firstinspires.ftc.teamcode.Allanite
//import org.firstinspires.ftc.teamcode.AutoRoutines
//import org.firstinspires.ftc.teamcode.GlobalVars
//import org.firstinspires.ftc.teamcode.Paths
//import org.firstinspires.ftc.teamcode.subsystems.Shooter
//
//@NextAutonomous(name = "Right Auto BLUE")
//class RightAutoBLUE(robot: Allanite) : NextOpMode(robot) {
//
//    init {
//        Allanite.globalOnInit(telemetry)
//    }
//    override fun start() {
//        Allanite.globalOnStart()
//        GlobalVars.RED_ALLIANCE = false
//        Paths.initialize(Paths.rightStartPos)
//        AutoRoutines.rightAuto().schedule()
//    }
//
//    override fun end() {
//        Shooter.stop()
//        GlobalVars.FINAL_AUTO_POS = Allanite.follower.pose()
//    }
//}