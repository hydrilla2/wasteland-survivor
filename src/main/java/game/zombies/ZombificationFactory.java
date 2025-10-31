package game.zombies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;

/**
 * A factory class responsible for creating specific {@link Zombie} instances
 * based on the attributes of the infected actor.
 *
 * <p>
 * The {@code ZombificationFactory} encapsulates the logic for determining
 * which type of zombie an infected actor will transform into.
 * If the actor's maximum health is greater than or equal to a defined threshold,
 * it becomes a {@link ZombieTank}. Otherwise, it becomes a {@link ZombieInfector}.
 * </p>
 *
 * <p>
 * This design centralizes zombie creation logic, improving maintainability and
 * adhering to the Single Responsibility Principle by decoupling creation
 * decisions from the {@link Zombification} process.
 * </p>
 *
 * <pre>
 * Example usage:
 *     Actor zombie = ZombificationFactory.createZombie(infectedActor);
 * </pre>
 *
 * @author Tan Le Han
 * @since 31/10/2025
 * @version 3.0
 */
public class ZombificationFactory {

    /** The minimum of max hp the actor needed to zombify into Tank Zombie */
    private static final int MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE = 200;

    public static Zombie createZombie(Actor actor){
        if (actor.getMaximumAttribute(BaseAttributes.HEALTH) >= MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE){

            return new ZombieTank();
        }
        else{
            return new ZombieInfector();
        }
    }
}
