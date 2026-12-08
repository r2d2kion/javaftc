public class ToyRobot {
    private String name;
    private String color;
    private int xPositon;
    private int yPosition;
    private String direction;


    private boolean powerOn;

    public static int getTotalRobotsCreated() {
        return totalRobotsCreated;
    }

    public static void setTotalRobotsCreated(int totalRobotsCreated) {
        ToyRobot.totalRobotsCreated = totalRobotsCreated;
    }

    private static int totalRobotsCreated = 0;
    public ToyRobot(){
        name = "Robot Krish";
        color = "Blue";
        xPositon = 0;
        yPosition = 0;
        direction = "North";
        powerOn = false;
        totalRobotsCreated ++;
    }
    public ToyRobot(String nm, String Clr, int x, int y, String dir){
        name = nm;
        color = Clr;
        xPositon = x;
        yPosition = y;
        direction = dir;
        powerOn = false;
        totalRobotsCreated ++;
    }


    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getxPositon() {
        return xPositon;
    }

    public int getyPosition() {
        return yPosition;
    }

    public String getDirection() {
        return direction;
    }

    public boolean isPowerOn() {
        return powerOn;
    }


    public void setPowerOn(boolean powerOn) {
        this.powerOn = powerOn;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setxPositon(int xPositon) {
        this.xPositon = xPositon;
    }

    public void setyPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }
    public void turnON(){
        this.powerOn = true;
    }

    public void turnOff(){
        this.powerOn = false;
    }

}
