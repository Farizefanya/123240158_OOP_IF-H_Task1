package berkendara.vehicles;

public class Car extends Vehicle {
    public Car() {
        super("Car", 4);
    }

    @Override
    public String getExamFocus() {
        return "Parking, lane discipline, and traffic awareness";
    }
}
