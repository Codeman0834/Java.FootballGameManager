package teams;

/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/
 import players.Player;
import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name;
    private List<Player> players;
    private static final int MAX_PLAYERS = 30;  // Maximum size for team
    // Constructor
    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>(); 
    }
    // Getter for team name
    public String getName() {
        return name;
    }
       public boolean addPlayer(Player player) {
        if (players.size() < MAX_PLAYERS) {
            players.add(player);
            return true; // Player added 
        }
        return false; 
    }
    // Remove a player 
    public boolean removePlayer(Player player) {
       return players.remove(player); 
    }
    // Get the list of players on the team
    public List<Player> getPlayers() {
        return players;
    }
    // Find a player by name
    public Player getPlayerByName(String playerName) {
       for (Player player : players) {
            if (player.getName().equals(playerName)) {
                return player; // Return the player if found
            }
        }
        return null; // Player not found
    }
    // Get total yards 
    public int getTotalYards() {
        int totalYards = 0;
       for (Player player : players) {
            totalYards += player.getYards();
        }
        return totalYards;
    } 
    public int getTotalTouchdowns() {
        int totalTouchdowns = 0;
       for (Player player : players) {
            totalTouchdowns += player.getStats().getOrDefault("Touchdowns", 0);
        }
        return totalTouchdowns;
    }  
    public String getTeamStats() {
        StringBuilder stats = new StringBuilder();
        for (Player player : players) {
            stats.append("Player: ").append(player.getName())
                 .append(" | Position: ").append(player.getPosition())
                 .append(" | Yards: ").append(player.getYards())
                 .append(" | Stats: ").append(player.getStats()).append("\n");
        }
        return stats.toString();
    }
}