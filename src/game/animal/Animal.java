package game.animal;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import game.ability.Abilities;
import game.ability.ItemAbility;
import game.action.AttackAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.DeliverAction;
import game.action.TameAction;
import game.status.Status;
import game.taming.Tameable;

import java.util.Map;
import java.util.TreeMap;

/**
 * Abstract class for animals in the game.
 * <p>
 * Animals use behaviours to generate the actions in each turn,
 * and can be attacked by actors with the {@code CAN_ATTACK} ability.
 * Animal can be tammed by the actor who has ability to tame
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public abstract class Animal extends Actor implements Tameable {

    /**
     * the behaviour based on the priority
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();
    /**
     * Check if tame or not
     */
    private boolean tamed = false;
    /**
     * the probability to tame the animal successfully
     */
    private double tameProbability;
    /**
     * the owner of the animal
     */
    private Actor owner = null;

    /**
     * Constructors
     *
     * @param name        the animal's name
     * @param displayChar the character to display on the map
     * @param hitPoints   the beginning hit points
     * @param tameProbability the probability to tame the animal successfully
     */
    public Animal(String name, char displayChar, int hitPoints, double tameProbability) {
        super(name,displayChar,hitPoints);
        this.tameProbability = tameProbability;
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
     * Adds new behaviour to the animal based on the priority when be tamed.
     *
     * @param tamer the actor that tame the animal successfully
     */
    public abstract void addNewBehaviour(Actor tamer);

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

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (!this.isTamed()){
            if (otherActor.hasAbility(Abilities.CAN_TAME) && otherActor.hasAbility(ItemAbility.CAN_BE_EATEN)){
                for(Item item: otherActor.getItemInventory()){
                    if (item.hasAbility(ItemAbility.CAN_BE_EATEN)){
                        actions.add(new TameAction(this,item,item.allowableActions(otherActor,map),direction));
                    }
                }
            }
        }

        if(this.isOwner(otherActor)){
            if(!this.getItemInventory().isEmpty()){
                actions.add(new DeliverAction(this,otherActor));
            }
            return actions;
        }

        if(otherActor.hasAbility(Abilities.CAN_ATTACK)){
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }

    /**
     * Tame the animal based on the given actor.
     *
     * @param tamer the actor tries to tame this animal
     * @return a message shows whether taming was successful
     */
    @Override
    public String tameBy(Actor tamer) {
        //avoid be tamed if tameProbability is 0
        double chance = Math.random();
        if (chance > 0 && chance <= this.tameProbability) {
            this.tamed = true;
            this.owner = tamer;

            // reset behaviours
            this.behaviours.clear();
            this.disableAbility(Status.HOSTILE_TO_PLAYER);

            // new "tamed" behaviours
            this.addNewBehaviour(tamer);

            return this + " is tamed successfully by " + tamer;
        }
        return this + " is tamed unsuccessfully by " + tamer;
    }

    /**
     * Checks if the animal has been tamed or not.
     *
     * @return true if tamed, false otherwise
     */
    @Override
    public boolean isTamed() {
        return tamed;
    }

    /**
     * Checks if the given actor is the owner of this animal.
     *
     * @param actor the actor to check
     * @return true if the actor is the owner, false otherwise
     */
    @Override
    public boolean isOwner(Actor actor) {
        return this.owner == actor;
    }
}
