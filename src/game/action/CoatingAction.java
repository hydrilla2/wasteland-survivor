package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Coatable;
import game.interfaces.Coating;

/**
 * An {@link Action} that applies a {@link Coating} to a {@link Coatable} weapon or item.
 * <p>
 * When executed, this action:
 * <ul>
 *   <li>Removes any existing coating from the weapon (disabling its ability).</li>
 *   <li>Adds the new coating's ability to the weapon.</li>
 *   <li>Updates the weapon's current coating reference.</li>
 *   <li>Triggers the coating's {@link Coating#coated(Actor)} effect.</li>
 * </ul>
 * </p>
 *
 * @author Hng Wei En, NG MING JUN
 * @version 1.0
 * @since 2025-10-2
 */
public class CoatingAction extends Action {

    /** The coatable weapon or item to be coated. */
    private final Coatable weapon;

    /** The coating to apply. */
    private final Coating coating;

    /**
     * Constructor
     *
     * @param weapon  the {@link Coatable} item to be coated (e.g., a sword)
     * @param coating the {@link Coating} being applied (e.g., poison, frost, fire)
     */
    public CoatingAction(Coatable weapon, Coating coating){
        this.weapon = weapon;
        this.coating = coating;
    }

    /**
     * Executes the coating action:
     *
     * @param actor the actor performing the coating
     * @param map   the current game map
     * @return a description of the action result
     */
    @Override
    public String execute(Actor actor, GameMap map){

        if (weapon.getCurrentCoating() != null) {
            weapon.removeAbility(weapon.getCurrentCoating().getAbility());
        }

        weapon.addAbility(coating.getAbility());
        weapon.setCurrentCoating(coating);

        coating.coated(actor);

        return actor + " coats " + weapon + " with " + coating.getClass().getSimpleName();
    }

    /**
     * Returns the description of this action for use in menus.
     *
     * @param actor the actor performing the action
     * @return a string describing the coating action
     */
    @Override
    public String menuDescription(Actor actor){
        return actor + " coats " + weapon + " with " + coating.getClass().getSimpleName();
    }
}
