package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.injector.ActionInjector;
import game.interfaces.Teleportable;

import java.util.concurrent.ThreadLocalRandom;


/**
 * An action that tries to teleport an actor to a location,
 * also keep track if the action malfunctioned or not
 *
 * @author Tan Le Han
 * Modified by:
 * Tan Ying Bin
 */
public class TeleportAction extends Action {
    private final Teleportable teleportable;
    private final Location source;
    private final Location destination;
    private final boolean malfunction;

    /**
     * Constructor for the TeleportAction
     * @param teleportable the class that can be used to teleport
     * @param source the source of teleportation
     * @param destination the destination of teleportation
     * @param malfunctionChance the Chance of malfunction
     */
    public TeleportAction(Teleportable teleportable,Location source, Location destination, double malfunctionChance) {
        this.teleportable = teleportable;
        this.source = source;
        this.destination = destination;
        this.malfunction = Math.random() < malfunctionChance;
    }

    /**
     * Executes the teleport action
     *
     *
     * @param actor the actor performs the action
     * @param map the game map contains the actor.
     * @return a string describes the teleportation outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        
        if (!malfunction) {
            String result = ActionInjector.getMoveActorAction(
                            destination, "by teleportation").
                    execute(actor, destination.map());
            return result + "\n" +
                    teleportable.teleportBy(actor, source, destination);
        }
        else{
            return malfunction(actor, map);
        }
    }

    /**
     * Given the action will do by actor after using teleport
     *
     *
     * @param actor the actor performs the action
     * @param map the game map contains the actor.
     * @return a string describes the teleportation outcome which is success or not
     */
    private String malfunction(Actor actor, GameMap map) {
        String result = teleportable + " has malfunctioned! Teleporting "
                + actor + " to random location...";

        NumberRange width = map.getXRange();
        NumberRange height = map.getYRange();
        int locationByX = ThreadLocalRandom.current().nextInt(width.min(),
                    width.max() + 1);
        int locationByY = ThreadLocalRandom.current().nextInt(height.min(),
                height.max() + 1);

        Location malfunctionDestination = map.at(locationByX,locationByY);

        if (!malfunctionDestination.canActorEnter(actor)) {
            return result + ("\n" +
                    actor + " can't teleport to " + malfunctionDestination
                    + " as it is blocked by something!");
        }

        else{
            result += ("\n" + ActionInjector.getMoveActorAction(
                            malfunctionDestination, "by teleportation").
                    execute(actor, malfunctionDestination.map()));
            return result + ("\n" +
                    teleportable.teleportBy(actor, source, malfunctionDestination));
        }
    }

    /**
     * Returns a description of the action
     *
     * @param actor the actor performs the action
     * @return a string describing what location they can teleport to
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + destination + " using " + teleportable;
    }
    
}
