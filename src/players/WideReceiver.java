package players;

/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/
import java.util.Random;

public class WideReceiver extends Player {
    public WideReceiver(String name, int skillLevel) {
        super(name, "Wide Receiver", skillLevel); 
        getStats().put("Catches", 0);
        getStats().put("Receiving Yards", 0);
        getStats().put("Touchdowns", 0);
    }
    @Override
    public String play() {
        Random rand = new Random();
        int yards = rand.nextInt(15) + 1; // Yards gained
        boolean success = rand.nextBoolean(); // 50% chance for a catch
        if (success) {
            incrementStat("Catches", 1);
            incrementStat("Receiving Yards", yards);
            // Chance for TD
            if (rand.nextInt(100) < 20) {
                incrementStat("Touchdowns", 1);
                return getName() + " caught a pass for " + yards + " yards and scored a touchdown!";
            }
            return getName() + " caught a pass for " + yards + " yards.";
        } else {
            return getName() + " dropped the pass.";
        }
    }
}
