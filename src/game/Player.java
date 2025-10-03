package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
import game.interfaces.Flammable;
import game.item.Bedroll;
import game.item.Bottle;
import game.weapon.BareFist;

/**
 * Class representing the Player (Explorer controlled by user input).
 *
 * Player starts with BareFist intrinsic weapon, Bedroll, and Bottle.
 * Tracks health, hydration, and warmth, and can attack, be attacked, tame animals,
 * and interact with items.
 */
public class Player extends Actor implements Flammable {

    /** Minimum health before unconscious */
    public static final int MIN_HEALTH = 0;
    /** Minimum hydration before unconscious */
    public static final int MIN_HYDRATION = 0;
    /** Minimum warmth before unconscious */
    public static final int MIN_WARMTH = 0;

    /**
     * Constructor.
     *
     * @param name        player name
     * @param displayChar map glyph
     * @param hitPoints   starting HP
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);

        // Intrinsic weapon
        this.setIntrinsicWeapon(new BareFist());

        // Abilities
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getCanBeEaten());
        this.enableAbility(AbilityInjector.getCanTame());

        // Survival attributes
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(20));
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(30));

        // Starter items
        this.addItemToInventory(new Bedroll());
        this.addItemToInventory(new Bottle());
    }

    /**
     * Each turn:
     * <ul>
     *   <li>continues last multi-turn action if any,</li>
     *   <li>decreases hydration & warmth by 1,</li>
     *   <li>falls unconscious if any survival stat hits minimum,</li>
     *   <li>otherwise shows a menu of available actions.</li>
     * </ul>
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        // Continue multi-turn actions
        if (lastAction.getNextAction() != null) {
            return lastAction.getNextAction();
        }

        // Survival drain
        this.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.DECREASE, 1);
        this.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.DECREASE, 1);

        // Handle unconsciousness
        if (!this.isConscious()) {
            this.unconscious(map);
            return ActionInjector.getDoNothingAction();
        }

        // Show status and choose from menu
        display.print(this.showInformation());
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Ensure the player can attack adjacent actors even when unarmed.
     * Weapon items add their own AttackActions via GameWeaponItem; here we add
     * the intrinsic-weapon attack so you always see an attack option.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (this.hasAbility(AbilityInjector.getCanAttack())
                && otherActor.hasAbility(AbilityInjector.getCanBeAttacked())) {
            actions.add(ActionInjector.getAttackAction(otherActor, direction, this.getIntrinsicWeapon()));
        }
        return actions;
    }

    /** Show HP + survival stats for the HUD. */
    public String showInformation() {
        return this + "\n"
                + "Hydration: " + this.getAttribute(Attribute.HYDRATION) + "\n"
                + "Warmth: " + this.getAttribute(Attribute.WARMTH) + "\n";
    }

    /** Player is conscious only if health, hydration, and warmth are above minimum. */
    @Override
    public boolean isConscious() {
        return this.getAttribute(BaseAttributes.HEALTH) > MIN_HEALTH
                && this.getAttribute(Attribute.HYDRATION) > MIN_HYDRATION
                && this.getAttribute(Attribute.WARMTH) > MIN_WARMTH;
    }

    /** Applies burn damage to the Player. */
    @Override
    public void burn(int damage) {
        this.hurt(damage);
    }
}
