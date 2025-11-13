import java.util.Scanner;

class Person {
    String name;
}

class Student extends Person {
    int rollNo;
    String course;
    double marks;
    char grade;

    public Student() {
        this.rollNo = 0;
        this.name = "";
        this.course = "";
        this.marks = 0.0;
        this.grade = 'F';
    }

    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public void inputDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the student's roll number: ");
        this.rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the student's full name: ");
        this.name = sc.nextLine();
        System.out.print("Enter the course enrolled: ");
        this.course = sc.nextLine();
        System.out.print("Enter marks obtained: ");
        this.marks = sc.nextDouble();
        calculateGrade();
        System.out.println("\nStudent details recorded successfully!\n");
    }

    public void calculateGrade() {
        if (marks >= 85) grade = 'A';
        else if (marks >= 70) grade = 'B';
        else if (marks >= 50) grade = 'C';
        else if (marks >= 35) grade = 'D';
        else grade = 'F';
    }

    public void displayDetails() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        System.out.println("Marks       : " + marks);
        System.out.println("Grade       : " + grade);
        System.out.println("---------------------------\n");
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX_STUDENTS = 100;
        Student[] students = new Student[MAX_STUDENTS];
        int studentCount = 0;

        int choice;
        do {
            System.out.println("****** Welcome to Student Manager ******");
            System.out.println("1. Add a New Student");
            System.out.println("2. Show All Student Records");
            System.out.println("3. Exit Application");
            System.out.print("Select an option (1-3): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (studentCount < MAX_STUDENTS) {
                        students[studentCount] = new Student();
                        students[studentCount].inputDetails();
                        studentCount++;
                    } else {
                        System.out.println("\nSorry, the student list is full!\n");
                    }
                    break;

                case 2:
                    if (studentCount == 0) {
                        System.out.println("\nNo student records available. Please add students first.\n");
                    } else {
                        System.out.println("\n=== Displaying All Student Records ===");
                        for (int i = 0; i < studentCount; i++) {
                            students[i].displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.println("\nThank you for using Student Manager. Goodbye!\n");
                    break;

                default:
                    System.out.println("\nInvalid selection. Please choose between 1 and 3.\n");
            }
        } while (choice != 3);

        sc.close();
    }
}
