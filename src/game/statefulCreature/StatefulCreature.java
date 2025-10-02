package game.statefulCreature;

import game.animal.NonPlayerActor;
import game.injector.StatusInjector;
import game.state.State;

/**
 * A creature that has a state which can change over time.
 * The state can apply effects and be switched dynamically.
 */
public abstract class StatefulCreature extends NonPlayerActor {

    private State currentState;

    /**
     * Creates a StatefulCreature object.
     *
     * @param name the creature's name
     * @param displayChar the character representing the creature
     * @param hitPoints the creature's hit points
     * @param state the initial state of the creature
     */
    public StatefulCreature(String name, char displayChar, int hitPoints,State state) {
        super(name, displayChar, hitPoints);
        this.setState(state);
        this.addStatus(StatusInjector.getStateStatus(this));
    }

    /**
     * Advances the creature to its next state.
     */
    public void nextState(){
        currentState.nextState();
    }

    /**
     * Switches the creature to a new state, removing the effects of the current state
     * and applying the effects of the new state.
     *
     * @param newState the new state to switch to
     */
    public void switchState(State newState){
        this.currentState.removeEffect();
        this.setState(newState);
    }

    /**
     * Set to a new state and apply the effect
     *
     * @param state the new state to be set
     */
    private void setState(State state){
        this.currentState = state;
        this.currentState.applyEffect();
    }

}
