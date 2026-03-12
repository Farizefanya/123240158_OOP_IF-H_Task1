package berkendara.model;

public class Instructor {
    private String name;
    private String instructorId;

    public Instructor(String name, String instructorId) {
        this.setName(name);
        this.setInstructorId(instructorId);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(String instructorId) {
        if (instructorId == null || instructorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor ID cannot be empty.");
        }
        this.instructorId = instructorId.trim();
    }

    public void giveExamClearance(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        student.setExamClearance(true);
    }
}
