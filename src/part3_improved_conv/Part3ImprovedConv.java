package part3_improved_conv;

import java.util.Scanner;

/**
 * Part 3. Improved Conversation — YouTube Channel Recommender
 * Asks for name, age, and favourite subject, then recommends
 * an educational YouTube channel using multiple combined conditions.
 *
 * Subjects: Math, Physics, Science, Programming, History, Biology
 */
public class Part3ImprovedConv {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("    YouTube Channel Recommender          ");
        System.out.println("=========================================");
        System.out.println("Answer 3 quick questions and I'll find");
        System.out.println("your perfect educational channel!\n");

        // Input 1: Name
        System.out.print("What's your name? > ");
        String name = sc.nextLine().trim();
        System.out.println("Nice to meet you, " + name + "!\n");

        // Input 2: Age
        System.out.print("How old are you? > ");
        int age = Integer.parseInt(sc.nextLine().trim());

        // Input 3: Favourite subject
        System.out.println("\nWhat's your favourite subject?");
        System.out.println("  1 — Math");
        System.out.println("  2 — Physics");
        System.out.println("  3 — Science (general)");
        System.out.println("  4 — Programming");
        System.out.println("  5 — History");
        System.out.println("  6 — Biology");
        System.out.print("\nType the number or name > ");
        String raw = sc.nextLine().trim().toLowerCase();

        // Normalize input — accept number or keyword
        String subject;
        if      (raw.equals("1") || raw.contains("math"))                        subject = "math";
        else if (raw.equals("2") || raw.contains("phys"))                        subject = "physics";
        else if (raw.equals("3") || raw.contains("sci"))                         subject = "science";
        else if (raw.equals("4") || raw.contains("prog") || raw.contains("cod")) subject = "programming";
        else if (raw.equals("5") || raw.contains("hist"))                        subject = "history";
        else if (raw.equals("6") || raw.contains("bio"))                         subject = "biology";
        else                                                                      subject = "science"; // default

        // ============================================================
        // Recommendation — conditions based on BOTH age AND subject
        // ============================================================
        String channel, reason, link;

        if (subject.equals("math")) {
            if (age <= 14) {
                channel = "Eddie Woo";
                reason  = "Friendly, visual style — perfect for building intuition early.";
                link    = "https://www.youtube.com/@misterwootube";
            } else if (age <= 20) {
                channel = "3Blue1Brown";
                reason  = "Stunning animations that reveal the logic behind abstract math.";
                link    = "https://www.youtube.com/@3blue1brown";
            } else {
                channel = "3Blue1Brown + Numberphile";
                reason  = "From elegant animation to pure theory — endlessly stimulating.";
                link    = "https://www.youtube.com/@3blue1brown";
            }

        } else if (subject.equals("physics")) {
            if (age < 16) {
                channel = "Kurzgesagt";
                reason  = "Physics and space with stunning visuals — great starting point.";
                link    = "https://www.youtube.com/@kurzgesagt";
            } else if (age < 22) {
                channel = "PBS Space Time";
                reason  = "Builds solid intuition from classical mechanics to quantum physics.";
                link    = "https://www.youtube.com/@pbsspacetime";
            } else {
                channel = "Sabine Hossenfelder";
                reason  = "A real physicist explaining cutting-edge research with radical honesty.";
                link    = "https://www.youtube.com/@SabineHossenfelder";
            }

        } else if (subject.equals("science")) {
            if (age <= 15) {
                channel = "Kurzgesagt – In a Nutshell";
                reason  = "Big science ideas with incredible animation — highly engaging.";
                link    = "https://www.youtube.com/@kurzgesagt";
            } else if (age <= 25) {
                channel = "Veritasium";
                reason  = "Derek dives deep into counterintuitive science — every video is a gem.";
                link    = "https://www.youtube.com/@veritasium";
            } else {
                channel = "Lex Fridman Podcast";
                reason  = "Long-form conversations with top scientists and engineers.";
                link    = "https://www.youtube.com/@lexfridman";
            }

        } else if (subject.equals("programming")) {
            if (age < 16) {
                channel = "The Coding Train";
                reason  = "Creative, fun, beginner-friendly coding projects with Shiffman.";
                link    = "https://www.youtube.com/@TheCodingTrain";
            } else if (age < 22) {
                channel = "CS Dojo";
                reason  = "Clean tutorials — from Python basics to algorithms and interviews.";
                link    = "https://www.youtube.com/@CSDojo";
            } else {
                channel = "Fireship";
                reason  = "100-second tech explainers — fast, dense, and always up to date.";
                link    = "https://www.youtube.com/@Fireship";
            }

        } else if (subject.equals("history")) {
            if (age <= 16) {
                channel = "OverSimplified";
                reason  = "Hilarious and surprisingly accurate history breakdowns.";
                link    = "https://www.youtube.com/@OverSimplified";
            } else if (age <= 25) {
                channel = "Crash Course History";
                reason  = "Thorough, well-researched series covering all of world history.";
                link    = "https://www.youtube.com/@crashcourse";
            } else {
                channel = "Toldinstone (Prof. Watts)";
                reason  = "University-level ancient and medieval history with real depth.";
                link    = "https://www.youtube.com/@toldinstone";
            }

        } else {
            // biology
            if (age <= 15) {
                channel = "Kurzgesagt";
                reason  = "Human body and biology made visually stunning and clear.";
                link    = "https://www.youtube.com/@kurzgesagt";
            } else if (age <= 22) {
                channel = "Crash Course Biology";
                reason  = "Comprehensive biology series — ideal for school and university.";
                link    = "https://www.youtube.com/@crashcourse";
            } else {
                channel = "HHMI BioInteractive";
                reason  = "Research-grade animations of molecular and cellular processes.";
                link    = "https://www.youtube.com/@HHMIBioInteractive";
            }
        }

        // ============================================================
        // Output
        // ============================================================
        System.out.println("\n=========================================");
        System.out.println("  RECOMMENDATION FOR " + name.toUpperCase());
        System.out.println("=========================================");
        System.out.println("  Subject : " + subject.substring(0, 1).toUpperCase() + subject.substring(1));
        System.out.println("  Age     : " + age);
        System.out.println();
        System.out.println("  Channel : " + channel);
        System.out.println("  Why     : " + reason);
        System.out.println("  Link    : " + link);
        System.out.println("\nHappy learning, " + name + "! Subscribe and dive in.");
        sc.close();
    }
}