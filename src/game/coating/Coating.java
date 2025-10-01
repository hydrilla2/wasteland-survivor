package game.coating;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.ability.Abilities;

public interface Coating {

    public Abilities getAbility();

    public Item getItem();
}
