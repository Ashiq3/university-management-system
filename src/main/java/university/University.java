package university;

import java.util.Scanner;

/**
 * Entry point of the University Management System. Runs the student,
 * teacher and staff workflows from the console.
 */
public class University {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        runStudents(scanner);
        runTeachers(scanner);
        runStaff(scanner);

        scanner.close();
    }

    private static void runStudents(Scanner scanner) {
        System.out.println("<>University Management System<>");
        System.out.print("Enter number of students : ");
        int n = scanner.nextInt();
        scanner.nextLine();

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("--- Student " + (i + 1) + " ---");
            students[i] = new Student(scanner, "Student" + (i + 1), 0, 0.0, 0, 0, 0);
            students[i].input();
            students[i].show();
            students[i].setgrade();
            students[i].graderesult();
            students[i].updateFeesTotal();
        }
    }

    private static void runTeachers(Scanner scanner) {
        System.out.println("<>Teacher Section<>");
        Teacher teacher = new Teacher(scanner);
        teacher.method1();
        teacher.method2();

        System.out.print("Enter N number of teachers : ");
        int count = scanner.nextInt();
        int[] ids = new int[count];

        int sir = 0;
        int madam = 0;
        for (int i = 0; i < count; i++) {
            ids[i] = scanner.nextInt();
            if (ids[i] % 2 == 0) {
                sir++;
            } else {
                madam++;
            }
        }

        System.out.println("Total Teacher's  : " + count);
        System.out.println("Total Sir : " + sir);
        System.out.println("Total Madam : " + madam);
    }

    private static void runStaff(Scanner scanner) {
        System.out.println("<>Staff Section<>");
        Staff staff = new Staff(scanner);
        staff.input();
        staff.display();
        staff.salaryshow();
        staff.agelimitation();
        staff.updatemoney();
    }
}