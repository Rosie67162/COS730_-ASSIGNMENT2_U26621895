import java.util.Scanner;

public class Reviewer {

    private String name;
    private String conflictStatus;
    private String workloadStatus;

    public Reviewer(String name,
                    String conflictStatus,
                    String workloadStatus) {

        this.name = name;
        this.conflictStatus = conflictStatus;
        this.workloadStatus = workloadStatus;
    }

    public String getName() {
        return name;
    }

    public String getConflictStatus() {
        return conflictStatus;
    }

    public String getWorkloadStatus() {
        return workloadStatus;
    }

    // submitScore(score)
    public int submitScore() {

        Scanner scanner = new Scanner(System.in);

        System.out.print(name + " enter score: ");
        int score = scanner.nextInt();

        return score;
    }
}