package nathangpa;

import java.util.Scanner;

public class NathanGPA {

    public static double calGPA(double[] grades) {
        double[] credit = {3, 3, 3, 2, 3, 3, 3, 3, 2};
        double totalGradePoints = 0;
        double totalCredits = 0;

        for (int i = 0; i < credit.length; i++) {
            totalGradePoints += grades[i] * credit[i];
            totalCredits += credit[i];
        }

        return totalGradePoints / totalCredits;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] subject = {"Java", "Python", "Network", "Thai", "DGTA", "Software", "System", "Object", "Web"};
        double[] grade = new double[subject.length];

        System.out.println("Please enter your grade points for each subject (e.g., 4.0, 3.5, 3.0, etc.)");

        for (int i = 0; i < subject.length; i++) {
            System.out.print(subject[i] + ": ");
            grade[i] = scanner.nextDouble();
        }

        double gpa = calGPA(grade);
        System.out.printf("Your GPA is: %.2f\n", gpa);

        scanner.close();
    }
}
