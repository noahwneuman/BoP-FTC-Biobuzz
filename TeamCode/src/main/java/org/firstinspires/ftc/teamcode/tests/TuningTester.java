package org.firstinspires.ftc.teamcode.tests;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.resources.Intake;
import org.firstinspires.ftc.teamcode.resources.Loaders;
import org.firstinspires.ftc.teamcode.resources.Shooter;
@Autonomous @Deprecated
public class TuningTester extends OpMode {

    private Follower follower;
    private Shooter shooter;
    private Intake intake;
    private Loaders loader;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose startPose = poseFactory.of(56, 0, 90);
    private final Pose path1 = poseFactory.of(56, 36, 90);
    private final Pose path2Start = poseFactory.of(56, 36, 180);
    private final Pose path2 = poseFactory.of(42, 36, 180);
    private final Pose path3Start = poseFactory.of(42, 36, 180);
    private final Pose path3 = poseFactory.of(4, 107, 90);
    private final Pose path3Control1 = poseFactory.of(4, 36, 0);
    public Path path1() {
        return Paths.line(startPose, path1).linear(startPose, path1);
    }

    public Path path2() {
        return Paths.line(path2Start, path2).linear(path2Start, path2);
    }

    public Path path3() {
        return Paths.curve(path3Start, path3Control1, path3).linear(path3Start, path3);
    }

    @Override
    public void init() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);

        shooter = new Shooter(hardwareMap);
        intake = new Intake(hardwareMap);
        loader = new Loaders(hardwareMap);
    }
    @Override
    public void start() {
        schedule(autoRoutine());
    }
    private Command startShoot() {
        return instant(() -> shooter.activate(1));
    }

    private Command endShoot() {
        return instant(() -> shooter.activate(0));
    }

    private Command startIntake() {
        return instant(() -> intake.spin(1));
    }

    private Command endIntake() {
        return instant(() -> intake.spin(0));
    }

    private Command startLoad() {
        return instant(() -> loader.autoLoad(1));
    }

    private Command endLoad() {
        return instant(() -> loader.autoLoad(0));
    }

    private Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
//                startShoot(),
//                waitMs(1000),
//                startLoad(),
//                waitMs(3000),
//                parallel(endLoad(), endShoot()),
                follow(follower, path2()),
                follow(follower, path3())
//                parallel(follow(follower, path3()), startIntake()),
//                endIntake()
        );
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}