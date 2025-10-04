package game.statefulCreature;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animal.NonPlayerActor;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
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
     */
    public StatefulCreature(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Initialise the state.
     *
     * @param initial the initial state given for creature
     */
    public void initState(State initial) {
        this.setState(initial);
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

    /**
     * Description for the stateful creature
     *
     * @return the information of this stateful creature
     */
    @Override
    public String toString() {
        return super.toString() + " (" + this.currentState + ")";
    }


    /**
     * Returns a list of actions that another actor （player） can perform on this actor.
     * If the other actor can attack, an AttackAction will be added.
     *
     * @param otherActor the actor interacts with this actor
     * @param direction  the direction of the other actor relative to this actor
     * @param map        the game map where this interaction occurs
     * @return an ActionList contains all possible actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map){
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if(otherActor.hasAbility(AbilityInjector.getCanAttack())){
            actions.add(ActionInjector.getAttackAction(this, direction));
        }
        return actions;
    }
}
