package game.state;

import game.statefulCreature.StatefulCreature;

import java.util.Random;

/**
 * Abstract class for different states of a StatefulCreature.
 *
 * Each state can apply and remove effects and determine the next state
 * based on random chance.
 */
public abstract class State {

    /** The creature that owns this state */
    protected final StatefulCreature stateOwner;

    /** Random generator for state transitions */
    private static final Random random = new Random();

    /**
     * Constructor
     *
     * @param stateOwner the creature that owns this state
     */
    public State(StatefulCreature stateOwner){
        this.stateOwner = stateOwner;
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public abstract void nextState();

    /**
     * Removes the effects of this state from the creature.
     */
    public abstract void removeEffect();

    /**
     * Applies the effects of this state to the creature.
     */
    public abstract void applyEffect();

    /**
     * Generates a random percentage (0-99) for state transitions.
     *
     * @return a random integer between 0 and 99
     */
    public int randomPercentage(){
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
