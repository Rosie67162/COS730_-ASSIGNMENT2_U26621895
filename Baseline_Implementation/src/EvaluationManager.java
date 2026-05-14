import java.util.List;
import java.util.Scanner;

public class EvaluationManager {

    private Database database;
    private NotificationService notificationService;

    public EvaluationManager(Database database,
                             NotificationService notificationService) {

        this.database = database;
        this.notificationService = notificationService;
    }

    // startEvaluation()
    public String startEvaluation(List<Reviewer> reviewers) {

        int total = 0;

        // loop [each reviewer]
        for (Reviewer reviewer : reviewers) {

            int score = reviewer.submitScore();

            // saveScore(score)
            database.saveScore(score);

            total += score;
        }

        // calculateAverage()
        double average = calculateAverage(total, reviewers.size());

        // checkConsensus()
        boolean consensus = checkConsensus();

        // applyRules()
        return applyRules(average, consensus);
    }

    // calculateAverage()
    public double calculateAverage(int total, int count) {

        double average = (double) total / count;

        System.out.println("Average Score: " + average);

        return average;
    }

    // checkConsensus()
    public boolean checkConsensus() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Do reviewers consent? (yes/no): ");
        String response = scanner.nextLine();

        while (!response.equalsIgnoreCase("yes")
                && !response.equalsIgnoreCase("no")) {

            System.out.print("Invalid input. Enter yes or no: ");
            response = scanner.nextLine();
        }

        return response.equalsIgnoreCase("yes");
    }

    // applyRules()
    public String applyRules(double average, boolean consensus) {

        // High average + yes consent
        if (average >= 75 && consensus) {

            return notificationService.notifyAcceptance();
        }

        // Low average regardless of consent
        else if (average < 50) {

            return notificationService.notifyRejection();
        }

        // High average + no consent
        else if (average >= 75 && !consensus) {

            return notificationService.notifyRevision();
        }

        // Medium average + yes consent
        else if (average >= 50 && average < 75 && consensus) {

            return notificationService.notifyRevision();
        }

        // Medium average + no consent
        else {

            return notificationService.notifyRejection();
        }
    }
}