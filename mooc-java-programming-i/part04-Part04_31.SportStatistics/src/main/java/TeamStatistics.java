public class TeamStatistics {
    private int games = 0;
    private int wins = 0;

    public TeamStatistics(int games, int wins) {
        this.games = games;
        this.wins = wins;
    }

    public int getGameNumber() {
        return this.games;
    }

    public int getWinNumber() {
        return this.wins;
    }

    public int getLossesNumber() {
        return this.games - this.wins;
    }

    public void recordWin() {
        this.games++;
        this.wins++;
    }

    public void recordLoss() {
        this.games++;
    }
}
