package org.firstinspires.ftc.teamcode;

public enum Hardware {
    // Motors
    COLLECTER("intake"),
    THROWING_WHEEL("shooter"),
    LEFT_DRIVE("leftDrive"),
    RIGHT_DRIVE("rightDrive"),
    COLLECTOR("intake"),
    // Servos
    POLLEN_SWITCH("pollenSwitch"),
    INDEXER("indexer"),
    // Usb Devices
    CAMERA("Webcam 1"),
    // 12C Bus 0
    IMU("imu");
    // IMU has a gyroscope speedometer and magnometer

    public String asString;
    Hardware(String name){
        this.asString = name;
    }
}
