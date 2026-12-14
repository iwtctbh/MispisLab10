import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {

    private String fieldOfStudy;

    public ResearchAssociate(int ssNo, String name, String fieldOfStudy) {
        super(ssNo, name, null);
        this.fieldOfStudy = fieldOfStudy;
    }

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    @Override
    public String toString() {
        return "ResearchAssociate{ssNo=" + ssNo + ", name='" + name +
                "', fieldOfStudy='" + fieldOfStudy + "'}";
    }

    private List<Participation> participations = new ArrayList<>();

    public void joinProject(Project project, int hours) {
        Participation p = new Participation(this, project, hours);
        participations.add(p);
        project.addParticipation(p);
    }

    public List<Participation> getParticipations() { return participations; }

    private List<Institute> institutes = new ArrayList<>();

    public void attachToInstitute(Institute institute) {
        institutes.add(institute);
        institute.addEmployee(this);
    }
}
