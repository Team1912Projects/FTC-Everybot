package org.firstinspires.ftc.teamcode.opmodes.testing;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPath extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose point1 = poseFactory.of(55.9993, 9.1836, -89.9638);
    private final Pose path2Start = poseFactory.of(55.9993, 9.1836, 90);
    private final Pose path2 = poseFactory.of(17.03, 45.71, 180);
    private final Pose point3 = poseFactory.of(11.938, 45.5314, -177.9908);
    private final Pose point4 = poseFactory.of(18.6984, 45.3108, 178.1316);
    private final Pose point5 = poseFactory.of(33.4775, 103.8289, -104.174);
    private final Pose point6 = poseFactory.of(59.8824, 118.5081, -150.9291);
    private final Pose point7 = poseFactory.of(60.0357, 130.1264, -90.7559);
    private final Pose point8 = poseFactory.of(46.1856, 116.3924, -135.241);
    private final Pose point9 = poseFactory.of(46.1253, 127.8922, 90.3004);
    private final Pose point10 = poseFactory.of(59.8144, 127.2234, 90);
    private final Pose point11 = poseFactory.of(60.04, 130.89, -93.5203);
    private final Pose point12 = poseFactory.of(43.6754, 112.3975, 48.4934);
    private final Pose point13 = poseFactory.of(10.2152, 111.9893, 0.699);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6()),
                follow(follower, path7()),
                follow(follower, path8()),
                follow(follower, path9()),
                follow(follower, path10()),
                follow(follower, path11()),
                follow(follower, path12()),
                follow(follower, path13())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.line(start, point1).reverseTangent();
    }

    public Path path2() {
        return Paths.line(path2Start, path2).linear(path2Start, path2);
    }

    public Path path3() {
        return Paths.line(path2, point3).tangent();
    }

    public Path path4() {
        return Paths.line(point3, point4).reverseTangent();
    }

    public Path path5() {
        return Paths.line(point4, point5).reverseTangent();
    }

    public Path path6() {
        return Paths.line(point5, point6).reverseTangent();
    }

    public Path path7() {
        return Paths.line(point6, point7).reverseTangent();
    }

    public Path path8() {
        return Paths.line(point7, point8).tangent();
    }

    public Path path9() {
        return Paths.line(point8, point9).tangent();
    }

    public Path path10() {
        return Paths.line(point9, point10).constant(point10);
    }

    public Path path11() {
        return Paths.line(point10, point11).reverseTangent();
    }

    public Path path12() {
        return Paths.line(point11, point12).reverseTangent();
    }

    public Path path13() {
        return Paths.line(point12, point13).reverseTangent();
    }
}
