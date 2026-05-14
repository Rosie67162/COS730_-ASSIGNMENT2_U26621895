import java.util.ArrayList;
import java.util.List;

public class ReviewerManager {

    private Database database;

    public ReviewerManager(Database database) {
        this.database = database;
    }

    // getAvailableReviewers()
    public List<Reviewer> getAvailableReviewers() {

        // fetchReviewers()
        List<Reviewer> reviewerList =
                database.fetchReviewers();

        // filterConflicts(reviewerList)
        List<Reviewer> noConflictReviewers =
                filterConflicts(reviewerList);

        // checkWorkload(reviewerList)
        List<Reviewer> availableReviewers =
                checkWorkload(noConflictReviewers);

        return availableReviewers;
    }

    // filterConflicts(reviewerList)
    public List<Reviewer> filterConflicts(
            List<Reviewer> reviewerList) {

        List<Reviewer> filteredReviewers =
                new ArrayList<>();

        System.out.println("\nFiltering conflicts...");

        for (Reviewer reviewer : reviewerList) {

            if (reviewer.getConflictStatus()
                    .equalsIgnoreCase("no")) {

                filteredReviewers.add(reviewer);

                System.out.println(
                        reviewer.getName()
                                + " has NO conflict."
                );
            }
            else {

                System.out.println(
                        reviewer.getName()
                                + " removed due to conflict."
                );
            }
        }

        return filteredReviewers;
    }

    // checkWorkload(reviewerList)
    public List<Reviewer> checkWorkload(
            List<Reviewer> reviewerList) {

        List<Reviewer> availableReviewers =
                new ArrayList<>();

        System.out.println("\nChecking reviewer workload...");

        for (Reviewer reviewer : reviewerList) {

            if (reviewer.getWorkloadStatus()
                    .equalsIgnoreCase("low")) {

                availableReviewers.add(reviewer);

                System.out.println(
                        reviewer.getName()
                                + " has LOW workload."
                );
            }
            else {

                System.out.println(
                        reviewer.getName()
                                + " removed due to HIGH workload."
                );
            }
        }

        return availableReviewers;
    }
}