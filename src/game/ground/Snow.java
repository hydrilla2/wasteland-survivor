package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.ability.ItemAbility;
import game.injector.AbilityInjector;
import game.interfaces.Coating;


/**
 * A class representing snow on the ground.
 * @author Adrian Kristanto
 */
public class Snow extends Ground implements Coating {

    public Snow() {
        super('.', "Snow");
    }

    /**
     * Defines what happens when this snow is used as a coating.
     * <p>
     * Currently, this implementation does nothing but may optionally
     * transform the ground (e.g., flip to {@code Dirt}) in future.
     * </p>
     *
     * @param actor the {@link Actor} applying or interacting with the coating
     */
    @Override
    public void coated(Actor actor) {
        //Optional: flip to Dirt
    }

    /**
     * Gets the frostbite ability granted by snow when used as a coating.
     *
     * @return the {@link ItemAbility} representing frostbite
     */
    @Override
    public ItemAbility getAbility() {
        return AbilityInjector.getFrostbite();
    }
}
