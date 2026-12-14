import java.util.ArrayList;
import java.util.List;

public class Student {

    private String name;
    private List<Course> enrolledCourses;

    public Student(String name) {
        this.name = name;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void enrollToCourse(Course course) {
        if (course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
            System.out.println("Студент " + this.name + " успешно записан на курс: " + course.getName());
        } else {
            System.out.println("Студент " + this.name + " уже записан на этот курс или курс не существует.");
        }
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', courses=" + enrolledCourses.size() + "}";
    }
}