package berkendara.vehicles;

public class Bus extends Vehicle {
    public Bus() {
        super("Bus", 6);
    }

    @Override
    public String getExamFocus() {
        return "Wide-turn handling and passenger safety awareness";
    }
}
