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

    // Reviewer only submits score
    public int submitScore(
            Scanner scanner) {

        System.out.print(
                name + " enter score: "
        );

        return scanner.nextInt();
    }
}