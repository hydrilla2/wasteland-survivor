package game.animal;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ability.Abilities;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
import game.interfaces.Poissonable;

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

    public static final int MIN_HEALTH = 0;

    public static final int MIN_WARMTH = 0;

    public static final int MIN_HYDRATION = 0;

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

        if (!this.hasAbility(AbilityInjector.getColdResistant())){
            this.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.DECREASE,1);
        }

        this.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.DECREASE,1);

        if (!this.isConscious()){
            this.unconscious(map);
            return ActionInjector.getDoNothingAction();
        }

        for (Behaviour behaviour : behaviours.values()) {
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
        if (!this.isTamed()){
            if (otherActor.hasAbility(AbilityInjector.getCanTame()) && otherActor.hasAbility(AbilityInjector.getCanBeEaten())){
                for(Item item: otherActor.getItemInventory()){
                    if (item.hasAbility(AbilityInjector.getCanBeEaten())){
                        actions.add(ActionInjector.getTameAction(this,item,item.allowableActions(otherActor,map),direction));
                    }
                }
            }
        }

        if(this.isOwner(otherActor)){
            if(!this.getItemInventory().isEmpty()){
                actions.add(ActionInjector.getDeliverAction(this,otherActor));
            }
            return actions;
        }

        if(otherActor.hasAbility(AbilityInjector.getCanAttack())){
            actions.add(ActionInjector.getAttackAction(this, direction));
        }
        return actions;
    }

    public abstract Animal copy();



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
            this.disableAbility(AbilityInjector.getHostileToPlayer());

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

    @Override
    public boolean isConscious(){
        return this.getAttribute(BaseAttributes.HEALTH) > MIN_HEALTH &&
                this.getAttribute(Attribute.HYDRATION) > MIN_HYDRATION &&
                this.getAttribute(Attribute.WARMTH) > MIN_WARMTH;
    }

    @Override
    public String toString() {
        return super.toString() + " with Warmth ("
                + this.getAttribute(Attribute.WARMTH) + "/" + this.getMaximumAttribute(Attribute.WARMTH) + ")"
                + " Hydration ("
                + this.getAttribute(Attribute.HYDRATION) + "/" + this.getMaximumAttribute(Attribute.HYDRATION) + ")";
    }
}
