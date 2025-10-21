package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;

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

    /** The remaining number of turns the infection effect will last. */
    private int duration;

    /** The chance of zombification for the actor each turn */
    private final double zombifyChance;

    /** The actor that's currently infected. */
    private Actor actor;

    /**
     * Display instance used to output turns remaining messages to the console.
     */
    private Display display = new Display();

    public Infection(Actor actor, int duration, int zombifyChance) {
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
        //Math.random calculate chances from 0 to 1
        if (Math.random() < zombifyChance) {
            // actor becomes a zombie
            display.println(actor + " have been zombified!");
        } else {
            // actor resists infection
            display.println(actor + " resisted the infection, for now");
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
    private void zombify(Location location){
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
        location.addActor(//blabla);
    }
}


