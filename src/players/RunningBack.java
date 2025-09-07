package players;

/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/  

import java.util.Random;

public class RunningBack extends Player {
    public RunningBack(String name, int skillLevel) {
        super(name, "Running Back", skillLevel); 
        getStats().put("Rushing Attempts", 0);
        getStats().put("Rushing Yards", 0);
        getStats().put("Touchdowns", 0);
    }
    @Override
    public String play() {
        Random rand = new Random();
        int yards = rand.nextInt(10) + 1; 
        incrementStat("Rushing Attempts", 1);
        incrementStat("Rushing Yards", yards);        
        if (rand.nextInt(100) < 20) { // 20% chance for a TD
            incrementStat("Touchdowns", 1);
            return getName() + " rushed for " + yards + " yards and scored a touchdown!";
        }
        return getName() + " rushed for " + yards + " yards.";
    }
}