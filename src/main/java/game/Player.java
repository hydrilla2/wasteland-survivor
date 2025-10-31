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
import game.interfaces.Frostable;
import game.interfaces.Poissonable;
import game.weapon.BareFist;
import game.action.LightCampfireAction;
import game.status.SurvivalAttritionStatus;

/**
 * Class representing the Player.
 * @author Adrian Kristanto
 * @modified Tan Ying Bin, Tan Le Han
 * @version 1.0
 * @since 2025-09-08
 */
public class Player extends Actor implements Flammable, Bleedable, Frostable,
        Poissonable {
    /**
     * The min value of the health of player
     */
    public static final int MIN_HEALTH = 0;
    /**
     * The min value of the hydration of player
     */
    public static final int MIN_HYDRATION = 0;
    /**
     * The min value of the warmth of player
     */
    public static final int MIN_WARMTH = 0;
    /**
     * Display instance used to output spawn messages to the console.
     */
    protected final Display display = new Display();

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
        this.addNewStatistic(Attribute.HYDRATION,new BaseActorAttribute(100));
        this.addNewStatistic(Attribute.WARMTH,new BaseActorAttribute(100));

        // Add automatic survival decay and campfire warmth logic
        this.addStatus(new SurvivalAttritionStatus(this));
    }

    /**
     * Select and return an action to perform on the current turn.
     * Each turn:
     * <ul>
     *   <li>Continues the last action if applicable.</li>
     *   <li>Handles unconscious state if one of hydration or warmth reaches zero.</li>
     *   <li>Displays the player's current information.</li>
     *   <li>Returns a chosen action via {@link Menu}.</li>
     * </ul>
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // ADD CAMPFIRE ACTION DURING DAYTIME
        if (!game.time.TimeManager.getInstance().isNight()) {
                actions.add(new LightCampfireAction());
        }

        Menu menu = new Menu(actions);

        // Removed manual hydration/warmth drain — handled by SurvivalAttritionStatus
        /*
        this.modifyAttribute(Attribute.HYDRATION, ActorAttributeOperation.DECREASE,1);
        int warmthDrain = game.time.TimeManager.getInstance().isNight() ? 2 : 1;
        this.modifyAttribute(Attribute.WARMTH, ActorAttributeOperation.DECREASE, warmthDrain);
        */

        if (!this.isConscious()){
            this.unconscious(map);
            return ActionInjector.getDoNothingAction();
        }
        display.print(this.showInformation());
        return menu.showMenu(this, display);
    }

    /**
     * Concetenate the information of player
     *
     * @return A string value about the information of player
     */
    public String showInformation(){
        String result = game.time.DayNightDisplay.getTimeDisplay() + " " + this + "\n";
        result += "Hydration: " + this.getAttribute(Attribute.HYDRATION)+ "\n";
        result += "Warmth: " + this.getAttribute(Attribute.WARMTH)+ "\n";
        return result;
    }

    /**
     * Determines whether the player is conscious.
     * The player conscious if:
     * BaseAttributes.HEALTH > MIN_HEALTH
     * Attribute.HYDRATION > MIN_HYDRATION
     * Attribute.WARMTH > MIN_WARMTH
     *
     * @return true if the player is conscious, false otherwise
     */
    @Override
    public boolean isConscious() {
        return this.getAttribute(BaseAttributes.HEALTH) > MIN_HEALTH
                && this.getAttribute(Attribute.HYDRATION) > MIN_HYDRATION
                && this.getAttribute(Attribute.WARMTH) > MIN_WARMTH;
    }

    /**
     * Applies burn damage to the NonPlayerActor.
     *
     * @param damage the amount of damage to be applied
     */
    @Override
    public void burn(int damage){
        this.hurt(damage);
        display.println(this + " is burned, losing " + damage + " HP.");
    }

    /**
     * Applies bleed damage to this actor, simulating sustained blood loss from weapons like the {@link game.weapon.Axe}.
     * <p>
     * This method is typically invoked once per turn by {@link game.status.BleedingStatus}.
     * It reduces the actor's hit points and displays a bleeding message.
     * </p>
     *
     * @param damage the amount of bleed damage to apply
     */
    @Override
    public void bleed(int damage){
        this.hurt(damage);
        display.println(this + " is bleeding, losing " + damage + " HP.");
    }

    /**
     * Applies frostbite damage to the wolf, reducing its warmth level.
     *
     * @param damage the amount of warmth reduction
     */
    public void frostbitten(int damage) {
        this.modifyAttribute(Attribute.WARMTH,
                ActorAttributeOperation.DECREASE,damage);
        display.println(this + " is frostbitten, decreasing warmth level " +
                "by " + damage + "!");
    }

    /**
     * Applies poison damage to the wolf.
     *
     * @param damage the amount of poison damage to apply
     */
    @Override
    public void poissonate(int damage){
        this.hurt(damage);
        display.println(this + " takes " + damage + " poisson damage!");
    }
}