package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.statefulCreature.StatefulCreature;

/**
 * A status that updates the state of a {@link StatefulCreature} each tick.
 */
public class StateStatus implements Status {

    private final StatefulCreature creature;

    /**
     * Creates a new StateStatus for the given creature.
     *
     * @param creature the creature whose state will be updated
     */
    public StateStatus(StatefulCreature creature){
        this.creature = creature;
    }

    /**
     * Called each tick to advance the creature's state.
     *
     * @param currEntity the entity currently affected (not used)
     * @param location the location of the entity (not used)
     */
    @Override
    public void tickStatus(GameEntity currEntity, Location location) {
        creature.nextState();
    }

    /**
     * Indicates whether this status is still active.
     *
     * @return true if active, false otherwise
     */
    @Override
    public boolean isStatusActive(){
        return true;
    }

}
