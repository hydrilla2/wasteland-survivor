package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import game.ability.Abilities;
import game.behaviour.CollectBehaviour;
import game.behaviour.FollowBehaviour;
import game.behaviour.WanderBehaviour;

/**
 * A deer can be attacked and wanders around.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Deer extends Animal {

    /**
     * Creates a Deer with default HP and wandering behaviour.
     */
    public Deer() {
        super("Deer", 'd', 50,0.8);
        this.enableAbility(Abilities.CAN_BE_ATTACKED);
        this.addBehaviour(1, new WanderBehaviour());
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Deer can collect,follow and wander
     *
     * @param tamer the actor that tame the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, new CollectBehaviour());
        this.addBehaviour(2, new FollowBehaviour(tamer));
        this.addBehaviour(3, new WanderBehaviour());
    }
}
