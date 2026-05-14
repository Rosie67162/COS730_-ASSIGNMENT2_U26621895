import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Researcher details
        System.out.print("Enter Researcher Name: ");
        String researcherName = scanner.nextLine();
        Researcher researcher =
                new Researcher(researcherName);

        // UI only captures input
        UI ui = new UI();
        Submission submission =
                ui.captureSubmission(scanner);

        // Optimised objects
        Validator validator =
                new Validator();

        ReviewerManager reviewerManager =
                new ReviewerManager();

        NotificationService notificationService =
                new NotificationService();

        EvaluationManager evaluationManager =
                new EvaluationManager();

        SubmissionController controller =
                new SubmissionController(
                        validator,
                        reviewerManager,
                        evaluationManager,
                        notificationService
                );

        // Start submission process
        controller.submitResearch(
                researcher,
                submission,
                scanner
        );
    }
}
