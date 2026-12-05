package org.firstinspires.ftc.teamcode.twenty403.commands.auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {

    private static final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(11.265, 87.872, 90);
    private final Pose gardenStart = poseFactory.of(59, 12, -90);
    private final Pose point1Control1 = poseFactory.of(16.565, 20.2398, 0);
    private final Pose gardenIntake = poseFactory.of(11, 10, -90);
    private final Pose point2Control1 = poseFactory.of(16, 46, 0);
    private final Pose point3Start = poseFactory.of(16.5416, 12.1836, -90);
    private final Pose point3 = poseFactory.of(57.6944, 14.8357, -90);
    private final Pose point3Control1 = poseFactory.of(26.9306, 53.832, 0);
    private final Pose gardenPark = poseFactory.of(14.0421, 93.099, -90);
    private final Pose point4Control1 = poseFactory.of(15.5412, 36.8921, 0);
    private final Pose northStart = poseFactory.of(10, 135.7, 90);
    private final Pose northToLaunchControl = poseFactory.of(61.81, 98.04, 0);
    private final Pose northPark = poseFactory.of(17, 119, 90);
    private final Pose northLaunch = poseFactory.of(62.46, 130.98, 90);
    private final Pose northLaunchControl = poseFactory.of(59, 109, 0);

    public Path pathStartToGardenLaunch() {
        return Paths.curve(start, point1Control1, gardenStart).constant(gardenStart);
    }

    public Path pathGardenLaunchToGarden() {
        return Paths.curve(gardenStart, point2Control1, gardenIntake).constant(gardenStart);
    }

    public Path pathGardenToGardenLaunch() {
        return Paths.curve(gardenIntake, point3Control1, gardenStart).constant(gardenStart);
    }

    public Path pathGardenLaunchToPark() {
        return Paths.curve(gardenStart, point4Control1, gardenPark).constant(gardenStart);
    }

    public Path pathGardenToNorthLaunch() {
        Pose inbetween = new Pose(60, 37);
        return Paths.path(
            Paths.curve(gardenIntake, new Pose(61, 15), inbetween).constant(northLaunch),
            Paths.line(inbetween, new Pose(62.46, 130.98)).constant(northLaunch)
        );
        //        return Paths.curve(northLaunch, new Pose(67,-88), gardenPark).constant(northLaunch);
    }

    public Path pathNorthLaunchToGardenPark() {
        Pose inbetween2 = new Pose(60, 26);
        return Paths.path(
            Paths.line(northLaunch, inbetween2).constant(northLaunch),
            Paths.curve(inbetween2, new Pose(20, 24), gardenPark).linear(
                northLaunch.heading(),
                gardenPark.heading()
            )
        );
    }

    public Path NorthStartToLaunch() {
        return Paths.curve(northStart, northToLaunchControl, northLaunch).constant(northStart);
    }

    public Path NorthLaunchToPark() {
        return Paths.curve(northLaunch, northLaunchControl, northPark).constant(northLaunch);
    }
}
