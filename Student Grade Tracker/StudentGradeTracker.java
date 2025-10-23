import java.util.*;

class Student {
    private String name;
    private ArrayList<Integer> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public double calculateAverage() {
        if (grades.isEmpty()) return 0;
        int total = 0;
        for (int g : grades) {
            total += g;
        }
        return (double) total / grades.size();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Integer> getGrades() {
        return grades;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("📘 Welcome to Student Grade Tracker!");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Enter student details
        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            Student s = new Student(name);

            System.out.print("Enter number of subjects for " + name + ": ");
            int subjects = sc.nextInt();

            for (int j = 0; j < subjects; j++) {
                System.out.print("Enter marks in subject " + (j + 1) + ": ");
                int marks = sc.nextInt();
                s.addGrade(marks);
            }
            sc.nextLine(); // consume newline
            students.add(s);
        }

        // Display results
        System.out.println("\n📊 --- Student Report ---");
        for (Student s : students) {
            System.out.println("\nName: " + s.getName());
            System.out.println("Grades: " + s.getGrades());
            System.out.printf("Average: %.2f\n", s.calculateAverage());
            if (s.calculateAverage() >= 90)
                System.out.println("Grade: A (Excellent!)");
            else if (s.calculateAverage() >= 75)
                System.out.println("Grade: B (Good Work!)");
            else if (s.calculateAverage() >= 50)
                System.out.println("Grade: C (Needs Improvement)");
            else
                System.out.println("Grade: F (Fail)");
        }

        System.out.println("\n✅ Program completed successfully!");
        sc.close();
    }
}