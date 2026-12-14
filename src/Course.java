import java.util.ArrayList;
import java.util.List;

public class Course {
    private static final int MAX_STUDENTS = 30;
    private Lecturer lecturer;

    private int id;
    private String name;
    private float hours;
    private List<Student> students = new ArrayList<>();

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public float getHours() { return hours; }
    public void setHours(float hours) { this.hours = hours; }

    public boolean isAvailable() {
        return students.size() < MAX_STUDENTS;
    }

    public void addStudent(Student s) {
        if (!students.contains(s)) {
            students.add(s);
        }
    }

    public List<Student> getStudents() { return students; }

    @Override
    public String toString() {
        return "Course{id=" + id + ", name='" + name + "', hours=" + hours + "}";
    }

    public Lecturer getLecturer() {
        return lecturer;
    }
    
    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }
}