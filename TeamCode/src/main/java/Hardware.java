public enum Hardware {
    //motors
    THROWING_WHEEL("throwing_wheel"),
    LEFT_DRIVE("left_drive"),
    RIGHT_DRIVE("right_drive");
    // servos
    public String asString;
    Hardware(String name){
        this.asString = name;
    }
}
