package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.ability.ItemAbility;

public interface Coating {
    public void applyEffect(Actor attacker, Actor target);

    public ItemAbility getAbility();

    public Item getItem();
}
