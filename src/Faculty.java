import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private List<Institute> institutes = new ArrayList<>();
    private Employee dean;

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void addInstitute(Institute i) {
        if (!institutes.contains(i)) {
            institutes.add(i);
        }
    }

    public List<Institute> getInstitutes() { return institutes; }
    public Employee getDean() { return dean; }
    public void setDean(Employee dean) { this.dean = dean; }

    @Override
    public String toString() {
        return "Faculty{name='" + name + "'}";
    }
}