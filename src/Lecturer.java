import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {

    private List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String fieldOfStudy) {
        super(ssNo, name, fieldOfStudy);
    }

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void teachCourse(Course c) {
        if (!courses.contains(c)) {
            courses.add(c);
            c.setLecturer(this);
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void notifyNewStudent(Student s) {
        System.out.println("Преподаватель " + name + " уведомлён: новый студент " + s.getName());
    }
}