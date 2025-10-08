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

    /** Prototype Fire instance used to ignite surroundings. */
    private final Fire prototypeFire;


    /**
     * Constructor for the igniteSurroundingAction class.
     * @param prototypeFire to have the instance of this type of fire ignited
     */
    public IgniteSurroundingAction(Fire prototypeFire) {
        this.prototypeFire = prototypeFire;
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
            nearbyLocation.setGround(prototypeFire.copy());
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