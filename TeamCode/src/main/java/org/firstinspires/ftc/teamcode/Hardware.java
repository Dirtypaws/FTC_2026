package org.firstinspires.ftc.teamcode;

public enum Hardware {
    THROWING_WHEEL("throwing_wheel"),
    LEFT_DRIVE("left_drive"),
    RIGHT_DRIVE("right_drive");
    public String asString;
    Hardware(String name){
        this.asString = name;
    }
}
