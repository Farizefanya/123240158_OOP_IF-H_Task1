package berkendara.exam;

import berkendara.model.Student;
import berkendara.vehicles.Bus;
import berkendara.vehicles.Vehicle;

public class BusExam implements Exam {
    private final Vehicle vehicle;

    public BusExam() {
        this.vehicle = new Bus();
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
