package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Transfer {
    public static final double OPEN = 1.0;
    public static final double CLOSED = 0.0;

    private final Servo transfer;

    public Transfer(HardwareMap hardwareMap) {
        transfer = hardwareMap.get(Servo.class, "transfer");
        close();
    }

    public void open() {
        transfer.setPosition(OPEN);
    }

    public void close() {
        transfer.setPosition(CLOSED);
    }
}
