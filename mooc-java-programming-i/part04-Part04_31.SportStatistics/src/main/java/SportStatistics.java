
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SportStatistics {

    // Check whether newTeamName has existed in listTeam
    private static Team findOrCreateTeam(String newTeamName, List<Team> teams) {
        for (Team team : teams) {
            if (team.getTeamName().equals(newTeamName)) {
                return team;
            }
        }

        Team newTeam = new Team(newTeamName);
        teams.add(newTeam);

        return newTeam;
    }

    private static void readFile(String fileName, List<Team> teams, List<Match> matches) throws IOException {
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {

            long lineNumber = 0;
            while (scanner.hasNextLine()) {
                String contentLine = scanner.nextLine();
                lineNumber++;

                // Continue if line is blank
                if (contentLine.isBlank()) {
                    System.out.println("Blank line");
                    continue;
                }

                String[] parts = contentLine.split(",", -1);

                // Inform err + continue when the line is not enough 4 parts
                if (parts.length != 4) {
                    System.err.println("The line " + lineNumber + " does not contain exactly 4 parts");
                    continue;
                }

                // check input condition
                String homeName = parts[0].strip();
                String visitName = parts[1].strip();

                Team homeTeam = findOrCreateTeam(homeName, teams);
                Team visitTeam = findOrCreateTeam(visitName, teams);

                int homePoints, visitPoints;
                try {
                    homePoints = Integer.parseInt(parts[2].strip());
                    visitPoints = Integer.parseInt(parts[3].strip());
                } catch (NumberFormatException e) {
                    System.out.println("Cannot convert points to integer. Look at line " + lineNumber);
                    continue;
                }

                // create match object and add to matchList
                matches.add(new Match(homeTeam, visitTeam, homePoints, visitPoints));

            }
        }
    }

    // Traverse the matchList
    // modify:
    // - the matchNumber of a team
    // - the number of wins + losses
    private static TeamStatistics calculateStatistics(
            String targetTeamName,
            List<Match> matches) {

        TeamStatistics teamStatistics = new TeamStatistics(0, 0);

        for (Match match : matches) {
            if (!match.isInvolved(targetTeamName)) {
                continue;
            }

            if (targetTeamName.equals(match.getWinningTeam().getTeamName())) {
                teamStatistics.recordWin();
            } else {
                teamStatistics.recordLoss();
            }
        }

        return teamStatistics;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user to give file name
        System.out.println("File:");
        String fileName = scanner.nextLine().strip();

        // Ask the user to give the target team name to calculate the number of matches.
        System.out.println("Team:");
        String teamName = scanner.nextLine().strip();

        // Read file and create lists of matches (each match contains 2 teams)
        List<Team> teams = new ArrayList<>();
        List<Match> matches = new ArrayList<>();

        try {
            readFile(fileName, teams, matches);
        } catch (IOException e) {
            System.out.println(e);
        }

        // traverse the matches
        TeamStatistics teamStatistics = calculateStatistics(teamName, matches);

        // Print number of matches
        System.out.println("Games: " + teamStatistics.getGameNumber());

        // Print number of matches won / lost;
        System.out.println("Wins: " + teamStatistics.getWinNumber());
        System.out.println("Losses: " + teamStatistics.getLossesNumber());
    }

}
