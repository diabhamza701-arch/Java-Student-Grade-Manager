import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents one student and the grades recorded for that student.
 */
public class Student {
    private final String id;
    private final String name;
    private final List<Double> grades;

    public Student(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        this.id = id.trim();
        this.name = name.trim();
        this.grades = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Double> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    public void addGrade(double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        for (double grade : grades) {
            total += grade;
        }
        return total / grades.size();
    }

    public boolean hasGrades() {
        return !grades.isEmpty();
    }
}
