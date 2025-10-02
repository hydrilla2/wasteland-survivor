package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.AttackAction;

import java.util.List;

/**
 * A ranged weapon that allows the wielder to attack actors within a fixed radius.
 * <p>
 * Characteristics:
 * <ul>
 *   <li>Targets actors up to a limited range away</li>
 *   <li>Resolves shots using the generic AttackAction with this weapon</li>
 *   <li>Trades safety (range) for lower base damage and hit chance</li>
 * </ul>
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 1.0
 */
public class Bow extends GameWeaponItem {

    private static final int RANGE = 3;

    public Bow() {
        super("Bow", 'c', 5, "shoots", 25);
    }

    /**
     * Provides ranged attack actions for any valid targets within the bow's effective range.
     * Avoids adding duplicate actions for adjacent targets already handled by melee logic.
     *
     * @param owner the actor currently holding the bow
     * @param map   the map used to compute range and discover targets
     * @return a list of actions enabling ranged attacks against targets in range
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);
        List<Location> inRange = here.getNearbyLocations(RANGE);

        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target == null || target == owner) {
                continue;
            }
            int dx = Math.abs(loc.x() - here.x());
            int dy = Math.abs(loc.y() - here.y());

            // Skip adjacent tiles (including diagonals) to avoid duplicating melee AttackAction from the base class.
            if (dx <= 1 && dy <= 1) {
                continue;
            }

            actions.add(new AttackAction(target, "at range", this));
        }
        return actions;
    }
}