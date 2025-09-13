package game.animal;

import game.ability.Abilities;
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
        super("Deer", 'd', 50);
        this.enableAbility(Abilities.CAN_BE_ATTACKED);
        this.addBehaviour(1, new WanderBehaviour());
    }
}
