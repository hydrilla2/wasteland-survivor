package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;
import game.Frostbite;
import game.ability.Abilities;
import game.ability.ItemAbility;
import game.interfaces.Coating;


/**
 * A class representing snow on the ground.
 * @author Adrian Kristanto
 */
public class Snow extends Ground implements Coating {

    public Snow() {
        super('.', "Snow");
    }

    public void coated(Actor actor) {
        //Optional: flip to Dirt
    }

    @Override
    public ItemAbility getAbility() {
        return ItemAbility.FROSTBITE;
    }
}
