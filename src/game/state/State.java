package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.TimeHandle;
import game.statefulCreature.StatefulCreature;

import java.util.Random;

/**
 * Abstract class for different states of a StatefulCreature.
 *
 * Each state can apply and remove effects and determine the next state
 * based on random chance.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-8
 */
public abstract class State implements Status {

    /**
     * The creature that currently owns this state.
     */
    protected final StatefulCreature stateOwner;

    /**
     * Show whether this state is currently active.
     */
    private boolean active = true;

    /**
     * The definition of timing behavior for deactivation.
     */
    protected TimeHandle delayInactive = TimeHandle.ORIGINAL_NON_DELAY;

    /**
     * Constructor
     *
     * @param stateOwner the creature that owns this state
     */
    public State(StatefulCreature stateOwner){
        this.stateOwner = stateOwner;
    }

    /**
     * Handles the ticking logic for the state each turn.
     *
     * If the state should deactivate immediately, it becomes inactive.
     * Otherwise, it applies its effect and possibly transitions to another state.
     *
     *
     * @param currEntity the current entity affected by this state
     * @param location the location where the entity is situated
     */
    @Override
    public void tickStatus(GameEntity currEntity, Location location) {
        if (delayInactive == TimeHandle.NON_DELAY){
            this.deActive();
            return;
        }
        this.applyEffect(currEntity,location);
        this.nextState();
    }

    /**
     * Checks whether this state is still active.
     *
     * If inactive, it removes previous applied effects.
     *
     *
     * @return true if the state is active, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        if (!active){
            this.removeEffect();
        }
        return active;
    }

    /**
     * Deactivates this state based on its delay configuration.
     *
     * If the state is set to delay deactivation, it will remain active for one more turn.
     * Otherwise, it becomes inactive immediately.
     *
     */
    protected void deActive(){
        if (delayInactive == TimeHandle.DELAY) {
            active = true;
            delayInactive = TimeHandle.NON_DELAY;
        }
        else
            active = false;
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public abstract void nextState();

    /**
     * Removes the effects of this state from the creature.
     */
    public void removeEffect(){

    }

    /**
     * Applies the effects of this state to the creature.
     */
    public abstract void applyEffect(GameEntity currEntity, Location location);

    /**
     * Generates a random percentage (0-99) for state transitions.
     *
     * @return a random integer between 0 and 99
     */
    public int randomPercentage(){
        Random random = new Random();
        return random.nextInt(100);
    }

    /**
     * Showing information of this state
     *
     * @return a string that provides the information of this state
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}
