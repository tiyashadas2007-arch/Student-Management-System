
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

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
            System.out.println("4. Delete Student");
	    System.out.println("5. Update Student");
            System.out.println("6. Exit");           
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
               case 4 -> deleteStudent();
               case 5 -> updateStudent();
               case 6 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid choice!");
            }

       } while (choice != 6);

        sc.close();
    }

    static void addStudent() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        students.add(
            new Student(id, name, course, marks)
        );

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.getId() == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean removed = students.removeIf(
            s -> s.getId() == id
        );

        if (removed) {
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }
    
static void updateStudent() {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    for (Student s : students) {

        if (s.getId() == id) {

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                return;
            }

            s.setDetails(name, course, marks);

            System.out.println("Student updated successfully!");
            return;
        }
    }

    System.out.println("Student not found!");
}

}

