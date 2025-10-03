import java.util.ArrayList;
import java.util.List;

public class Main {
    public static Course course;
    public static Input input = new Input();
    public static void main(String[] args) {
        System.out.print("Enter teacher name: ");
        Teacher teacher = new Teacher(input.nextLine());
        System.out.print("Enter course name: ");
        course = new Course(input.next(), teacher);
        do {
            System.out.println("Actions for " + course.getName());
            System.out.println("1) Add Student");
            System.out.println("2) Remove Student");
            System.out.println("3) Print Rosters");
            System.out.println("4) Get GPA");
            System.out.print("Choice: ");
            process(input.nextInt(1, 4));
        } while (input.askContinue());
        input.close();
    }

    public static void process(int c) {
        input.nextLine();
        Student student;
        switch (c) {
            case 1:
                System.out.print("Student Name: ");
                String studentName = input.nextLine();
                List<Double> grades = new ArrayList<>();
                do {
                    System.out.print("Grade /100: ");
                    grades.add(input.nextDouble(0, 100));
                } while (input.askContinue());
                student = new Student(studentName);
                student.addGrades(grades);
                course.addStudent(student);
                break;
            case 2:
                System.out.print("Student Name: ");
                student = course.getStudent(input.nextLine());
                if(student == null)
                    System.out.println("Student not found!");
                else
                    course.removeStudent(student);
                break;
            case 3:
                course.printCourseRosters();
                break;
            case 4:
                System.out.print("Student Name: ");
                student = course.getStudent(input.nextLine());
                if(student == null)
                    System.out.println("Student not found!");
                else
                    System.out.println("GPA: " + course.getGPA(student));
                break;
        }
        System.out.println("Your action has been processed successfully!");
    }
}
