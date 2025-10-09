package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attribute.Attribute;
import game.injector.ActionInjector;
import game.interfaces.Bleedable;
import game.interfaces.Flammable;
import game.interfaces.Frostable;
import game.interfaces.Poissonable;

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
public abstract class NonPlayerActor extends Actor implements Flammable, Bleedable, Frostable, Poissonable {

    /**
     * the behaviour based on the priority
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * Display instance used to output spawn messages to the console.
     */
    protected final Display display = new Display();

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
     * Removes a behaviour to the animal based on the priority.
     *
     * @param priority   the level of priority
     * @param behaviour  the removed behaviour
     */
    public void removeBehaviour(int priority, Behaviour behaviour) {
        this.behaviours.remove(priority,behaviour);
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
     * Applies burn damage to the NonPlayerActor.
     *
     * @param damage the amount of damage to be applied
     */
    @Override
    public void burn(int damage){
        this.hurt(damage);

        display.println(this + " is burned, losing " + damage + " HP.");
    }

    /**
     * Applies bleed damage to this actor, simulating sustained blood loss from weapons like the {@link game.weapon.Axe}.
     * <p>
     * This method is typically invoked once per turn by {@link game.status.BleedingStatus}.
     * It reduces the actor’s hit points and displays a bleeding message.
     * </p>
     *
     * @param damage the amount of bleed damage to apply
     */
    @Override
    public void bleed(int damage){
        this.hurt(damage);

        display.println(this + " is bleeding, losing " + damage + " HP.");
    }

    /**
     * Applies frostbite damage to the wolf, reducing its warmth level.
     *
     * @param damage the amount of warmth reduction
     */
    public void frostbitten(int damage) {
        if (this.hasStatistic(Attribute.WARMTH)) {
            this.modifyAttribute(Attribute.WARMTH,
                    ActorAttributeOperation.DECREASE, damage);
            display.println(this + " is frostbitten, decreasing warmth level " +
                    "by " + damage + "!");
        }
    }

    /**
     * Applies poison damage to the wolf.
     *
     * @param damage the amount of poison damage to apply
     */
    @Override
    public void poissonate(int damage){
        this.hurt(damage);
        display.println(this + " takes " + damage + " poisson damage!");
    }
}
