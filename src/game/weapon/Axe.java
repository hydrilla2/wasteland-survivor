package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.status.BleedingStatus;

import java.util.Random;

/** Axe: 15 dmg, 75% hit, 50% chance to inflict Bleeding (10 dmg/turn, 2 turns). */
public class Axe extends GameWeaponItem {

    private static final int BLEEDING_CHANCE = 50;

    public Axe() {
        super("Axe", 'p', 15, "chops", 75);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        if (result.contains("misses")) return result;

        if (new Random().nextInt(100) < BLEEDING_CHANCE) {
            target.addStatus(new BleedingStatus());
            result += " It causes bleeding!";
        }
        return result;
    }
}
