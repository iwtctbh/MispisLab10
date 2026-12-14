import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Университетская информационная система ===\n");

        // Университет и факультет
        University vsu = new University("ВГУ");
        Faculty fkn = new Faculty("ФКН");
        vsu.addFaculty(fkn);

        // Кафедры
        Institute toizi = new Institute("ТОиЗИ", "297");
        Institute is = new Institute("ИС", "387");
        Institute tst = new Institute("ЦТ", "311п");
        Institute itu = new Institute("ИТУ", "312п");
        Institute piit = new Institute("ПиИТ", "380");
        Institute cis = new Institute("ЦИС", "291");

        fkn.addInstitute(toizi);
        fkn.addInstitute(is);
        fkn.addInstitute(tst);
        fkn.addInstitute(itu);
        fkn.addInstitute(piit);
        fkn.addInstitute(cis);

        // Декан
        Dean dean = new Dean(1001, "Крыловецкий А. А.", "akryl@cs.vsu.ru");
        fkn.setDean(dean);

        // Сотрудники кафедры ТОиЗИ
        ResearchAssociate emp1 = new ResearchAssociate(1234, "Сирота Александр Анатольевич",
                "sirota@cs.vsu.ru", "информационная безопасность");
        ResearchAssociate emp2 = new ResearchAssociate(1235, "Гаршина Вероника Викторовна",
                "garshina@cs.vsu.ru", "системы ИИ в информационной безопасности");
        ResearchAssociate emp3 = new ResearchAssociate(1236, "Акимов Алексей Викторович",
                "akimov@cs.vsu.ru", "распознавание образов");

        emp1.attachToInstitute(toizi);
        emp2.attachToInstitute(toizi);
        emp3.attachToInstitute(toizi);

        // Преподаватель и курс
        Lecturer lecturer = new Lecturer(2001, "Малыхин А. Ю.", "malylkin@cs.vsu.ru", "информационные системы и технологии");
        Course course = new Course(101, "Методы и средства проектирования информационных систем и технологий", 2.0f);
        lecturer.teachCourse(course);

        // Проект и участие
        Project project = new Project("Анализ уязвимости программного обеспечения", new Date(), new Date());
        emp1.joinProject(project, 15);

        // Студент
        Student student = new Student("Нагулина А. В.");
        if (course.isAvailable()) {
            course.addStudent(student);
            lecturer.notifyNewStudent(student);
            System.out.println("Студент " + student.getName() + " записан на курс: " + course.getName());
        }

        // Вывод результатов
        System.out.println("\nУниверситет: " + vsu.getName());
        System.out.println("Факультетов: " + vsu.getFaculties().size());

        System.out.println("\nКафедры на факультете " + fkn.getName() + ":\n");
        for (Institute i : fkn.getInstitutes()) {
            System.out.println(i.getName() + " (ауд. " + i.getAddress() + ")");
        }

        System.out.println("\nСотрудники кафедры " + toizi.getName() + ":\n");
        for (ResearchAssociate e : toizi.getEmployees()) {
            System.out.println(e.getName() + " [" + e.getFieldOfStudy() + "]");
        }

        System.out.println("\n--- Дополнительная информация ---");
        System.out.println("Декан факультета: " + fkn.getDean().getName());
        System.out.println("Преподаватель: " + lecturer.getName() + " (" + lecturer.getFieldOfStudy() + ")");
        System.out.println("Курс: " + course.getName() + " (ID=" + course.getId() + ", " + course.getHours() + " ч/нед)");
        System.out.println("Проект: " + project.getName());
        System.out.println("Участие в проекте: " + emp1.getParticipations());
        System.out.println("Студент: " + student.getName());
        System.out.println("Всего сотрудников (counter): " + Employee.getCounter());

        System.out.println("\nProcess finished with exit code 0");
    }
}