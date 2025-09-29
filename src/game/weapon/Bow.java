package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.BowAttackAction;

import java.util.List;

public class Bow extends GameWeaponItem {

    private static final int RANGE = 3;

    public Bow() {
        super("Bow", 'c', 5, "shoots", 25);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);
        List<Location> inRange = here.getNearbyLocations(RANGE);
        for (Location loc : inRange) {
            Actor target = loc.getActor();
            if (target != null && target != owner) {
                actions.add(new BowAttackAction(target, "at range", this, RANGE));
            }
        }
        return actions;
    }
}