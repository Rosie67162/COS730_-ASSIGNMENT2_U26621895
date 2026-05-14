public class Validator {

    // validateFormat(data)
    public boolean validateFormat(Submission submission) {

        if (submission.getTitle().isEmpty() || submission.getContent().isEmpty()) {
            return false;
        }

        return true;
    }
}