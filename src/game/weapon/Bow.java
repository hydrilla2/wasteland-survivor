package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.AttackAction;

import java.util.List;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Ranged weapon that can attack targets 2-3 tiles away.
 * Deals 5 damage with 25% hit rate.
 * Can attack both adjacent (melee) and distant (ranged) targets.
 *
 * @author Tan Ying Bin
 * @version 3.0
 * @since 2025-09-10
 */
public class Bow extends GameWeaponItem {

    /** Maximum attack range in tiles */
    private static final int RANGE = 3;

    /**
     * Constructs a Bow with predefined stats.
     * 5 damage, 25% hit rate, "shoots" verb.
     */
    public Bow() {
        super("Bow", 'c', 5, "shoots", 25);
    }

    /**
     * Provides ranged attack actions for targets within RANGE tiles.
     * Includes both adjacent (from parent) and distant (2-3 tiles) targets.
     * Bow is unique and must override this method for ranged functionality.
     *
     * @param owner actor holding bow
     * @param map   game map
     * @return list of all attack actions (melee + ranged)
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        // Get adjacent attacks from parent class
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);

        if (here == null) {
            return actions;
        }

        // Get all locations within range
        List<Location> inRange = here.getNearbyLocations(RANGE);

        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target == null || target == owner) {
                continue;
            }

            int dx = Math.abs(loc.x() - here.x());
            int dy = Math.abs(loc.y() - here.y());

            // Skip adjacent tiles (already handled by parent)
            if (dx <= 1 && dy <= 1) {
                continue;
            }

            // Add ranged attack action for 2-3 tiles away
            actions.add(new AttackAction(target, loc.toString(), this));
        }

        return actions;
    }
}