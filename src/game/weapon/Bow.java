package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.AttackAction;

import java.util.List;

/** Bow: 5 dmg, 25% hit; melee via parent + ranged up to Manhattan distance 3. */
public class Bow extends GameWeaponItem {

    private static final int RANGE = 3;

    public Bow() {
        super("Bow", 'c', 5, "shoots", 25);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map); // melee (adjacent)
        Location here = map.locationOf(owner);
        if (here == null) return actions;

        List<Location> inRange = here.getNearbyLocations(RANGE);
        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target == null || target == owner) continue;

            int dx = Math.abs(loc.x() - here.x());
            int dy = Math.abs(loc.y() - here.y());
            int manhattan = dx + dy;

            // Add ranged options for distance 2..3 (skip adjacent which parent already added)
            if (manhattan > 1 && manhattan <= RANGE) {
                actions.add(new AttackAction(target, loc.toString(), this));
            }
        }
        return actions;
    }
}
