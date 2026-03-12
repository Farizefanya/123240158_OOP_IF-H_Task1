package berkendara.model;

public class Student {
    private String name;
    private String nik;
    private int trainingSessions;
    private boolean examClearance;

    public Student(String name, String nik) {
        this.setName(name);
        this.setNik(nik);
        this.trainingSessions = 0;
        this.examClearance = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getNik() {
        return nik;
    }

    public void setNik(String nik) {
        if (nik == null || nik.trim().isEmpty()) {
            throw new IllegalArgumentException("Student NIK cannot be empty.");
        }
        this.nik = nik.trim();
    }

    public int getTrainingSessions() {
        return trainingSessions;
    }

    public boolean hasExamClearance() {
        return examClearance;
    }

    public void setExamClearance(boolean examClearance) {
        this.examClearance = examClearance;
    }

    public void addTrainingSession() {
        trainingSessions++;
    }

    public void addTrainingSessions(int totalSessions) {
        if (totalSessions < 0) {
            throw new IllegalArgumentException("Training sessions cannot be negative.");
        }
        trainingSessions += totalSessions;
    }

    public boolean isEligibleForExam() {
        return trainingSessions >= 3 || examClearance;
    }
}
