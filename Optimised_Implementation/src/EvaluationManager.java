import java.util.List;
import java.util.Scanner;

public class EvaluationManager {

    // Centralised decision logic
    public String evaluateSubmission(
            Submission submission,
            List<Reviewer> reviewers,
            Scanner scanner) {

        int total = 0;

        System.out.println(
                "\nCollecting reviewer scores..."
        );

        for (Reviewer reviewer : reviewers) {

            int score =
                    reviewer.submitScore(scanner);

            System.out.println(
                    reviewer.getName()
                            + " submitted score: "
                            + score
            );

            total += score;
        }

        double average =
                (double) total / reviewers.size();

        System.out.println(
                "\nAverage Score: "
                        + average
        );

        // Consensus input
        scanner.nextLine();

        System.out.print(
                "Do reviewers consent? (yes/no): "
        );

        String consensus =
                scanner.nextLine();

        boolean consent =
                consensus.equalsIgnoreCase("yes");

        // Decision logic centralised here
        // ACCEPT
        if (average >= 75 && consent) {

            return "Your submission has been ACCEPTED.";
        }
        // REJECT
        else if (average < 50) {

            return "Your submission has been REJECTED.";
        }
        // REVISION
        else if (average >= 75 && !consent) {

            return "Your submission requires REVISION.";
        }
        // REVISION
        else if (average >= 50
                && average < 75
                && consent) {

            return "Your submission requires REVISION.";
        }

        // REJECT
        else {

            return "Your submission has been REJECTED.";
        }
    }
}