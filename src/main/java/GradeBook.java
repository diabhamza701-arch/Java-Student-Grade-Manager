import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Stores students and provides operations for managing the grade book.
 */
public class GradeBook {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }
        students.put(student.getId(), student);
    }

    public Student findStudent(String id) {
        return students.get(id);
    }

    public Collection<Student> getAllStudents() {
        return students.values();
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }
}
