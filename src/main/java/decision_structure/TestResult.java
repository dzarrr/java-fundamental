package decision_structure;

import java.util.Scanner;

public class TestResult {
    public static void main(String[] args) {
        System.out.println("Please enter your test score: ");
        Scanner scanner = new Scanner(System.in);
        double testScore = scanner.nextDouble();
        scanner.close();

        char grade;

        if (testScore < 60 ) {
            grade = 'F';
        } else if (testScore < 70) {
            grade = 'D';
        } else if (testScore < 80) {
            grade = 'C';
        } else if (testScore < 90) {
            grade = 'B';
        } else {
            grade = 'A';
        }

        System.out.println("Your grade: " + grade);
    }
}
