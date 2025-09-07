package players;

/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/  

import java.util.Random;

public class Defender extends Player {

    public Defender(String name, int skillLevel) {
        super(name, "Defender", skillLevel); // Pass skillLevel to the base Player class
        getStats().put("Tackles", 0);
        getStats().put("Interceptions", 0);
    }
    @Override
    public String play() {
        Random rand = new Random();
        boolean success = rand.nextBoolean(); // 50% chance for a successful tackle/interception
        if (success) {
            incrementStat("Tackles", 1);
            return getName() + " made a tackle!";
        } else {
            // 25% chance to pick ball
            if (rand.nextInt(100) < 25) {
                incrementStat("Interceptions", 1);
                return getName() + " intercepted the ball!";
            }
            return getName() + " missed the play.";
        }
    }
}
