public class Fan {
    int Slow = 1;
    int Medium = 2;
    int Fast = 3;
    String color = "blue";
    private int speed = Slow;
    private boolean on = false;
    private double radius = 5;
    public Fan() {
    }
    public int setSpeed(int speed) {
        this.speed = speed;
        return speed;
    }
    public int getSpeed() {
        return speed;
    }
    public void setState(boolean on) {
        this.on = on;
    }
    public boolean isOn() {
        return on;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    public String toString(boolean on) {
        if (on) {
            return "speed = " + speed + ", color = " + color + ", radius = " + radius;
        } else {
            return "Fan is off: color = " + color + ", radius = " + radius;
        }
    }
}
