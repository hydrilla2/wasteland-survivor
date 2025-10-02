package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.status.BleedingStatus;

import java.util.Random;

public class Axe extends GameWeaponItem {

    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        Location here = map.locationOf(owner);
        for (Exit exit : here.getExits()) {
            Actor target = exit.getDestination().getActor();
            if (target != null && target != owner) {
                actions.add(new game.action.AttackAction(target, exit.getName(), this));
            }
        }
        return actions;
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        // Check if attack misses (cleaner logic without double negative)
        if (rand.nextInt(100) >= chanceToHit()) {
            return attacker + " misses " + target + " with " + this;
        }

        int damage = damage();
        target.hurt(damage);

        // 50% chance to cause bleeding
        if (rand.nextInt(100) < 50) {
            target.addStatus(new BleedingStatus());
            return String.format("%s %s %s for %d damage and causes bleeding!", attacker, verb(), target, damage);
        }

        return String.format("%s %s %s for %d damage with %s", attacker, verb(), target, damage, this);
    }
}