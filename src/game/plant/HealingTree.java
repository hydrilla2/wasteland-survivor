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

    public static final int HEALING_TURN = 3;
    public static final int HEALING_POINT = 10;

    /** Creates a HealingTree with display character 'H' */
    public HealingTree(){
        super('H',"Healing Tree");
    }

    /**
     * Applies healing to any actor standing on this location.
     *
     * @param location the location of the HealingTree
     */
    @Override
    public void tick(Location location) {
        if (location.containsAnActor()) {
            location.getActor().addStatus(StatusInjector.getHealingStatus(location.getActor(),HEALING_TURN,HEALING_POINT));
        }
    }
}
