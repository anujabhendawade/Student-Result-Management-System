
import java.util.Scanner;

public class StudentResultApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Create arrays
        int[] rollNumbers = new int[50];
        String[] studentNames = new String[50];
        int[] marks = new int[50];

        int studentCount = 0;

        // Step 2: Display menu repeatedly
        while (true) {

            System.out.println("\n===== STUDENT RESULT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Display Result Summary");
            System.out.println("5. Display Passed Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                // CASE 1: ADD STUDENT
                case 1:

                    if (studentCount == 50) {

                        System.out.println("Student limit reached!");
                        break;
                    }

                    System.out.print("Enter Roll Number: ");
                    int roll = Integer.parseInt(sc.nextLine());

                    boolean duplicate = false;

                    for (int i = 0; i < studentCount; i++) {

                        if (rollNumbers[i] == roll) {

                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {

                        System.out.println("Roll number already exists!");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    int studentMarks;

                    do {

                        System.out.print("Enter Marks (0-100): ");

                        studentMarks = Integer.parseInt(sc.nextLine());

                        if (studentMarks < 0 || studentMarks > 100) {

                            System.out.println("Invalid marks! Try again.");
                        }

                    } while (studentMarks < 0 || studentMarks > 100);

                    rollNumbers[studentCount] = roll;
                    studentNames[studentCount] = name;
                    marks[studentCount] = studentMarks;

                    studentCount++;

                    System.out.println("Student added successfully!");

                    break;


                // CASE 2: VIEW ALL STUDENTS
                case 2:

                    if (studentCount == 0) {

                        System.out.println("No students available!");
                        break;
                    }

                    for (int i = 0; i < studentCount; i++) {

                        System.out.println("\nRoll No: " + rollNumbers[i]);

                        System.out.println("Name: " + studentNames[i]);

                        System.out.println("Marks: " + marks[i]);
                    }

                    break;


                // CASE 3: SEARCH STUDENT
                case 3:

                    System.out.print("Enter Roll Number: ");

                    int searchRoll = Integer.parseInt(sc.nextLine());

                    boolean found = false;

                    for (int i = 0; i < studentCount; i++) {

                        if (rollNumbers[i] == searchRoll) {

                            System.out.println("Student Found!");

                            System.out.println("Name: " + studentNames[i]);

                            System.out.println("Marks: " + marks[i]);

                            found = true;

                            break;
                        }
                    }

                    if (!found) {

                        System.out.println("Student not found!");
                    }

                    break;


                // CASE 4: RESULT SUMMARY
                case 4:

                    if (studentCount == 0) {

                        System.out.println("No student records available!");
                        break;
                    }

                    int totalMarks = 0;

                    for (int i = 0; i < studentCount; i++) {

                        totalMarks += marks[i];
                    }

                    double average = (double) totalMarks / studentCount;

                    System.out.println("Total Students: " + studentCount);

                    System.out.println("Total Marks: " + totalMarks);

                    System.out.println("Average Marks: " + average);

                    break;


                // CASE 5: PASSED STUDENTS
                case 5:

                    boolean passFound = false;

                    for (int i = 0; i < studentCount; i++) {

                        if (marks[i] < 40) {

                            continue;
                        }

                        System.out.println("Name: " + studentNames[i]);

                        System.out.println("Marks: " + marks[i]);

                        passFound = true;
                    }

                    if (!passFound) {

                        System.out.println("No passed students found!");
                    }

                    break;


                // CASE 6: EXIT
                case 6:

                    System.out.println("Thank you!");

                    sc.close();

                    return;


                default:

                    System.out.println("Invalid choice!");

            }
        }
    }
}

