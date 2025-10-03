import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String name;
    private final List<Double> grades;
    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public List<Double> getGrades() {
        return grades;
    }
    public void addGrades(List<Double> grades) {
        for(double grade : grades) {
            if(grade < 0)
                grades.remove(grade);
        }
        this.grades.addAll(grades);
    }
}
