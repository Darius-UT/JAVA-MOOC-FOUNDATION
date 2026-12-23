import java.util.UUID;

public class Team {
    private String teamId;
    private String teamName;


    public Team(String name) {
        this.teamId = UUID.randomUUID().toString();
        
        if (name.isBlank()) {
            System.out.println("Cannot create Team object because of blank name.");
            return;
        }
        
        this.teamName = name;
    }

    public String getTeamName() {
        return this.teamName;
    }
}
