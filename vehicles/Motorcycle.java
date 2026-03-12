package berkendara.vehicles;

public class Motorcycle extends Vehicle {
    public Motorcycle() {
        super("Motorcycle", 2);
    }

    @Override
    public String getExamFocus() {
        return "Balance, turning, and braking control";
    }
}
