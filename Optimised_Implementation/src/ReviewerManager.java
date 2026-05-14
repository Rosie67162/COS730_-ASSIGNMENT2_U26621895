import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReviewerManager {

    // Centralised reviewer assignment
    public List<Reviewer> assignReviewers(
            Submission submission,
            Scanner scanner) {

        List<Reviewer> reviewers =
                new ArrayList<>();

        System.out.print(
                "Enter number of reviewers: "
        );

        int numberOfReviewers =
                scanner.nextInt();

        scanner.nextLine();

        for (int i = 0;
             i < numberOfReviewers;
             i++) {

            System.out.println(
                    "\nReviewer " + (i + 1)
            );

            System.out.print(
                    "Enter reviewer name: "
            );

            String name =
                    scanner.nextLine();

            System.out.print(
                    "Does reviewer have conflict? (yes/no): "
            );

            String conflict =
                    scanner.nextLine();

            System.out.print(
                    "Enter workload (high/low): "
            );

            String workload =
                    scanner.nextLine();

            Reviewer reviewer =
                    new Reviewer(
                            name,
                            conflict,
                            workload
                    );

            // Assignment logic centralised here
            if (conflict.equalsIgnoreCase("no")
                    && workload.equalsIgnoreCase("low")) {

                reviewers.add(reviewer);

                System.out.println(
                        reviewer.getName()
                                + " assigned."
                );
            }
            else {

                System.out.println(
                        reviewer.getName()
                                + " not assigned."
                );
            }
        }

        return reviewers;
    }
}
