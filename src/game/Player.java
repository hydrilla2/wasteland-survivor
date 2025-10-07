package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.ActionInjector;
import game.interfaces.Bleedable;
import game.interfaces.Flammable;
import game.weapon.BareFist;

/**
 * Class representing the Player.
 *
 * @author Adrian Kristanto
 * @modified Tan Ying Bin, Tan Le Han
 * @version 2.0
 * @since 2025-09-08
 */
public class Player extends Actor implements Flammable, Bleedable {

    public static final int MIN_HEALTH = 0;
    public static final int MIN_HYDRATION = 0;
    public static final int MIN_WARMTH = 0;

    /**
     * Constructor.
     * The player starts with:
     * <ul>
     *   <li>BareFist is an intrinsic weapon.</li>
     *   <li>Hydration attribute which is 20.</li>
     *   <li>Warmth attribute which is 30.</li>
     *   <li>A Bedroll and Bottle in the inventory.</li>
     *   <li>Has Ability to Attack</li>
     *   <li>Has Ability to be Attacked</li>
     *   <li>Has Ability to Tame</li>
     * </ul>
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new BareFist());
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getCanTame());
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(20));
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(30));
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        Menu menu = new Menu(actions);
        this.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.DECREASE, 1);
        this.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.DECREASE, 1);

        if (!this.isConscious()) {
            this.unconscious(map);
            return ActionInjector.getDoNothingAction();
        }

        display.print(this.showInformation());
        return menu.showMenu(this, display);
    }

    public String showInformation() {
        String result = this + "\n";
        result += "Hydration: " + this.getAttribute(Attribute.HYDRATION) + "\n";
        result += "Warmth: " + this.getAttribute(Attribute.WARMTH) + "\n";
        return result;
    }

    @Override
    public boolean isConscious() {
        return this.getAttribute(BaseAttributes.HEALTH) > MIN_HEALTH
                && this.getAttribute(Attribute.HYDRATION) > MIN_HYDRATION
                && this.getAttribute(Attribute.WARMTH) > MIN_WARMTH;
    }

    /**
     * Applies burn damage to the Player.
     *
     * @param damage the amount of damage to be applied
     */
    @Override
    public void burn(int damage) {
        this.hurt(damage);
        Display display = new Display();
        display.println(this + " is burned, losing " + damage + " HP.");
    }

    /**
     * Applies bleed damage to the Player.
     *
     * @param damage the amount of damage to be applied
     */
    @Override
    public void bleed(int damage) {
        this.hurt(damage);
        Display display = new Display();
        display.println(this + " is bleeding, losing " + damage + " HP.");
    }
}