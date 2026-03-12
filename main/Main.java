package berkendara.main;

import berkendara.exam.BusExam;
import berkendara.exam.CarExam;
import berkendara.exam.Exam;
import berkendara.exam.MotorcycleExam;
import berkendara.model.Instructor;
import berkendara.model.Student;

public class Main {
    public static void main(String[] args) {
        Student andi = new Student("Andi", "3173000000000001");
        andi.addTrainingSessions(3);

        Student budi = new Student("Budi", "3173000000000002");
        budi.addTrainingSession();

        Student cici = new Student("Cici", "3173000000000003");
        Instructor instructor = new Instructor("Pak Joko", "INS-01");
        instructor.giveExamClearance(cici);

        Exam[] exams = {
            new MotorcycleExam(),
            new CarExam(),
            new BusExam()
        };

        Student[] students = {andi, budi, cici};

        for (int i = 0; i < exams.length; i++) {
            exams[i].startExam(students[i]);
        }
    }
}
