package game.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;

/**
 * Behaviour that allows an actor to create a specific type of ground
 * at its current location if it has the required ability.
 */
public class CreateGroundBehaviour implements Behaviour {
    private Ground ground;
    private String action;

    /**
     * Creates a CreateGroundBehaviour.
     *
     * @param ground the ground type to create
     * @param action the action description
     */
    public CreateGroundBehaviour(Ground ground,String action){
        this.ground = ground;
        this.action = action;
    }

    /**
     * Generates a CreateGroundAction if the actor has the ability.
     *
     * @param actor the actor performing the behaviour
     * @param map the game map
     * @return the action to create ground, or null if not possible
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Ground groundHere = map.locationOf(actor).getGround();
        if (actor.hasAbility(AbilityInjector.getCreateGround())){
            return ActionInjector.getCreateGroundAction(groundHere,ground,action);
        }
        return null;
    }
}
