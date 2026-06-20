import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display Summary");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    // Add Student
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();
                    sc.nextLine();

                    students.add(new Student(name, grade));
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    // View Students
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\nStudent List:");
                        for (int i = 0; i < students.size(); i++) {
                            Student s = students.get(i);
                            System.out.println((i + 1) + ". " +
                                    s.name + " - " + s.grade);
                        }
                    }
                    break;

                case 3:
                    // Update Student
                    if (students.isEmpty()) {
                        System.out.println("No students to update.");
                    } else {
                        System.out.print("Enter student number to update: ");
                        int index = sc.nextInt();
                        sc.nextLine();

                        if (index >= 1 && index <= students.size()) {
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();

                            System.out.print("Enter new grade: ");
                            double newGrade = sc.nextDouble();
                            sc.nextLine();

                            students.get(index - 1).name = newName;
                            students.get(index - 1).grade = newGrade;

                            System.out.println("Student updated successfully.");
                        } else {
                            System.out.println("Invalid student number.");
                        }
                    }
                    break;

                case 4:
                    // Delete Student
                    if (students.isEmpty()) {
                        System.out.println("No students to delete.");
                    } else {
                        System.out.print("Enter student number to delete: ");
                        int index = sc.nextInt();
                        sc.nextLine();

                        if (index >= 1 && index <= students.size()) {
                            students.remove(index - 1);
                            System.out.println("Student deleted successfully.");
                        } else {
                            System.out.println("Invalid student number.");
                        }
                    }
                    break;

                case 5:
                    // Display Summary
                    if (students.isEmpty()) {
                        System.out.println("No student data available.");
                    } else {
                        double total = 0;
                        double highest = students.get(0).grade;
                        double lowest = students.get(0).grade;

                        for (Student s : students) {
                            total += s.grade;

                            if (s.grade > highest)
                                highest = s.grade;

                            if (s.grade < lowest)
                                lowest = s.grade;
                        }

                        double average = total / students.size();

                        System.out.println("\n===== SUMMARY =====");
                        System.out.println("Total Students : " + students.size());
                        System.out.println("Average Score  : " + average);
                        System.out.println("Highest Score  : " + highest);
                        System.out.println("Lowest Score   : " + lowest);
                    }
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}