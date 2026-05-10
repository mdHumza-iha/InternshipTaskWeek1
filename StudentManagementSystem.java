import java.util.ArrayList;
import java.util.Scanner;

// Student Class
class Student {

    private int enrollID;
    private String name;
    private int age;
    private String course;

    // Constructor
    Student(int enrollID, String name, int age, String course) {
        this.enrollID = enrollID;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getter
    public int getEnrollID() {
        return enrollID;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // Displaying the details of student
    public void showDetails() {
        System.out.println("Enrollment ID : " + enrollID);
        System.out.println("Name          : " + name);
        System.out.println("Age           : " + age);
        System.out.println("Course        : " + course);
        System.out.println("-----------------------------");
    }
}

// Management Class for performing the required operations 
class ManagementStudent {

    private ArrayList<Student> students;
    private Scanner sc;

    // Constructor for private access
    ManagementStudent() {
        students = new ArrayList<>();
        sc = new Scanner(System.in);
    }

    // Creating ---
    public void addStudent() {

        System.out.print("Enter Student ID : ");
        int enrollID = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Course : ");
        String course = sc.nextLine();

        Student s = new Student(enrollID, name, age, course);

        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    // Viewing the details of the student---
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        System.out.println("\n----- Details of the Student-----");

        for (Student s : students) {
            s.showDetails();
        }
    }

    // Updating the details---
    public void updateStudent() {

        System.out.print("Enter Student ID to Update : ");
        int enrollID = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.getEnrollID() == enrollID) {

                System.out.print("Enter New Name : ");
                String name = sc.nextLine();

                System.out.print("Enter New Age : ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Course : ");
                String course = sc.nextLine();

                s.setName(name);
                s.setAge(age);
                s.setCourse(course);

                System.out.println("Student Record is Updated Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student ID is not Found");
        }
    }

    // Deleting the details---
    public void deleteStudent() {

        System.out.print("Enter Student ID to Delete : ");
        int enrollID = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getEnrollID() == enrollID) {

                students.remove(i);

                System.out.println("Student Record is deleted Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student ID is not Found.");
        }
    }
}


public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ManagementStudent ms = new ManagementStudent();

        int choice;

        do {

            System.out.println("\n---- STUDENT MANAGEMENT SYSTEM ----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    ms.addStudent();
                    break;

                case 2:
                    ms.viewStudents();
                    break;

                case 3:
                    ms.updateStudent();
                    break;

                case 4:
                    ms.deleteStudent();
                    break;

                case 5:
                    System.out.println("....Exiting the cases....");
                    break;

                default:
                    System.out.println("Your choice is Invalid, try Again.");
            }

        } while (choice != 5);

        sc.close();
    }
}