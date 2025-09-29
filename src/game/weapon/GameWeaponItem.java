package game.weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

public abstract class GameWeaponItem extends Item implements Weapon {

    private final int damage;
    private final String verb;
    private final int hitRate;

    public GameWeaponItem(String name, char displayChar, int damage, String verb, int hitRate) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
    }

    @Override
    public ActionList allowableActions(Location location) {
        ActionList list = super.allowableActions(location);
        // Provide an explicit pick up action when the actor stands on this item
        list.add(game.injector.ActionInjector.getPickUpAction(this));
        return list;
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        return super.allowableActions(owner, map);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        java.util.Random rand = new java.util.Random();
        if (rand.nextInt(100) >= this.hitRate) {
            return attacker + " misses " + target + " with " + this;
        }
        target.hurt(this.damage);
        return String.format("%s %s %s for %d damage", attacker, this.verb, target, this.damage);
    }

    public int damage() { return this.damage; }
    public String verb() { return this.verb; }
    public int chanceToHit() { return this.hitRate; }
}
