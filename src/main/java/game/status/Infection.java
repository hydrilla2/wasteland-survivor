package game.status;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.zombies.*;

/**
 * A status effect that might zombify the status receiver by chance over time.
 *
 * <p>
 * Infection represents the receiver actor is infected, where they might turn into
 * a zombie by chance, where the infected dies and then spawns a zombie type
 * based on it's maximum health
 * </p>
 *
 * @author Tan Le Han
 * @since 21/10/2025
 * @version 3.0
 */
public class Infection implements Status{

    /** The minimum of max hp the actor needed to zombify into Tank Zombie */
    private static final int MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE = 200;

    /** The remaining number of turns the infection effect will last. */
    private int duration;

    /** The chance of zombification for the actor each turn */
    private final double zombifyChance;

    /** The actor that's currently infected. */
    private final Actor actor;

    /**
     * Display instance used to output turns remaining messages to the console.
     */
    private Display display = new Display();

    public Infection(Actor actor, int duration, double zombifyChance) {
        this.duration = duration;
        this.zombifyChance = zombifyChance;
        this.actor = actor;
    }

    /**
     * Determines if the actor will zombify each tick and decreases the remaining duration.
     *
     * @param gameEntity the entity that is infected
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        this.duration--;
        try {
            //Math.random calculate chances from 0 to 1
            if (Math.random() < zombifyChance) {
                // actor becomes a zombie
                zombify(location);

            } else {
                // actor resists infection
                display.println(actor + " resisted the infection, for now");
            }
        } catch (GameEngineException e) {
            display.println("Error while zombifying " + actor + ": " + e.getMessage());
        }

    }

    /**
     * Indicates whether the Infection status has ended
     *
     * @return true if active, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    /**
     * Returns a string representation of the infection status showing remaining duration.
     *
     * @return a description of the status including turns remaining
     */
    @Override
    public String toString() {
        return "Infection (" + this.duration + " turns remaining)";
    }

    /**
     * Process the zombification progress for the infected.
     *
     * @param location the location of the entity
     */
    private void zombify(Location location) throws GameEngineException {
        //actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
        display.println(actor.unconscious(location.map()));
        if (actor.getMaximumAttribute(BaseAttributes.HEALTH) >= MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE){
            display.println(actor + " have been zombified into a Zombie Tank!");
            location.addActor(new ZombieTank());
        }
        else{
            display.println(actor + " have been zombified into a Zombie Infector!");
            location.addActor(new ZombieInfector());
        }
    }
}


