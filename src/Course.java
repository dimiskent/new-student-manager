import java.util.ArrayList;
import java.util.List;

public class Course {
    private final String name;
    private final Teacher teacher;
    private final List<Student> students;
    public Course(String name, Teacher teacher) {
        this.teacher = teacher;
        this.name = name;
        this.students = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public void printCourseRosters() {
        System.out.println("Rosters for " + this.name);
        System.out.println("Teacher: " + this.teacher.getName());
        System.out.println("Students: ");
        int i = 0;
        for(Student student : students) {
            System.out.println(++i + ")  " + student.getName());
        }
    }
    public Student getStudent(String name) {
        for(Student student : students) {
            if(name.equalsIgnoreCase(student.getName())) {
                return student;
            }
        }
        return null;
    }
    public double getGPA(Student student) {
        double sum = 0;
        List<Double> grades = student.getGrades();
        for(double grade : grades) {
            sum += grade;
        }
        double average = Math.round(sum / grades.size());
        if(average >= 93) return 4;
        else if(average >= 90) return 3.7;
        else if(average >= 87) return 3.3;
        else if(average >= 83) return 3;
        else if(average >= 80) return 2.7;
        else if(average >= 77) return 2.3;
        else if(average >= 73) return 2;
        else if(average >= 70) return 1.7;
        else if(average >= 67) return 1.3;
        else if(average >= 65) return 1;
        else return 0;
    }
    public void addStudent(Student student) {
        students.add(student);
    }
    public void removeStudent(Student student) {
        int index = students.indexOf(student);
        if(index != -1) {
            students.remove(student);
        }
    }
}
