package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Fire;

import java.util.List;

/**
 * Allowing Actor to ignite the surroundings on Fire
 *
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-10-02
 */
public class IgniteSurroundingAction extends Action {

    /** Number of turns the ignited fire exits on the map. */
    private final int fireExistTurn;

    /** The damage value of ignited fire. */
    private final int fireBurningDamage;

    /** The damage per turn while burning. */
    private final int fireBurningTurn;


    public IgniteSurroundingAction(int fireExistTurn, int fireBurningDamage, int fireBurningTurn) {
        this.fireExistTurn = fireExistTurn;
        this.fireBurningDamage = fireBurningDamage;
        this.fireBurningTurn = fireBurningTurn;
    }

    /**
     * Perform the Action that can ignite the surrounding.
     *
     * @param actor The actor performing the ignite action.
     * @param map   The map the actor is on.
     * @return a description the ignite action (the result of igniting) that can be displayed to the user.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        List<Location> nearby = map.locationOf(actor).getNearbyLocations(1);
        for (Location nearbyLocation: nearby) {
            //can print strings of fire being added if needed
            nearbyLocation.setGround(new Fire(fireExistTurn, fireBurningDamage, fireBurningTurn));
        }
        return actor + " ignited their surroundings on fire.";
    }

    /**
     * Describe the ignite action will be performed when it's chosen in the menu.
     *
     * @param actor The actor performing the ignite action.
     * @return the description of ignite action to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " wants to ignite the surroundings";
    }
}