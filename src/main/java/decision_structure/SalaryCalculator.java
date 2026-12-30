package decision_structure;

import java.util.Scanner;

public class SalaryCalculator {
    public static void main(String[] args) {
        double salary = 1000;
        int quota = 10;


        System.out.println("How many sales did the employee get this week?");
        Scanner scanner = new Scanner(System.in);
        int sales = scanner.nextInt();

        if (sales >= quota) {
            System.out.println("Congrats! You've met your quota");
        } else {
            int salesShort = quota - sales;
            System.out.println("You did not met your quota");
            System.out.println("You were " + (salesShort) + " sales short");
        }

        System.out.println("Salary: " + salary);

        scanner.close();
    }
}
