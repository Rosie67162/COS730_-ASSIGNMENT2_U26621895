public class UI {

    private SubmissionController controller;

    public UI(SubmissionController controller) {
        this.controller = controller;
    }

    // submitResearchOutput(data)
    public void submitResearchOutput(Researcher researcher, Submission submission) {
        controller.submit(researcher, submission);
    }
}