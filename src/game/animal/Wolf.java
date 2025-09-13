package game.animal;

import game.ability.Abilities;
import game.behaviour.AttackBehaviour;
import game.behaviour.WanderBehaviour;
import game.status.Status;
import game.weapon.Bite;

/**
 * A wolf attacks players, and hostile to the player, and can wander.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Wolf extends Animal {

    /**
     * Creates a Wolf with default HP and attack and wander behaviours and hostile to the player with bite intrinsic weapon.
     */
    public Wolf() {
        super("Wolf", 'e', 100);
        this.enableAbility(Abilities.CAN_ATTACK);
        this.enableAbility(Abilities.CAN_BE_ATTACKED);
        this.enableAbility(Status.HOSTILE_TO_PLAYER);
        this.setIntrinsicWeapon(new Bite());
        this.addBehaviour(1, new AttackBehaviour());
        this.addBehaviour(2, new WanderBehaviour());
    }
}
