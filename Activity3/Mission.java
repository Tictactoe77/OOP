import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Mission {

    private String missionTarget;
    private LocalDate missionDeadline;
    private int difficulty;

    public Mission() {
        Random random = new Random();

        String[] targets = {
                "Retrieve stolen data",
                "Infiltrate enemy base",
                "Rescue hostage",
                "Destroy enemy communications",
                "Secure classified documents"
        };

        this.missionTarget = targets[random.nextInt(targets.length)];
        this.difficulty = random.nextInt(10) + 1;

        int randomDays = random.nextInt(24) + 7; // 7 to 30 days
        this.missionDeadline = LocalDate.now().plusDays(randomDays);
    }

    public String getMissionTarget() {
        return missionTarget;
    }

    public LocalDate getMissionDeadline() {
        return missionDeadline;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void displayMissionBriefing() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");

        System.out.println("\n*** MISSION BRIEFING ***");
        System.out.println("Target: " + missionTarget);
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Deadline: " + missionDeadline.format(formatter));
    }
}