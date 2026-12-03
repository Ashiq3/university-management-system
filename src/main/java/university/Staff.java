package university;

import java.util.Scanner;

/**
 * A staff member of the university, including salary and experience handling.
 */
public class Staff {

    private final Scanner scanner;

    private String name;
    private int id;
    private int age;
    private int salary;
    private int bonus;

    public Staff(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Reads staff details from the console. */
    public void input() {
        System.out.println("<>Include....<>");
        System.out.print("Enter Staff Name : ");
        name = scanner.next();
        System.out.print("Enter Registration Number : ");
        id = scanner.nextInt();
        System.out.print("Enter Salary $: ");
        salary = scanner.nextInt();
        System.out.print("Enter Age : ");
        age = scanner.nextInt();
        System.out.print("Enter Bonus : ");
        bonus = scanner.nextInt();
    }

    /** Prints the staff member's current details. */
    public void display() {
        System.out.println("<>Result Show<>");
        System.out.println("Name : " + name);
        System.out.println("Registration Number : " + id);
        System.out.println("Salary $: " + salary);
        System.out.println("Working Hour : 7 hours");
    }

    /** Prints the position that matches the staff member's salary. */
    public void salaryshow() {
        System.out.println("Position : " + positionFor(salary));
    }

    /** Prints the experience level that matches the staff member's age. */
    public void agelimitation() {
        if (age <= 28) {
            System.out.println("3 Years Job Experienced");
        } else if (age <= 30) {
            System.out.println("3.5 Years Job Experienced");
        } else if (age <= 32) {
            System.out.println("4 Years Job Experienced");
        }
    }

    /** Computes and prints the total money paid to the staff member. */
    public void updatemoney() {
        int money = salary + bonus;
        System.out.println("Money Given By University $: " + money);
        System.out.println("<>End of University Management System<>");
    }

    private String positionFor(int salary) {
        if (salary <= 6000) {
            return "Cleaner";
        } else if (salary <= 8000) {
            return "Concierge Or Gate Concierge";
        } else if (salary <= 10000) {
            return "Floor Guard";
        } else if (salary < 15000) {
            return "Receptionist";
        } else if (salary <= 16000) {
            return "Night Guard";
        } else {
            return "Cashier";
        }
    }
}