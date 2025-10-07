package game.statefulCreature;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.NonPlayerActor;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

/**
 * A creature that has a state which can change over time.
 * The state can apply effects and be switched dynamically.
 */
public abstract class StatefulCreature extends NonPlayerActor {

    private Status currentStatus;
    private Status nextStatus;
    private boolean isChangeState = false;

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
    public void initStatus(Status initial) {
        this.nextStatus = initial;
        this.changeStatus();
    }

    /**
     * Switches the creature to a new state, removing the effects of the current state
     * and applying the effects of the new state.
     *
     * @param newStatus the new state to switch to
     */
    public void switchStatus(Status newStatus){
        this.nextStatus = newStatus;
        this.isChangeState = true;
    }

    /**
     * Change to a new state and apply the effect
     *
     */
    private void changeStatus(){
        this.currentStatus = this.nextStatus;
        this.addStatus(this.currentStatus);
        this.nextStatus = null;
        this.isChangeState = false;    }

    /**
     * Description for the stateful creature
     *
     * @return the information of this stateful creature
     */
    @Override
    public String toString() {
        return super.toString() + " (" + this.currentStatus + ")";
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

    /**
     * Select and return an action to perform on the current turn.
     * Also, handling the changes of state
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (isChangeState){
            display.println(this + " changes from " + this.currentStatus + " to " + this.nextStatus);
            this.changeStatus();
        }
        Action action = super.playTurn(actions, lastAction, map, display);
        return action;
    }
}
