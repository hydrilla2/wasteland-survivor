package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.GroundAbility;
import game.ability.ItemAbility;
import game.injector.AbilityInjector;
import game.injector.StatusInjector;
import game.interfaces.Coating;
import game.interfaces.Frostable;


/**
 * A class representing snow on the ground.
 * @author Adrian Kristanto
 *
 * Modified by NG MING JUN
 * VERSION: 1.0
 * SINCE: 10/1/2025
 */
public class Snow extends Ground implements Coating {

    /** Duration (in turns) for frostbite effect. */
    private final int FROSTBITE_DURATION = 3;

    /** Damage dealt per turn by frostbite effect. */
    private final int FROSTBITE_DAMAGE = 1;

    /** The frostbite ability associated with the Snow. */
    private final ItemAbility ability = AbilityInjector.getFrostbite();

    public Snow() {
        super('.', "Snow");
        this.enableAbility(GroundAbility.CAN_PLANT);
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
        return ability;
    }

    /**
     * Applies the poison effect to the target actor when the coating is active.
     *
     * @param target the {@link Actor} being poisoned
     * @param map    the {@link GameMap} containing the target
     */
    @Override
    public void applyEffect(Actor target, GameMap map) {
        if (!target.hasAbility(AbilityInjector.getColdResistant())) {
            Location locationOfTarget = map.locationOf(target);
            Frostable FrostableTarget =
                    locationOfTarget.getActorAs(Frostable.class);
            target.addStatus(StatusInjector.getFrostbiteStatus(FrostableTarget,FROSTBITE_DURATION,FROSTBITE_DAMAGE));
        }
    }
}
