package game.reward;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import game.interfaces.RewardStrategy;

public class HealReward implements RewardStrategy {
    private final int HEALING_POINT = 10;
    private final Display display = new Display();

    @Override
    public String applyEffect(Actor player) {
        player.heal(HEALING_POINT);
        return player + " get healed by " + HEALING_POINT + " " +
                "HP";
    }
}
