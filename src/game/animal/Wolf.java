package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.item.ItemFactory;
import game.item.ItemType;
import game.map.MapRegister;
import game.map.MapType;
import game.plant.Plant;
import game.plant.PlantFactory;
import game.plant.PlantType;
import game.plant.YewBerryTree;
import game.weapon.Bite;

import java.util.List;

/**
 * A wolf attacks players, and hostile to the player, and can wander.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-10
 */
public class Wolf extends Animal {

    /* The type of tree when a wolf is spawned**/
    PlantType plantType = PlantType.MATURE_YEW_BERRY_TREE;

    /**
     * Creates a Wolf with default HP and attack and wander behaviours and hostile to the player with bite intrinsic weapon.
     */
    public Wolf() {
        super("Wolf", 'e', 100, 0.5);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.setIntrinsicWeapon(new Bite(50,"bites",50,"bite"));
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(25));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(30));
    }

    /**
     * Applies a spawning effect when the Wolf appears in the world.
     * <p>
     * A random adjacent tile is selected, and a {@link PlantType#YEW_BERRY_TREE}
     * is planted on it if possible. This visually links the wolf’s appearance
     * with the environment’s growth cycle.
     * </p>
     *
     * @param location the {@link Location} where the Wolf has spawned
     */
    @Override
    public void applySpawningEffect(Location location) {

        List<Exit> exits = location.getExits();
        int index = (int)(Math.random() * exits.size());
        Location chosen = exits.get(index).getDestination();
        Plant yewBerryTree = new YewBerryTree(plantType, MapRegister.getMapType(location.map()));
        if (yewBerryTree != null) {
            chosen.setGround(yewBerryTree);
        }
    }


    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Wolf can guard, collect, follow and wander.
     *
     * @param tamer the actor that tames the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getGuardBehaviour());
        this.addBehaviour(2, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(3, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(4, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Creates a deep copy of this wolf instance.
     *
     * @return a new {@code Wolf} instance with identical configuration
     */
    @Override
    public Animal copy() {
        return new Wolf();
    }
}
