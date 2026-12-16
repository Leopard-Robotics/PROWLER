package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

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

        // Spin up the flywheel with the gate closed
        shooter.shoot();
        sleep(SPIN_UP_TIME_MS);

        // Open the gate and feed balls into the flywheel
        transfer.open();
        intake.in();
        sleep(SHOOT_TIME_MS);

        // Shut everything down
        intake.stop();
        transfer.close();
        shooter.stop();
    }
}
