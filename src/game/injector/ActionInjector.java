package game.injector;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.action.*;
import game.animal.Tameable;
import game.ground.Fire;
import game.interfaces.*;

/**
 * Provides commonly used Actions via static factory methods.
 *
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-12
 */
public final class ActionInjector {

    /**
     * Private constructor to prevent instantiation.
     */
    private ActionInjector() {

    }

    /**
     * Creates an attack Action targeting the given actor in the specified direction,
     * using the attacker's intrinsic weapon.
     *
     * @param target     the actor being attacked
     * @param direction  the direction of the attack
     * @return a new Action that performs the attack
     */
    public static Action getAttackAction(Actor target, String direction) {
        return new edu.monash.fit2099.engine.actions.Action() {
            @Override
            public String execute(Actor actor, edu.monash.fit2099.engine.positions.GameMap map) {
                edu.monash.fit2099.engine.weapons.Weapon weapon = actor.getIntrinsicWeapon();
                String result = weapon.attack(actor, target, map);
                if (!target.isConscious()) {
                    result += "\n" + target.unconscious(actor, map);
                }
                return result;
            }

            @Override
            public String menuDescription(Actor actor) {
                return actor + " attacks " + target + " at " + direction + " with Intrinsic Weapon";
            }
        };
    }

    /**
     * Creates an attack Action targeting the given actor in the specified direction,
     * using the provided weapon.
     *
     * @param target     the actor being attacked
     * @param direction  the direction of the attack
     * @param weapon     the weapon to use for the attack
     * @return a new Action that performs the attack with the specified weapon
     */
    public static Action getAttackAction(Actor target, String direction, edu.monash.fit2099.engine.weapons.Weapon weapon) {
        return new edu.monash.fit2099.engine.actions.Action() {
            @Override
            public String execute(Actor actor, edu.monash.fit2099.engine.positions.GameMap map) {
                String result = weapon.attack(actor, target, map);
                if (!target.isConscious()) {
                    result += "\n" + target.unconscious(actor, map);
                }
                return result;
            }

            @Override
            public String menuDescription(Actor actor) {
                return actor + " attacks " + target + " at " + direction + " with " + weapon;
            }
        };
    }

    public static Action getCoatingAction(Coatable weapon, Coating coating) {
        return new CoatingAction(weapon, coating);
    }
    /**
     * Creates a ConsumeAction for consuming a given Consumable.
     *
     * @param consumable the item that can be consumed
     * @return a new ConsumeAction
     */
    public static Action getConsumeAction(Consumable consumable) {
        return new ConsumeAction(consumable);
    }

    /**
     * Creates a CollectAction from a list of possible sub-actions.
     *
     * @param actions the list of actions that can be collected
     * @return a new CollectAction
     */
    public static Action getCollectAction(ActionList actions) {
        return new CollectAction(actions);
    }

    /**
     * Creates a DeliverAction for transferring items from a tamed animal to its owner.
     *
     * @param tamedAnimal the animal delivers items
     * @param owner       the actor receives items
     * @return a new DeliverAction
     */
    public static Action getDeliverAction(Actor tamedAnimal, Actor owner) {
        return new DeliverAction(tamedAnimal, owner);
    }

    /**
     * Creates a DoNothingAction, when no other actions are available.
     *
     * @return a new DoNothingAction
     */
    public static Action getDoNothingAction() {
        return new DoNothingAction();
    }

    /**
     * Creates a MoveActorAction for moving to a specific location.
     *
     * @param moveToLocation the destination location
     * @param direction      the direction of the movement
     * @return a new MoveActorAction
     */
    public static Action getMoveActorAction(Location moveToLocation, String direction) {
        return new MoveActorAction(moveToLocation,direction);
    }

    /**
     * Creates a PickUpAction for picking up an item from the ground.
     *
     * @param item the item to pick up
     * @return a new PickUpAction
     */
    public static Action getPickUpAction(Item item) {
        return new PickUpAction(item);
    }

    /**
     * Creates a SleepAction for actors that can sleep.
     *
     * @param sleepable the object provides sleep behaviour
     * @return a new SleepAction
     */
    public static Action getSleepAction(Sleepable sleepable) {
        return new SleepAction(sleepable);
    }

    /**
     * Creates a TameAction for taming a Tameable animal using a given item.
     *
     * @param tameable       the animal to tame
     * @param item           the item used for taming
     * @param consumeActions the list of consume actions available for the item
     * @param direction      the direction of the tame attempt
     * @return a new {@link TameAction}
     */
    public static Action getTameAction(Tameable tameable, Item item,
                                       ActionList consumeActions, String direction) {
        return new TameAction(tameable, item, consumeActions, direction);
    }

    /**
     * Creates a TeleportAction for actors to teleport to a given location
     *
     * @param teleportable   the class that can be used to teleport
     * @param source         the location where it will teleport from
     * @param destination    the location where it will teleport to
     * @return a new {@link TeleportAction}
     */
    public static Action getTeleportAction(Teleportable teleportable, Location source, Location destination, double malfunctionChance) {
        return new TeleportAction(teleportable, source, destination, malfunctionChance);
    }

    /**
     * Creates an IgniteSurroundingAction for actors to teleport to ignite their surroundings
     * @param prototypeFire the fire to be ignited
     * @return a new igniteSurroundingAction
     */
    public static Action getIgniteSurroundingAction(Fire prototypeFire) {
        return new IgniteSurroundingAction(prototypeFire);}

    /**
     * Creates an action to absorb health from a target.
     *
     * @param target the actor to absorb health from
     * @param absorbHealthPoint amount of health to absorb
     * @param direction the direction of the target relative to the actor
     * @return a new AbsorbHealthAction
     */
    public static Action getAbsorbHealthAction(Actor target, int absorbHealthPoint, String direction){
        return new AbsorbHealthAction(target,absorbHealthPoint,direction);
    }

    /**
     * Creates an action to change the ground at a location.
     *
     * @param originalGround the current ground
     * @param newGround the new ground to set
     * @param action description of the action
     * @return a new CreateGroundAction
     */
    public static Action getCreateGroundAction(Ground originalGround, Ground newGround, String action){
        return new CreateGroundAction(originalGround,newGround,action);
    }
}
