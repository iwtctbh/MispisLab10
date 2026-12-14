import java.util.ArrayList;
import java.util.List;

public class Institute {
    private String name;
    private String address;
    private List<ResearchAssociate> employees = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public void addEmployee(ResearchAssociate e) {
        if (!employees.contains(e)) {
            employees.add(e);
        }
    }

    public List<ResearchAssociate> getEmployees() { return employees; }

    @Override
    public String toString() {
        return "Institute{name='" + name + "', address='" + address + "'}";
    }
}