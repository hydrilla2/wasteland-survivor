package game.state;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.ability.Abilities;
import game.injector.AbilityInjector;
import game.plant.HealingTree;
import game.statefulCreature.StatefulCreature;

/**
 * A state representing a verdant, healthy environment.
 *
 * When active, the creature can plant HealingTrees. It can randomly transition
 * to DestroyState or DrainingState each tick.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-8
 */
public class VerdantState extends State{

    /** The healing turn from VerdantState for the Healing Tree. */
    public static final int HEALING_TURN = 3;

    /** The healing point from VerdantState for the Healing Tree. */
    public static final int HEALING_POINT = 10;

    /** The probability (in %) to transition from VerdantState to DestroyState. */
    public static final int DESTROY_STATE_PERCENTAGE = 25;

    /** The probability (in %) to transition from VerdantState to DrainingState. */
    public static final int DRAINING_STATE_PERCENTAGE = 50;

    /**
     * Constructor.
     *
     * @param stateOwner the creature that owns this state
     */
    public VerdantState(StatefulCreature stateOwner){
        super(stateOwner);
    }

    /**
     * Changes the next state based on a random percentage.
     */
    public void nextState(){
        int roll = this.randomPercentage();

        if (roll < DESTROY_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DestroyState(this.stateOwner));
            this.deActive();
        } else if (roll < DRAINING_STATE_PERCENTAGE) {
            this.stateOwner.switchState(new DrainingState(this.stateOwner));
            this.deActive();
        }
    }

    /**
     * Applies the effects of this state to the creature.
     */
    @Override
    public void applyEffect(GameEntity gameEntity, Location location){
        Ground oldGround =  location.getGround();
        Ground newGround = new HealingTree(HEALING_TURN,HEALING_POINT);
        Display display = new Display();
        display.println(this.stateOwner + " plants " + oldGround + " to " + newGround);
        location.setGround(newGround);
    }
}
