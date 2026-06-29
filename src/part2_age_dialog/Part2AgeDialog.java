package part2_age_dialog;

import java.util.Scanner;

/**
 * Part 2. Plain Conversation + Flowchart
 * Asks for the user's age and predicts their likely daily activity.
 */
public class Part2AgeDialog {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("      Daily Activity Predictor           ");
        System.out.println("=========================================");
        System.out.println("Hi! Tell me your age and I'll guess what");
        System.out.println("a typical day looks like for you.\n");

        System.out.print("How old are you? > ");
        int age = Integer.parseInt(sc.nextLine().trim());

        // if/else chain — directly implements the flowchart
        String activity;

        if (age < 6) {
            // Less than 6 => Home, walk and kindergarten
            activity = "Home, walks in the park, and kindergarten.";
        } else if (age <= 17) {
            // 7 – 17 => School
            activity = "School — classes, homework, and making friends!";
        } else if (age <= 22) {
            // 18 – 22 => University
            activity = "University — lectures, projects, and student life!";
        } else if (age > 130) {
            // More than 130 => a mistake
            activity = "You're a vampire or what?";
        } else if (age > 60) {
            // 60 - 130  => Retired
            activity = "Retired — hobbies, rest, and well-earned freedom!";
        } else {
            // 23 – 60 => Work
            activity = "Work — building a career and making things happen!";
        }

        System.out.println("\nAt age " + age + ", your likely daily activity:");
        System.out.println("  => " + activity);
        System.out.println("\nHave a great day!");
        sc.close();
    }
}