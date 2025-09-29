package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.weapon.GameWeaponItem;
import java.util.Random;

public class BowAttackAction extends Action {

    private final Actor target;
    private final String direction;
    private final Weapon weapon;
    private final int range;
    private final Random rand = new Random();

    public BowAttackAction(Actor target, String direction, Weapon weapon, int range) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
        this.range = range;
    }

    public BowAttackAction(Actor target, String direction, Weapon weapon) {
        this(target, direction, weapon, 3);
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        GameWeaponItem bow = (GameWeaponItem) weapon;

        if (!(rand.nextInt(100) <= bow.chanceToHit())) {
            return actor + " shoots but misses " + target;
        }

        target.hurt(bow.damage());
        String result = actor + " shoots " + target + " with " + weapon + " for " + bow.damage() + " damage";

        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Shoot Bow at " + target + " (range " + range + ")";
    }
}