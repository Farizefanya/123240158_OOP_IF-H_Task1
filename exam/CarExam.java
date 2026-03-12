package berkendara.exam;

import berkendara.model.Student;
import berkendara.vehicles.Car;
import berkendara.vehicles.Vehicle;

public class CarExam implements Exam {
    private final Vehicle vehicle;

    public CarExam() {
        this.vehicle = new Car();
    }

    @Override
    public void startExam(Student student) {
        System.out.println("Student: " + student.getName());
        System.out.println("Vehicle Exam: " + vehicle.getType());
        System.out.println("Status: " + (student.isEligibleForExam()
                ? "Allowed to take exam"
                : "Not eligible for exam"));
        System.out.println();
    }
}
