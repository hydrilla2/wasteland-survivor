package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.item.ItemFactory;
import game.item.ItemType;
import game.weapon.Claw;

/**
 * A Bear attacks players, and hostile to the player, and can wander.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Bear extends Animal {

    /* type of item to be produced when a bear is spawned*/
    private final ItemType itemType = ItemType.YEW_BERRY;

    private final double PROBABILITY_SPAWN = 0.5;
    /**
     * Creates a Bear with default HP and attack and wander behaviours and hostile
     * to the player with bite intrinsic weapon.
     */
    public Bear() {
        super("Bear", 'B',200, 0.4);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.setIntrinsicWeapon(new Claw());
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(50));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(30));
    }

    /**
     * Applies a spawning effect when the Bear appears in the world.
     * <p>
     * Each adjacent tile has a 50% chance to receive an {@link ItemType#APPLE},
     * simulating the natural spread of fruit in the forest ecosystem.
     * </p>
     *
     * @param location the {@link Location} where the Bear has spawned
     */
    @Override
    public void applySpawningEffect(Location location){

            for(Exit exit: location.getExits()) {
                Location exitLoc = exit.getDestination();
                Item yewBerry = ItemFactory.create(itemType);

                if (Math.random() < PROBABILITY_SPAWN && yewBerry != null) {
                        exitLoc.addItem(yewBerry);
                        display.println("yewberries have been spawned around the " + location);
                }
            }
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Bear can guard,collect,follow and wander
     *
     * @param tamer the actor that tame the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getGuardBehaviour());
        this.addBehaviour(2, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(3, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(4, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Creates a deep copy of this Bear instance.
     *
     * @return a new {@code Bear} instance with identical configuration
     */
    @Override
    public Animal copy(){
        return new Bear();
    }
}