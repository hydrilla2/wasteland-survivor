package game.zombies;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Zombifier;

/**
 * Zombification process for the infected actor
 *
 * <p>
 * It removes the infected actor from the map and replace it with a
 * corresponding zombie type based on the max health
 * </p>
 *
 * @author Tan Le Han
 * @since 31/10/2025
 * @version 3.0
 */
public class Zombification implements Zombifier {

    /** The minimum of max hp the actor needed to zombify into Tank Zombie */
    private static final int MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE = 200;


    /**
     * Process the zombification progress for the infected.
     *
     * @param location the location of the entity
     * @param actor the infected actor
     * @return string description of zombification, specifically what zombie type is turned
     */
    public String zombify(Location location, Actor actor) throws GameEngineException {
        String result = "";
        result += actor.unconscious(location.map()) + "\n";
        if (actor.getMaximumAttribute(BaseAttributes.HEALTH) >= MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE){
            result += actor + " have been zombified into a Zombie Tank!";
            location.addActor(new ZombieTank());
        }
        else{
            result += actor + " have been zombified into a Zombie Infector!";
            location.addActor(new ZombieInfector());
        }

        return result;
    }
}


