package berkendara.vehicles;

public abstract class Vehicle {
    private String type;
    private int wheels;

    protected Vehicle(String type, int wheels) {
        this.type = type;
        this.wheels = wheels;
    }

    public String getType() {
        return type;
    }

    public int getWheels() {
        return wheels;
    }

    public abstract String getExamFocus();
}
