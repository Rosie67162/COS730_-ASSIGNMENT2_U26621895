import java.util.ArrayList;
import java.util.List;

public class SubmissionController {

    private Validator validator;
    private Database database;
    private ReviewerManager reviewerManager;
    private EvaluationManager evaluationManager;

    public SubmissionController(Validator validator,
                                Database database,
                                ReviewerManager reviewerManager,
                                EvaluationManager evaluationManager) {

        this.validator = validator;
        this.database = database;
        this.reviewerManager = reviewerManager;
        this.evaluationManager = evaluationManager;
    }

    // submit(data)
    public void submit(Researcher researcher, Submission submission) {

        // validateFormat(data)
        boolean valid = validator.validateFormat(submission);

        // alt [invalid]
        if (!valid) {

            System.out.println("Error: Invalid submission.");

            return;
        }

        // saveSubmission(data)
        database.saveSubmission(submission);

        // confirmation
        database.confirmation();

        // getAvailableReviewers()
        List<Reviewer> reviewers =
                reviewerManager.getAvailableReviewers();

        List<Reviewer> assignedReviewers = new ArrayList<>();

        // loop [assign reviewers]
        for (Reviewer reviewer : reviewers) {

            System.out.println("Assigning reviewer: "
                    + reviewer.getName());

            assignedReviewers.add(reviewer);
        }
        // startEvaluation()
        String result =
                evaluationManager.startEvaluation(assignedReviewers);

        // sendNotification()
        researcher.receiveNotification(result);
    }
}
