package game.animal;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import game.ability.Abilities;
import game.action.AttackAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.HashMap;
import java.util.Map;

/**
 * Abstract class for animals in the game.
 * <p>
 * Animals use behaviours to generate the actions in each turn,
 * and can be attacked by actors with the {@code CAN_ATTACK} ability.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public abstract class Animal extends Actor {

    private Map<Integer, Behaviour> behaviours = new HashMap<>();

    /**
     * Constructors
     *
     * @param name        the animal's name
     * @param displayChar the character to display on the map
     * @param hitPoints   the beginning hit points
     */
    public Animal(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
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
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);
            if (action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Returns actions that another actor can perform on this animal.
     *
     * @return action that other actor can perform on this animal.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasAbility(Abilities.CAN_ATTACK)) {
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }
}
