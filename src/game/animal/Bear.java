package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import game.ability.Abilities;
import game.behaviour.*;
import game.status.Status;
import game.weapon.Claw;

/**
 * A Bear attacks players, and hostile to the player, and can wander.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Bear extends Animal{

    /**
     * Creates a Bear with default HP and attack and wander behaviours and hostile to the player with bite intrinsic weapon.
     */
    public Bear() {
        super("Bear",'B',200,0.4);
        this.enableAbility(Abilities.CAN_ATTACK);
        this.enableAbility(Abilities.CAN_BE_ATTACKED);
        this.enableAbility(Status.HOSTILE_TO_PLAYER);
        this.setIntrinsicWeapon(new Claw());
        this.addBehaviour(1,new AttackBehaviour());
        this.addBehaviour(2,new WanderBehaviour());
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Bear can guard,collect,follow and wander
     *
     * @param tamer the actor that tame the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, new GuardBehaviour());
        this.addBehaviour(2, new CollectBehaviour());
        this.addBehaviour(3, new FollowBehaviour(tamer));
        this.addBehaviour(4, new WanderBehaviour());
    }
}
