package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.interfaces.Poissonable;
import game.item.ItemFactory;
import game.item.ItemType;
import game.plant.PlantProduceRule;

import java.util.List;

import static game.plant.PlantType.YEW_BERRY_TREE;

/**
 * A deer can be attacked and wanders around.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Deer extends Animal{

    /* type of item to be produced when a Deer is spawned*/
    private final ItemType itemType = ItemType.APPLE;

    /**
     * Creates a Deer with default HP and wandering behaviour.
     */
    public Deer() {
        super("Deer", 'd', 50,0.8);
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.addBehaviour(2, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH,new BaseActorAttribute(10));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(30));
    }

    /**
     * Applies spawning effects to the surrounding area when a Deer spawns.
     * <p>
     * While spawning a deer, an apple will be spawned in one “exit” of its spawner
     * </p>
     *
     * @param location the location of the spawner that spawns the Deer
     */
    @Override
    public void applySpawningEffect(Location location){
        Item apple = ItemFactory.create(itemType);
        if (apple != null){
            List<Location> nearby = location.getNearbyLocations(1);
            int index = (int)(Math.random() * nearby.size());
            Location chosen = nearby.get(index);
            chosen.addItem(apple);
            display.println("an apple has been spawned at " + chosen);
        }
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Deer can collect,follow and wander
     *
     * @param tamer the actor that tame the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(2, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Creates a copy of this deer.
     *
     * @return a new {@link Deer} instance
     */
    @Override
    public Animal copy(){
        return new Deer();
    }
}