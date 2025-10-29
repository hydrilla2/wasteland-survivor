package game.plant;

import edu.monash.fit2099.engine.positions.Location;
import game.injector.StatusInjector;

/**
 * A plant that heals actors standing on its location.
 *
 * Each tick, if an actor is on the same location, it gains a Healing status
 * that restores health over several turns.
 */
public class HealingTree extends Plant{

    /**
     *The turn will be passed to healing tree
     */
    private final int healingTurn;
    /**
     *The heal point will be passed to healing tree
     */
    private final int healingPoint;

    /** Creates a HealingTree with display character 'H' */
    public HealingTree(int healingTurn,int healingPoint){
        super('H',"Healing Tree");
        this.healingTurn = healingTurn;
        this.healingPoint = healingPoint;
    }

    /**
     * Applies healing to any actor standing on this location.
     *
     * @param location the location of the HealingTree
     */
    @Override
    public void tick(Location location) {
        if (location.containsAnActor()) {
            location.getActor().addStatus(StatusInjector.getHealingStatus(location.getActor(),healingTurn, healingPoint));
        }
    }

    /**
     * define own behaviour
     */
    @Override
    protected void setBehaviour() {

    }
}
