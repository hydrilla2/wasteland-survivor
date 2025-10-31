package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.statefulCreature.StatefulCreature;

/**
 * GrowState is a state that have its respective effect to the owner
 * It increases the max health of the owner by 5 everytime they reach this state.
 * @author Tan Le Han
 * @version 1.0
 * @since 2025-10-9
 */
public class GrowState extends State{

    /** The increase in maximum health points upon growth. */
    public static final int INCREASE_MAX_HEALTH_POINT = 5;

    /** Probability (in %) to transition into the IceState. */
    private static final double PROB_TO_ICE = 50;

    /** Probability (in %) to transition into the FireState. */
    private static final double PROB_TO_FIRE = 100;


    /**
     * The constructor of the GrowState class.
     * @param stateOwner the Stateful Creature that possess this state
     */
    public GrowState(StatefulCreature stateOwner) {
        super(stateOwner);
    }

    /**
     * Provides the next state to be switched to based on predetermined chances.
     * @return the next state to be switched to(same state if remains)
     */
    @Override
    public void nextState() {
        int roll = randomPercentage();

        if (roll < PROB_TO_ICE) {
            this.stateOwner.switchState(new IceState(this.stateOwner));
            this.deActive();
        } else if (roll < PROB_TO_FIRE) {
            this.stateOwner.switchState(new FireState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Apply the Effect of this GrowState for the stateful creature
     * used when the state has been switched to this(GrowState).
     */
    @Override
    public void applyEffect(GameEntity gameEntity, Location location) {
        Display display = new Display();
        display.println(this.stateOwner + " has grown bigger, " +
                "its health has been fully restored and increased max health by "
                + INCREASE_MAX_HEALTH_POINT);
        this.stateOwner.modifyStatsMaximum(
                BaseAttributes.HEALTH,
                ActorAttributeOperation.INCREASE,
                INCREASE_MAX_HEALTH_POINT
        );
    }
}
