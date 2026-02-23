import java.time.format.DateTimeFormatter;

public class MissionControl {

    public static void main(String[] args) {

        // Create Secret Agent
        SecretAgent agent = new SecretAgent("007", "James Bond", 5);

        System.out.println("=== AGENT STATUS ===");
        System.out.println("Agent ID: " + agent.getAgentId());
        System.out.println("Codename: " + agent.getCodename());
        System.out.println("Clearance Level: " + agent.getClearanceLevel());
        System.out.println("On Mission: " + agent.isOnMission());

        // Create Mission
        Mission mission = new Mission();
        mission.displayMissionBriefing();

        // Decision Logic
        if (agent.getClearanceLevel() >= mission.getDifficulty()) {
            agent.startMission();
            System.out.println("\nAgent " + agent.getAgentId() + " is cleared for mission.");
        } else {
            System.out.println("\nAgent " + agent.getAgentId() +
                    "'s clearance is too low for this mission.");
        }

        // Updated status
        System.out.println("\n=== UPDATED AGENT STATUS ===");
        System.out.println("On Mission: " + agent.isOnMission());

        // Simulate mission completion
        if (agent.isOnMission()) {

            try {
                Thread.sleep(2000); // simulate time passing
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            agent.completeMission();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MMMM dd, yyyy hh:mm:ss a");

            System.out.println("\nMission completed!");
            System.out.println("Last Mission Completion Time: " +
                    agent.getLastMissionCompletionTime().format(formatter));
        }

        System.out.println("\nGo go go, agent!");
    }
}