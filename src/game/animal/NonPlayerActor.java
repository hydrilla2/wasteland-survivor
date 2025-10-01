package game.animal;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

import java.util.Map;
import java.util.TreeMap;

/**
 * Abstract class for NonPlayerActors in the game.
 * <p>
 * NonPlayerActors are NPC of the game where they can
 * use behaviours to generate the actions in each turn.
 *
 *
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-10-01
 */
public abstract class NonPlayerActor extends Actor {

    /**
     * the behaviour based on the priority
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();



    /**
     * The constructor of the NonPlayerActor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the
     *                    display
     * @param hitPoints   the Actor's starting hit points
     */
    public NonPlayerActor(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Gets the behaviours of the class
     *
     * @return the behaviours of the class
     */
    protected Map<Integer, Behaviour> getBehaviours() {
        return behaviours;
    }

    /**
     * Adds a behaviour to the animal based on the priority.
     *
     * @param priority   the level of priority
     * @param behaviour  the added behaviour
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        this.behaviours.put(priority, behaviour);
    }

    /**
     * Executes the highest-priority behaviour or does nothing if none apply.
     *
     * @return the action that will be done by the animal
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (lastAction != null){
            if (lastAction.getNextAction() != null)
                return lastAction.getNextAction();
        }

        for (Behaviour behaviour : getBehaviours().values()) {
            Action action = behaviour.generateAction(this, map);
            if (action != null)
                return action;
        }
        return ActionInjector.getDoNothingAction();
    }

    /**
     * Returns a list of actions that another actor （player） can perform on this actor.
     *
     * The available actions depend on the current state of this actor:
     *
     * If this actor has not been tamed and the other actor has the ability to tame and provide etable items,
     * a TameAction will be added for each etable item in the other actor's inventory.
     * If the other actor is the owner of this actor, and this actor has items in its inventory,
     * a DeliverAction will be added to transfer items to the owner.
     * If the other actor can attack, an {AttackAction will be added.
     *
     *
     * @param otherActor the actor interacts with this actor
     * @param direction  the direction of the other actor relative to this actor
     * @param map        the game map where this interaction occurs
     * @return an ActionList contains all possible actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if(otherActor.hasAbility(AbilityInjector.getCanAttack())){
            actions.add(ActionInjector.getAttackAction(this, direction));
        }
        return actions;
    }


}
