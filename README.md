# college-student-portal
A Java full-stack student management web application.

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    String department;
    double mark;

    Student(int rollNo, String name,
            String department, double mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.mark = mark;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Mark: " + mark);
        System.out.println("-------------------");
    }
}

public class StudentManagement {

    static ArrayList<Student> students =
            new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    static void addStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (findStudent(roll) != null) {
            System.out.println("Roll number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Mark: ");
        double mark = sc.nextDouble();

        students.add(new Student(roll, name, dept, mark));

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static Student findStudent(int roll) {

        for (Student s : students) {
            if (s.rollNo == roll) {
                return s;
            }
        }

        return null;
    }

    static void searchStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Student s = findStudent(roll);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    static void updateStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = findStudent(roll);

        if (s != null) {

            System.out.print("Enter New Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter New Department: ");
            s.department = sc.nextLine();

            System.out.print("Enter New Mark: ");
            s.mark = sc.nextDouble();

            System.out.println("Updated successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }

    static void deleteStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Student s = findStudent(roll);

        if (s != null) {
            students.remove(s);
            System.out.println("Deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}
