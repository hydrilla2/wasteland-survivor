package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.items.Item;
import game.animal.Tameable;

/**
 * An action that tries to tame a tameable by using a consumable item.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-11
 */
public class TameAction extends Action {

    /**
     * The tameable that is being targeted
     */
    private final Tameable tameable;

    /**
     * The consumable item for taming the animal
     */
    private final Item fruit;

    /**
     * List of consume actions related to the item
     */
    private ActionList consumeActions;

    /**
     * Direction of the animal relative to the actor
     */
    private String direction;

    /**
     * Constructor
     *
     * @param tameable the animal to tame
     * @param fruit the consumable item for taming the animal
     * @param actions the list of consume actions for the item
     * @param direction the direction of the animal relative to the actor
     */
    public TameAction(Tameable tameable, Item fruit,ActionList actions,String direction) {
        this.tameable = tameable;
        this.fruit = fruit;
        this.consumeActions = actions;
        this.direction = direction;
    }

    /**
     * Executes the tame action.
     * First, the target animal consumes the given item using all actions in {@code consumeActions}.
     * Then, if the animal is still conscious, it attempts to be tamed by the actor.
     *
     * @param actor the actor performs the action
     * @param map the game map contains the actor and animal
     * @return a string describes the consumption results and the taming outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        Actor animal = (Actor) tameable;
        actor.removeItemFromInventory(fruit);
        animal.addItemToInventory(fruit);
        for (Action action : consumeActions) {
            result.append(action.execute(animal, map)).append("\n");
        }

        if(!animal.isConscious()){
            return result.toString();
        }

        result.append(tameable.tameBy(actor)).append("\n");
        return result.toString();
    }

    /**
     * Returns a description of the action
     *
     * @param actor the actor performs the action
     * @return a string describing which actor wants to tame which animal by using which item and direction
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " wants to tame " + tameable + " at " + direction + " with " + fruit;
    }
}

