package part1_ifelse;

import java.util.Scanner;

/**
 * Part 1. If/else and Switch Syntax
 * Demonstrates: if/else, switch, relational and logical operators,
 * String.equals(), conditions with user input, and nested if/else.
 */
public class Part1IfElse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ============================================================
        // Part 1.1 — if/else and switch
        // ============================================================
        System.out.println("=== Part 1.1 — if/else and switch ===");

        int score = 85;
        System.out.println("Score = " + score);

        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        // switch with int
        int dayNum = 3;
        String dayName;
        switch (dayNum) {
            case 1:  dayName = "Monday";    break;
            case 2:  dayName = "Tuesday";   break;
            case 3:  dayName = "Wednesday"; break;
            case 4:  dayName = "Thursday";  break;
            case 5:  dayName = "Friday";    break;
            default: dayName = "Weekend";
        }
        System.out.println("Day " + dayNum + " = " + dayName);

        // switch with String
        String season = "Winter";
        switch (season) {
            case "Spring": System.out.println("Flowers bloom!"); break;
            case "Summer": System.out.println("Beach time!");    break;
            case "Autumn": System.out.println("Leaves fall!");   break;
            case "Winter": System.out.println("Snow falls!");    break;
            default:       System.out.println("Unknown season.");
        }

        // ============================================================
        // Part 1.2 — Relational Operators inside if
        // ============================================================
        System.out.println("\n=== Part 1.2 — Relational Operators ===");

        int a = 10, b = 20;
        System.out.println("a = " + a + ", b = " + b);

        if (a == b)  System.out.println("a == b => equal");
        else         System.out.println("a == b => false (" + a + " is not " + b + ")");
        if (a != b)  System.out.println("a != b => true: values differ");
        if (a  < b)  System.out.println("a <  b => true");
        if (a  > b)  System.out.println("a >  b => true");
        else         System.out.println("a >  b => false");
        if (a <= b)  System.out.println("a <= b => true");
        if (b >= a)  System.out.println("b >= a => true");

        // ============================================================
        // Part 1.3 — String.equals() inside if
        // ============================================================
        System.out.println("\n=== Part 1.3 — String.equals() ===");

        String lang1 = "Java";
        String lang2 = "Python";
        String lang3 = "java";    // lowercase — case-sensitive test

        if (lang1.equals("Java")) {
            System.out.println("lang1.equals(\"Java\") => true");
        }
        if (!lang1.equals(lang2)) {
            System.out.println(lang1 + " != " + lang2 + " — different languages");
        }
        if (!lang1.equals(lang3)) {
            System.out.println("\"Java\" != \"java\" — because equals() is case-sensitive");
        }
        if (lang1.equalsIgnoreCase(lang3)) {
            System.out.println("equalsIgnoreCase: \"Java\" == \"java\" => true");
        }

        // ============================================================
        // Part 1.4 — Logical Operators: &&, ||, !
        // ============================================================
        System.out.println("\n=== Part 1.4 — Logical Operators ===");

        int userAge   = 20;
        boolean hasTicket = true;
        boolean isVIP     = false;
        boolean isBanned  = false;

        // && (AND)
        if (userAge >= 18 && hasTicket) {
            System.out.println("&& : age OK AND has ticket => entry allowed");
        }
        // || (OR)
        if (isVIP || userAge < 25) {
            System.out.println("|| : isVIP OR age < 25 => discount applied");
        }
        // ! (NOT)
        if (!isBanned) {
            System.out.println("!  : NOT isBanned => user can proceed");
        }
        // Combined
        if (userAge >= 18 && !isBanned && (hasTicket || isVIP)) {
            System.out.println("Combined: all checks pass => access granted");
        }

        // ============================================================
        // Part 1.5 — Conditions with User Input
        // ============================================================
        System.out.println("\n=== Part 1.5 — Conditions with User Input ===");

        System.out.print("Enter a whole number: ");
        int num = Integer.parseInt(sc.nextLine().trim());

        if (num > 0)      System.out.println(num + " is positive.");
        else if (num < 0) System.out.println(num + " is negative.");
        else              System.out.println("You entered zero.");

        if (num % 2 == 0) System.out.println(num + " is even.");
        else              System.out.println(num + " is odd.");

        System.out.print("Enter a greeting (hello / bye / other): ");
        String word = sc.nextLine().trim();

        switch (word.toLowerCase()) {
            case "hello": System.out.println("Hi there!"); break;
            case "bye":   System.out.println("Goodbye!");  break;
            default:      System.out.println("You said: " + word);
        }

        // ============================================================
        // Part 1.6 — Nested if/else
        // ============================================================
        System.out.println("\n=== Part 1.6 — Nested if/else ===");

        System.out.print("Enter your exam score (0-100): ");
        int exam = Integer.parseInt(sc.nextLine().trim());

        // Outer: did the student pass?
        if (exam >= 60) {
            // Inner nested — passing range
            if (exam >= 90) {
                System.out.println("Excellent! (A) — distinction achieved.");
            } else if (exam >= 80) {
                System.out.println("Good job!  (B) — solid performance.");
            } else if (exam >= 70) {
                System.out.println("Passed     (C) — room to improve.");
            } else {
                System.out.println("Barely passed (D) — keep working.");
            }
        } else {
            // Inner nested — failing range
            if (exam >= 40) {
                System.out.println("Failed, but close — retake recommended.");
            } else if (exam >= 20) {
                System.out.println("Significant improvement needed.");
            } else {
                System.out.println("Did not attempt properly. Please study!!");
            }
        }

        sc.close();
    }
}