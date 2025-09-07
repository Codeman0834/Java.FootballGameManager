package game ;
/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/

import players.Player;
import teams.Team;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class FootballGameManager {
    private Map<String, Team> teams;  
       public FootballGameManager(String team1Name, String team2Name) {
      teams = new HashMap<>();
      teams.put(team1Name, new Team(team1Name));
      teams.put(team2Name, new Team(team2Name));
    }
    // Add player to team
    public boolean addPlayerToTeam(String teamName, Player player) {
        Team team = teams.get(teamName);
        if (team != null) {
            team.addPlayer(player);
            return true;
        }
        return false;
    }
   // Simulate a play for team 
    public String simulatePlay(Team team) {
        Random rand = new Random();
        Player player = team.getPlayers().get(rand.nextInt(team.getPlayers().size()));
        return player.play();  // Simulate a play for a random player from the team
    }
    // Display the current score 
    public String getCurrentScore() {
        StringBuilder score = new StringBuilder();
        for (Team team : teams.values()) {
         score.append(team.getName()).append(" Score: ").append(team.getTotalTouchdowns()).append(" - ");
        }
        return score.toString();
    }
    // Get team stats
    public String getTeamStats(String teamName) {
        Team team = teams.get(teamName);
        if (team != null) {
            return team.getTeamStats();
        }
        return "Invalid team name!";
    }    
    public String simulateGame() {
        StringBuilder gameReport = new StringBuilder();
        for (int i = 0; i < 10; i++) {  
            for (Team team : teams.values()) {
                gameReport.append("\n").append(team.getName()).append(": ").append(simulatePlay(team));
            }
        }

        gameReport.append("\nFinal Score: ").append(getCurrentScore());
        return gameReport.toString();
    }
}