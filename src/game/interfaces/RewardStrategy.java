package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;

public interface RewardStrategy {
    public String apply(Actor player);
}
