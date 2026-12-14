import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private List<Faculty> faculties = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void addFaculty(Faculty f) {
        if (!faculties.contains(f)) {
            faculties.add(f);
        }
    }

    public List<Faculty> getFaculties() { return faculties; }

    public int getTotalEmployees() {
        return Employee.getCounter();
    }

    @Override
    public String toString() {
        return "University{name='" + name + "', faculties=" + faculties.size() + "}";
    }
}