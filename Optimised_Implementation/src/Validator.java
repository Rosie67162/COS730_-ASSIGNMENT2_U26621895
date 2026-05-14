public class Validator {

    // ONLY validates submission
    public boolean validateSubmission(
            Submission submission) {

        if (submission.getTitle().isEmpty()
                || submission.getContent().isEmpty()) {

            return false;
        }

        return true;
    }
}