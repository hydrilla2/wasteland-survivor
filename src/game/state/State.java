package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.statefulCreature.StatefulCreature;

import java.util.Random;

/**
 * Abstract class for different states of a StatefulCreature.
 *
 * Each state can apply and remove effects and determine the next state
 * based on random chance.
 */
public abstract class State implements Status {

    /** The creature that owns this state */
    protected final StatefulCreature stateOwner;

    private boolean active = true;

    /**
     * Constructor
     *
     * @param stateOwner the creature that owns this state
     */
    public State(StatefulCreature stateOwner){
        this.stateOwner = stateOwner;
    }

    @Override
    public void tickStatus(GameEntity currEntity, Location location) {
        this.applyEffect(currEntity,location);
        this.nextState();
    }

    @Override
    public boolean isStatusActive() {
        return active;
    }

    protected void deActive(){
        this.removeEffect();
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
