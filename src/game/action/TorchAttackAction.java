package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.ground.Fire;
import game.interfaces.Flammable;
import game.status.BurningStatus;
import game.weapon.GameWeaponItem;

import java.util.Random;

public class TorchAttackAction extends Action {

    private final Actor target;
    private final String direction;
    private final Weapon weapon;
    private final Random rand = new Random();
    private static final int TARGET_BURN_DURATION = 7;
    private static final int TARGET_BURN_DAMAGE = 3;

    public TorchAttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        GameWeaponItem gameWeapon = (GameWeaponItem) weapon;
        if (!(rand.nextInt(100) <= gameWeapon.chanceToHit())) {
            return actor + " attacks " + target + " with " + weapon + " but misses";
        }

        int damage = gameWeapon.damage();
        target.hurt(damage);
        String result = actor + " attacks " + target + " with " + weapon + " for " + damage + " damage";

        if (target instanceof Flammable flammable) {
            target.addStatus(new BurningStatus(TARGET_BURN_DAMAGE, TARGET_BURN_DURATION));
            result += "\n" + target + " is burning! (3 damage per turn for 7 turns)";
        }

        Location here = map.locationOf(actor);
        for (Exit e : here.getExits()) {
            Location adj = e.getDestination();
            if (!(adj.getGround() instanceof Fire)) {
                adj.setGround(new Fire());
            }
        }
        result += "\nFire ignites around " + actor + "!";

        if (!target.isConscious()) {
            result += "\n" + target + " falls unconscious!";
            map.removeActor(target);
        }

        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " with Torch";
    }
}