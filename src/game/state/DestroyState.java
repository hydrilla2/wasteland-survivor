package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.Dirt;
import game.statefulCreature.StatefulCreature;

/**
 * A state representing destruction.
 *
 * When active, the creature can destroy ground. It can randomly transition
 * to VerdantState or DrainingState each tick.
 */
public class DestroyState extends State {

    public static final int VERDANT_STATE_PERCENTAGE = 50;
    public static final int DRAINING_STATE_PERCENTAGE = 75;

    /**
     * Constructor.
     *
     * @param stateOwner the creature that owns this state
     */
    public DestroyState(StatefulCreature stateOwner){
        super(stateOwner);
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = randomPercentage();

        if (roll < VERDANT_STATE_PERCENTAGE) {
            this.stateOwner.switchStatus(new VerdantState(this.stateOwner));
            this.deActive();
        } else if (roll < DRAINING_STATE_PERCENTAGE) {
            this.stateOwner.switchStatus(new DrainingState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Applies the effects of this state to the creature.
     */
    public void applyEffect(GameEntity gameEntity, Location location){
        location.setGround(new Dirt());
    }
}
