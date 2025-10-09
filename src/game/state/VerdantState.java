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
 */
public class VerdantState extends State{

    /** Ability that allows the creature to be attacked by others. */
    private final Abilities canBeAttacked = AbilityInjector.getCanBeAttacked();

    /** Ability that allows the creature to attack other actors. */
    private final Abilities canAttack = AbilityInjector.getCanAttack();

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
     * Removes the effects of this state from the creature.
     */
    public void removeEffect(){
        this.stateOwner.enableAbility(canBeAttacked);
        this.stateOwner.enableAbility(canAttack);
    }

    /**
     * Applies the effects of this state to the creature.
     */
    @Override
    public void applyEffect(GameEntity gameEntity, Location location){
        this.stateOwner.disableAbility(canBeAttacked);
        this.stateOwner.disableAbility(canAttack);
        Ground oldGround =  location.getGround();
        Ground newGround = new HealingTree(3,10);
        Display display = new Display();
        display.println(this.stateOwner + " plants " + oldGround + " to " + newGround);
        location.setGround(newGround);
    }
}
