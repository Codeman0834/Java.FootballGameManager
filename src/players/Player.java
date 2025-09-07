package players;

/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/
import java.util.HashMap;
import java.util.Map;

public abstract class Player {
    private String name;
    private String position;
    private int skillLevel;
    private int yards;  
    private Map<String, Integer> stats;  // holds player stats

    // Constructor for Player
    public Player(String name, String position, int skillLevel) {
        this.name = name;
        this.position = position;
        this.skillLevel = skillLevel;
        this.yards = 0;  
        this.stats = new HashMap<>();  
    }
    // Getter for name
    public String getName() {
        return name;
    }
    // Getter for position
    public String getPosition() {
        return position;
    }
   // Getter for skill level
    public int getSkillLevel() {
        return skillLevel;
    }
    // Getter for stats map
    public Map<String, Integer> getStats() {
        return stats;
    }
    // Getter for yards
    public int getYards() {
        return yards;
    }
    // Method to add yards
    public void addYards(int yards) {
        this.yards += yards;  // Increase the yards by the given value
    }
    // Method to reset yards
    public void resetYards() {
        this.yards = 0;  // Reset yards after a TD
    }    
    public void incrementStat(String statName, int increment) {
        stats.put(statName, stats.getOrDefault(statName, 0) + increment);
    }
    // Abstract method for each player to implement how they play
    public abstract String play();
}
