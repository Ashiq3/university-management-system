package university;

import java.util.Scanner;

/**
 * A teacher who is both a {@link Person} and an {@link Employee}.
 */
public class Teacher implements Person, Employee {

    private final Scanner scanner;

    public Teacher(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void method1() {
        System.out.println("<>Include..<>");
        System.out.print("Enter Teacher Name : ");
        String name = scanner.next();
        System.out.print("Contact No : ");
        int contact = scanner.nextInt();
        System.out.print("Email : ");
        String email = scanner.next();
        System.out.println("<>Result show..<>");
        System.out.println("Teacher's Name : " + name);
        System.out.println("Contact Number : " + contact);
        System.out.println("Email : " + email);
    }

    @Override
    public void method2() {
        System.out.println("<>Include....<>");
        System.out.print("Enter ID No : ");
        int id = scanner.nextInt();
        System.out.print("Enter Salary $: ");
        int salary = scanner.nextInt();
        System.out.println("<>Result show...<.>");
        System.out.println("ID No : " + id);
        System.out.println("Salary $: " + salary);
        System.out.println("Position : " + positionFor(salary));
    }

    private String positionFor(int salary) {
        if (salary <= 18000) {
            return "Instructor";
        } else if (salary <= 35000) {
            return "Lecturer";
        } else if (salary <= 45000) {
            return "Assistant Professor";
        } else if (salary <= 55000) {
            return "Co-ordinator";
        } else if (salary <= 60000) {
            return "Department Head";
        } else {
            return "Registor";
        }
    }
}