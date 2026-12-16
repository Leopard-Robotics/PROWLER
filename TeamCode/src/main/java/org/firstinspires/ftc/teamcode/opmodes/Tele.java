package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;

@TeleOp(name = "Tele")
public class Tele extends LinearOpMode {
    @Override
    public void runOpMode() {
        Drivetrain drivetrain = new Drivetrain(hardwareMap);
        Intake intake = new Intake(hardwareMap);
        Transfer transfer = new Transfer(hardwareMap);
        Shooter shooter = new Shooter(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            // Gamepad 1: driving
            drivetrain.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

            // Gamepad 2: left bumper = transfer (gate open + intake in), otherwise triggers run the intake
            if (gamepad2.left_bumper) {
                transfer.open();
                intake.in();
            } else {
                transfer.close();
                intake.setPower(gamepad2.right_trigger - gamepad2.left_trigger);
            }

            // Gamepad 2: right bumper = shooter
            if (gamepad2.right_bumper) {
                shooter.shoot();
            } else {
                shooter.stop();
            }
        }
    }
}
