package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A status that heals an actor over a fixed duration.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-9
 */
public class Healing implements Status {

    /** Amount of health restored per tick. */
    private int healingPoint;

    /** Remaining number of ticks before the effect expires. */
    private int duration;

    /** The actor currently being healed. */
    private Actor actor;

    /**
     * Creates a Healing status.
     *
     * @param actor the actor to be healed
     * @param duration how many ticks the healing lasts
     * @param healingPoint how much health is restored per tick
     */
    public Healing(Actor actor,int duration,int healingPoint){
        this.actor = actor;
        this.duration = duration;
        this.healingPoint = healingPoint;
    }

    /**
     * Applies healing to the actor each tick and decreases the remaining duration.
     *
     * @param gameEntity the entity affected
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        actor.heal(healingPoint);
        duration--;
        Display display = new Display();
        display.println(actor + " heals " + healingPoint + ", Healing remaining " + duration +" turns." );
    }

    /**
     * Checks whether the burning effect has expired.
     *
     * @return true if duration is larger than zero, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }
}
