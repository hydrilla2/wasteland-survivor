package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.statefulCreature.StatefulCreature;

/**
 * A status that updates a {@link StatefulCreature}'s state each tick.
 * This status remains active when the creature exists.
 */
public class StateStatus implements Status {
    private final StatefulCreature creature;

    /**
     * Creates a StateStatus for the given creature.
     *
     * @param creature the creature whose state will be updated
     */
    public StateStatus(StatefulCreature creature) {
        this.creature = creature;
    }

    /**
     * Called each tick to change the creature's state.
     *
     * @param entity the entity currently affected
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity entity, Location location) {
        creature.nextState(); // change to another state
    }

    /**
     * Always returns true since this status remains active.
     *
     * @return true
     */
    @Override
    public boolean isStatusActive() {
        return true; // stays as long as the creature is alive
    }
}
