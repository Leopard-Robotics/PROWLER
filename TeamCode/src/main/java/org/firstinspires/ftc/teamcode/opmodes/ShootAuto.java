package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;

@Autonomous(name = "ShootAuto")
public class ShootAuto extends LinearOpMode {
    public static final long SPIN_UP_TIME_MS = 3000;
    public static final long SHOOT_TIME_MS = 15000;

    @Override
    public void runOpMode() {
        Intake intake = new Intake(hardwareMap);
        Transfer transfer = new Transfer(hardwareMap);
        Shooter shooter = new Shooter(hardwareMap);

        waitForStart();
        if (isStopRequested()) return;

        ElapsedTime timer = new ElapsedTime();

        // Spin up the flywheel with the gate closed
        while (opModeIsActive() && timer.milliseconds() < SPIN_UP_TIME_MS) {
            shooter.shoot();
        }

        // Open the gate and feed balls into the flywheel
        transfer.open();
        intake.in();
        timer.reset();
        while (opModeIsActive() && timer.milliseconds() < SHOOT_TIME_MS) {
            shooter.shoot(); // keep re-reading battery voltage as it sags
        }

        // Shut everything down
        intake.stop();
        transfer.close();
        shooter.stop();
    }
}
