import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Database {

    private List<Submission> submissions = new ArrayList<>();
    private List<Integer> scores = new ArrayList<>();

    // saveSubmission(data)
    public void saveSubmission(Submission submission) {

        submissions.add(submission);

        System.out.println("Submission saved to database.");
    }

    // confirmation
    public void confirmation() {

        System.out.println("Database confirmation received.");
    }

    // fetchReviewers()
    public List<Reviewer> fetchReviewers() {

        Scanner scanner = new Scanner(System.in);

        List<Reviewer> reviewers = new ArrayList<>();

        System.out.print("Enter number of reviewers: ");
        int numberOfReviewers = scanner.nextInt();

        scanner.nextLine();

        for (int i = 0; i < numberOfReviewers; i++) {

            System.out.println("\nReviewer " + (i + 1));

            System.out.print("Enter reviewer name: ");
            String name = scanner.nextLine();

            System.out.print("Does reviewer have conflict? (yes/no): ");
            String conflict = scanner.nextLine();

            while (!conflict.equalsIgnoreCase("yes")
                    && !conflict.equalsIgnoreCase("no")) {

                System.out.print("Invalid input. Enter yes or no: ");
                conflict = scanner.nextLine();
            }

            System.out.print("Enter workload (high/low): ");
            String workload = scanner.nextLine();

            while (!workload.equalsIgnoreCase("high")
                    && !workload.equalsIgnoreCase("low")) {

                System.out.print("Invalid input. Enter high or low: ");
                workload = scanner.nextLine();
            }

            reviewers.add(
                    new Reviewer(name, conflict, workload)
            );
        }

        return reviewers;
    }

    // saveScore(score)
    public void saveScore(int score) {

        scores.add(score);

        System.out.println("Score saved: " + score);
    }
}