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

    private static final int DURATION = 3;

    public Snow() {
        super('.', "Snow");
    }

    public void applyEffect(Actor attacker, Actor target){
        if (!target.hasAbility(Abilities.COLD_RESISTANT)){
            target.addStatus(new Frostbite(DURATION));
        }
    }

    @Override
    public ItemAbility getAbility() {
        return ItemAbility.FROSTBITE;
    }

    public Item getItem(){
        return this;
    }
}
