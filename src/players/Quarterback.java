package players;

/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/
import java.util.Random;

public class Quarterback extends Player {
    public Quarterback(String name, int skillLevel) {
        super(name, "Quarterback", skillLevel); 
        getStats().put("Completions", 0);
        getStats().put("Passing Yards", 0);
        getStats().put("Touchdowns", 0);
        getStats().put("Interceptions", 0);
    }
    @Override
    public String play() {
        Random rand = new Random();
        int yards = rand.nextInt(20) + 1; // Yards gained
        boolean success = rand.nextBoolean(); // 50% chance of completion
        if (success) {
            incrementStat("Completions", 1);
            incrementStat("Passing Yards", yards);
            return getName() + " completed a pass for " + yards + " yards!";
        } else {
            incrementStat("Interceptions", 1);
            return getName() + " threw an interception!";
        }
    }
}
