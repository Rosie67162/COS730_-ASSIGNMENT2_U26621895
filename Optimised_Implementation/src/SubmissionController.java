import java.util.List;
import java.util.Scanner;

public class SubmissionController {

    private Validator validator;
    private ReviewerManager reviewerManager;
    private EvaluationManager evaluationManager;
    private NotificationService notificationService;

    public SubmissionController(
            Validator validator,
            ReviewerManager reviewerManager,
            EvaluationManager evaluationManager,
            NotificationService notificationService) {

        this.validator = validator;
        this.reviewerManager = reviewerManager;
        this.evaluationManager = evaluationManager;
        this.notificationService = notificationService;
    }

    // submitResearch(data)
    public void submitResearch(
            Researcher researcher,
            Submission submission,
            Scanner scanner) {

        // Validation phase
        boolean valid =
                validator.validateSubmission(
                        submission
                );

        if (!valid) {

            System.out.println(
                    "Invalid submission."
            );

            return;
        }

        System.out.println(
                "\nSubmission validated."
        );

        // Reviewer assignment phase
        List<Reviewer> assignedReviewers =
                reviewerManager.assignReviewers(
                        submission,
                        scanner
                );

        // Evaluation phase
        String decision =
                evaluationManager.evaluateSubmission(
                        submission,
                        assignedReviewers,
                        scanner
                );

        // Notification phase
        notificationService.sendResult(
                researcher,
                decision
        );
    }
}