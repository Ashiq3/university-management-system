package university;

import java.util.Scanner;

/**
 * A student enrolled at the university, including fee and result handling.
 */
public class Student {

    private static final int TOTAL_CREDITS = 157;
    private static final int COMPLETED_CREDITS = 42;
    private static final int TOTAL_COURSE_YEARS = 4;

    private final Scanner scanner;

    private String name;
    private int id;
    private double cgpa;
    private int feesPaid;
    private int initialFeesTotal;
    private int fees;

    public Student(Scanner scanner, String name, int id, double cgpa,
                   int feesPaid, int initialFeesTotal, int fees) {
        this.scanner = scanner;
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
        this.feesPaid = feesPaid;
        this.initialFeesTotal = initialFeesTotal;
        this.fees = fees;
    }

    /** Reads student details from the console. */
    public void input() {
        System.out.println("<>Include.. <>");
        System.out.print("Enter Student Name : ");
        name = scanner.nextLine();
        System.out.print("Enter Student ID : ");
        id = scanner.nextInt();
        System.out.print("Enter Student CGPA : ");
        cgpa = scanner.nextDouble();
        System.out.print("Enter Student InitialFeesPaid $: ");
        feesPaid = scanner.nextInt();
        System.out.print("Enter FeesTotal $: ");
        initialFeesTotal = scanner.nextInt();
        System.out.print("Enter Fees $: ");
        fees = scanner.nextInt();
        scanner.nextLine();
    }

    /** Prints the student's current details. */
    public void show() {
        System.out.println("  <>Result Show..<>  :");
        System.out.println("Name : " + name
                + "\n ID : " + id
                + "\n CGPA : " + cgpa
                + "\n InitialFeesPaid : " + feesPaid
                + "\n FeesTotal $: " + initialFeesTotal);
        System.out.println("Fees $: " + fees);
        System.out.println("Credit Completed : " + COMPLETED_CREDITS);
        System.out.println("Total Credit  : " + TOTAL_CREDITS);
        System.out.println("Total Course Year : " + TOTAL_COURSE_YEARS + " Year");
    }

    /** Determines the tuition waiver (or drop notice) based on the CGPA. */
    public void setgrade() {
        if (cgpa <= 2.22) {
            System.out.println("Student must be Dropped");
        } else if (cgpa <= 3.59) {
            System.out.println("No Waiver");
        } else if (cgpa <= 3.99) {
            System.out.println("40% Waiver");
        } else {
            System.out.println("60% Waiver");
        }
    }

    /** Suggests a mark range for the given CGPA. */
    public void graderesult() {
        if (cgpa <= 1.00) {
            System.out.println("GetMarks : 10-20");
        } else if (cgpa <= 1.50) {
            System.out.println("GetMarks : 21-33");
        } else if (cgpa <= 2.00) {
            System.out.println("GetMarks : 33-40");
        } else if (cgpa <= 2.50) {
            System.out.println("GetMarks : 40-45");
        } else if (cgpa <= 3.00) {
            System.out.println("GetMarks : 46-60");
        } else if (cgpa <= 3.50) {
            System.out.println("GetMarks : 60-69");
        } else if (cgpa < 3.99) {
            System.out.println("GetMarks : 69-85");
        } else {
            System.out.println("GetMarks : 86-93");
        }
    }

    /** Computes the total paid fees and the remaining due amount. */
    public void updateFeesTotal() {
        int paidFees = feesPaid + fees;
        int due = initialFeesTotal - paidFees;
        System.out.println("FeesTotal : " + paidFees);
        System.out.println("University Money Take From the Student : " + paidFees);
        System.out.println("Due Money : " + due);
    }
}