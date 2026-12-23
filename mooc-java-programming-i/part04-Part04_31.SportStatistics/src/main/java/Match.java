import java.util.concurrent.ThreadLocalRandom;

public class Match {
    private String matchId;
    private Team homeTeam;
    private Team visitTeam;
    private int homePoints;
    private int visitPoints;

    public Match(Team homeTeam, Team visitTeam, int homePoints, int visitPoints) {
        this.matchId = Integer.toString(ThreadLocalRandom.current().nextInt(100000, 1000000));
        this.homeTeam = homeTeam;
        this.homePoints = homePoints;

        this.visitTeam = visitTeam;
        this.visitPoints = visitPoints;
    }

    public Team getHomeTeam() {
        return this.homeTeam;
    }

    public int getHomePoints() {
        return this.homePoints;
    }

    public Team getVisitTeam() {
        return this.visitTeam;
    }

    public int getVisitPoints() {
        return this.visitPoints;
    }

    public Team getWinningTeam() {
        return (this.homePoints > this.visitPoints)
                ? this.homeTeam
                : this.visitTeam;
    }

    public boolean isInvolved(String targetName) {
        return targetName.equals(this.homeTeam.getTeamName())
                || targetName.equals(this.visitTeam.getTeamName());
    }
}
