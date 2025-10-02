package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import game.ability.ItemAbility;

public interface Coating {
    public ItemAbility getAbility();

    public void coated(Actor actor);
}
