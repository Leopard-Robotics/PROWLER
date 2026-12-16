package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

/** Drives straight forward for a fixed amount of time. No Pedro, no encoders, just time. */
@Autonomous(name = "MoveStraightAuto")
public class MoveStraightAuto extends LinearOpMode {
    public static final double DRIVE_POWER = 0.5;
    public static final double DRIVE_TIME_SECONDS = 0.5;

    @Override
    public void runOpMode() {
        DcMotor fl = hardwareMap.get(DcMotor.class, "fl");
        DcMotor fr = hardwareMap.get(DcMotor.class, "fr");
        DcMotor bl = hardwareMap.get(DcMotor.class, "bl");
        DcMotor br = hardwareMap.get(DcMotor.class, "br");

        fl.setDirection(DcMotorSimple.Direction.REVERSE);
        bl.setDirection(DcMotorSimple.Direction.REVERSE);
        fr.setDirection(DcMotorSimple.Direction.FORWARD);
        br.setDirection(DcMotorSimple.Direction.FORWARD);

        DcMotor[] motors = {fl, fr, bl, br};
        for (DcMotor motor : motors) {
            motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }

        waitForStart();
        if (isStopRequested()) return;

        ElapsedTime timer = new ElapsedTime();
        for (DcMotor motor : motors) motor.setPower(DRIVE_POWER);

        while (opModeIsActive() && timer.seconds() < DRIVE_TIME_SECONDS) {
            telemetry.addData("Time", "%.2f / %.2f s", timer.seconds(), DRIVE_TIME_SECONDS);
            telemetry.update();
        }

        for (DcMotor motor : motors) motor.setPower(0);
    }
}
