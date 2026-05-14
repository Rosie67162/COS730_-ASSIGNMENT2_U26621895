public class Submission {

    private String title;
    private String content;

    public Submission(String title,
                      String content) {

        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
