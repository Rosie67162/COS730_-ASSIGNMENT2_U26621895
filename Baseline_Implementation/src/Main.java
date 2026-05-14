import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // User Input
        System.out.print("Enter Researcher Name: ");
        String researcherName = scanner.nextLine();

        System.out.print("Enter Submission Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Submission Content: ");
        String content = scanner.nextLine();

        // Objects
        Researcher researcher =
                new Researcher(researcherName);

        Submission submission =
                new Submission(title, content);

        Validator validator = new Validator();

        Database database = new Database();

        ReviewerManager reviewerManager =
                new ReviewerManager(database);

        NotificationService notificationService =
                new NotificationService();

        EvaluationManager evaluationManager =
                new EvaluationManager(
                        database,
                        notificationService
                );

        SubmissionController controller =
                new SubmissionController(
                        validator,
                        database,
                        reviewerManager,
                        evaluationManager
                );

        UI ui = new UI(controller);

        // submitResearchOutput(data)
        ui.submitResearchOutput(researcher, submission);
    }
}