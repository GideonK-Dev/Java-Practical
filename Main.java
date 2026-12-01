import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("STUDENT GRADE CALCULATOR");

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter marks for Mathematics: ");
        double mathematics = input.nextDouble();

        System.out.print("Enter marks for Computer Science: ");
        double computerScience = input.nextDouble();

        System.out.print("Enter marks for English: ");
        double english = input.nextDouble();

        double average = (mathematics + computerScience + english) / 3;

        System.out.println("\n----- STUDENT RESULTS -----");
        System.out.println("Student: " + name);
        System.out.println("Average: " + average);

        if (average >= 70) {
            System.out.println("Grade: A");
        } else if (average >= 60) {
            System.out.println("Grade: B");
        } else if (average >= 50) {
            System.out.println("Grade: C");
        } else if (average >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: E");
        }

        input.close();
    }
}