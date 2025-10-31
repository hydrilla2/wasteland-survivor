package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Allowing Actor (a tamed animal) to collect the items that can be eaten at that location
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-12
 */
public class CollectAction extends Action {

    /**
     * The list of actions to execute.
     */
    private final ActionList actions;

    /**
     * Constructor.
     *
     * @param actions the list of actions that will be executed
     */
    public CollectAction(ActionList actions) {
        this.actions = actions;
    }

    /**
     * Executes all actions in this action list accordingly.
     *
     * @param actor the actor performs the action
     * @param map   the game map where the action is performed
     * @return a outcome of all executed actions
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        for (Action action : actions) {
            result.append(action.execute(actor, map)).append("\n");
        }

        return result.toString();
    }

    /**
     * Describes this action in the menu.
     *
     * @param actor the actor performs the action
     * @return a string describes this action
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Collect all fruits at this location";
    }
}
