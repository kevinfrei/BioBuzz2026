package org.firstinspires.ftc.teamcode.twenty403.opmodes.autos;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.technototes.library.command.CommandScheduler;
import com.technototes.library.command.ParallelRaceGroup;
import com.technototes.library.command.SequentialCommandGroup;
import com.technototes.library.command.WaitCommand;
import com.technototes.library.structure.CommandOpMode;
import com.technototes.library.util.Alliance;
import org.firstinspires.ftc.teamcode.twenty403.Hardware;
import org.firstinspires.ftc.teamcode.twenty403.Robot;
import org.firstinspires.ftc.teamcode.twenty403.commands.PedroPathCommand;
import org.firstinspires.ftc.teamcode.twenty403.commands.auto.AutoCommands;
import org.firstinspires.ftc.teamcode.twenty403.commands.auto.AutoPaths;

@Configurable
@Autonomous(name = "TwoTipAuto", preselectTeleOp = "2 Controller Drive \uD83D\uDDFF")
@SuppressWarnings("unused")
public class TwoTipAuto extends CommandOpMode {

    public static double GARDEN_INTAKE_TIMEOUT = 4;
    public Robot robot;
    public Hardware hardware;
    public AutoPaths paths;
    private PanelsTelemetry panelsTelemetry;
    private Limelight3A limelight;

    @Override
    public void uponInit() {
        hardware = new Hardware(hardwareMap);
        robot = new Robot(hardware, Alliance.BLUE);
        paths = new AutoPaths();
        panelsTelemetry = PanelsTelemetry.INSTANCE;
        //robot.follower.setPose(PedroConstants.Poses.South);
        robot.follower.setPose(paths.pathGardenLaunchToGarden().get(0));
        CommandScheduler.scheduleForState(
            new SequentialCommandGroup(
                AutoCommands.Intake(robot),
                AutoCommands.AutoFirePollen(robot),
                new SequentialCommandGroup(
                    new PedroPathCommand(robot.follower, paths.pathGardenLaunchToGarden()),
                    new WaitCommand(1.5)
                ).withTimeout(GARDEN_INTAKE_TIMEOUT),
                new PedroPathCommand(robot.follower, paths.pathGardenToGardenLaunch()).withTimeout(
                    4.0
                ),
                AutoCommands.AutoFirePollen(robot),
                AutoCommands.StopIntake(robot),
                new PedroPathCommand(robot.follower, paths.pathGardenLaunchToPark()),
                CommandScheduler::terminateOpMode
            ),
            OpModeState.RUN
        );
    }

    @Override
    public void runLoop() {}
}
