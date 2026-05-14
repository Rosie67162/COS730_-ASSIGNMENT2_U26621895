import java.util.Scanner;

public class UI {

    // UI only captures input
    public Submission captureSubmission(
            Scanner scanner) {

        System.out.print("Enter Submission Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Submission Content: ");
        String content = scanner.nextLine();

        return new Submission(title, content);
    }
}