package org.firstinspires.ftc.teamcode.compAutos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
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

@Autonomous
public class BareMinimum extends OpMode{
    private Follower follower;
    private Shooter shooter;
    private Intake intake;
    private Loaders loader;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose startPose = poseFactory.of(56, 0, 90);
    private final Pose path1 = poseFactory.of(56, 36, 90);
    private final Pose path2Start = poseFactory.of(56, 36, 180);
    private final Pose path2 = poseFactory.of(3, 100, 90);
    private final Pose path2Control1 = poseFactory.of(3, 36, 0);

    public Path path1() {
        return Paths.line(startPose, path1).linear(startPose, path1);
    }

    public Path path2() {
        return Paths.curve(path2Start, path2Control1, path2).linear(path2Start, path2);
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
                startShoot(),
                waitMs(1000),
                startLoad(),
                waitMs(4000),
                parallel(endShoot(), endLoad()),
                follow(follower, path2())
        );
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}
