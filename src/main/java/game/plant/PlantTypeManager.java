package game.plant;

import game.map.MapType;

import java.util.*;

/**
 * Manages all plant types and their corresponding behaviours across different map types.
 * Each entry defines how a specific plant behaves in different environments (e.g., forest, plains).
 * This allows plants to dynamically adjust their growth, fruiting, and reproduction behaviour
 * depending on the map type they exist in.
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-29
 */
public enum PlantTypeManager {
    /** Behaviour definitions for Wild Apple Sprout across different map types. */
    WILD_APPLE_SPROUT(Map.of(
            MapType.FOREST, createForestSprout(),
            MapType.PLAINS, createPlainSprout()
    )),

    /** Behaviour definitions for Wild Apple Sapling across different map types. */
    WILD_APPLE_SAPLING(Map.of(
            MapType.FOREST, createForestAppleSapling()
    )),

    /** Behaviour definitions for Wild Apple Tree across different map types. */
    WILD_APPLE_TREE(Map.of(
            MapType.FOREST, createForestAppleTree(),
            MapType.PLAINS, createPlainAppleTree()
    )),

    /** Behaviour definitions for Yew Berry Sapling across different map types. */
    YEW_BERRY_SAPLING(Map.of(
            MapType.FOREST, createForestYewSapling(),
            MapType.PLAINS, createPlainYewSapling()
    )),

    /** Behaviour definitions for Yew Berry Tree across different map types. */
    YEW_BERRY_TREE(Map.of(
            MapType.FOREST, createForestYewTree(),
            MapType.PLAINS, createPlainYewTree()
    )),

    /** Behaviour definitions for MATURE Yew Berry Tree across different map types. */
    MATURE_YEW_BERRY_TREE(Map.of(
            MapType.FOREST, createForestMatureYewTree(),
            MapType.PLAINS, createPlainMatureYewTree()
    ));

    /** Holds the behaviour of each plant for different map types. */
    private final Map<MapType, PlantBehaviour> behaviourByMap;

    /**
     * Constructs a PlantTypeManager entry with its associated map behaviours.
     *
     * @param behaviourByMap a map of map types to their corresponding plant behaviours
     */
    PlantTypeManager(Map<MapType, PlantBehaviour> behaviourByMap) {
        this.behaviourByMap = behaviourByMap;
    }

    /**
     * Retrieves the behaviour for this plant type on a given map type.
     * Returns a default empty behaviour if the map type has no defined behaviour.
     *
     * @param mapType the map type to get behaviour for
     * @return the corresponding PlantBehaviour object
     */
    public PlantBehaviour getBehaviour(MapType mapType) {
        return behaviourByMap.getOrDefault(mapType, new PlantBehaviour());
    }

    // ====== Wild Apple Sprout ======
    /**
     * Defines the growth behaviour of Wild Apple Sprout in forest maps.
     * The sprout grows into a sapling every 3 turns with 100% probability.
     *
     * @return a configured {@link PlantBehaviour} for forest Wild Apple Sprout
     */
    private static PlantBehaviour createForestSprout() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_GROW, 4, 1.0); // grows into sapling
        return b;
    }

    /**
     * Defines the behaviour of Wild Apple Sprout in plains maps.
     * It can grow every 3 turns and also produce fruit every turn.
     *
     * @return a configured {@link PlantBehaviour} for plains Wild Apple Sprout
     */
    private static PlantBehaviour createPlainSprout() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_GROW, 4, 1.0); // grows directly into tree
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 1, 1.0);
        return b;
    }

    // ====== Wild Apple Sapling ======
    /**
     * Defines the behaviour of Wild Apple Sapling in forest maps.
     * The sapling produces fruit every 2 turns and grows into a tree after 5 turns.
     *
     * @return a configured {@link PlantBehaviour} for forest Wild Apple Sapling
     */
    private static PlantBehaviour createForestAppleSapling() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 2, 1.0); // produce every 2 turns
        b.addAbility(PlantAbility.CAN_GROW, 6, 1.0); // grows into tree after 5 turns
        return b;
    }

    // ====== Wild Apple Tree ======
    /**
     * Defines the behaviour of Wild Apple Tree in forest maps.
     * The tree produces apples every 3 turns and seeds every 4 turns.
     *
     * @return a configured {@link PlantBehaviour} for forest Wild Apple Tree
     */
    private static PlantBehaviour createForestAppleTree() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 3, 1.0); // every 3 turns
        b.addAbility(PlantAbility.CAN_PRODUCE_SEED, 4, 1.0);
        return b;
    }

    /**
     * Defines the behaviour of Wild Apple Tree in plains maps.
     * The tree produces apples every turn but does not drop seeds.
     *
     * @return a configured {@link PlantBehaviour} for plains Wild Apple Tree
     */
    private static PlantBehaviour createPlainAppleTree() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 1, 1.0); // every turn on plains
        return b;
    }

    // ====== Yew Berry Sapling ======
    /**
     * Defines the behaviour of Yew Berry Sapling in forest maps.
     * The sapling grows every 3 turns with a 50% chance and cannot produce berries.
     *
     * @return a configured {@link PlantBehaviour} for forest Yew Berry Sapling
     */
    private static PlantBehaviour createForestYewSapling() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_GROW, 3, 0.5); // 50% chance to grow every 3 turns
        // cannot produce berries in forest
        return b;
    }

    /**
     * Defines the behaviour of Yew Berry Sapling in plains maps.
     * The sapling grows every 3 turns (50% chance) and can produce berries every 2 turns.
     *
     * @return a configured {@link PlantBehaviour} for plains Yew Berry Sapling
     */
    private static PlantBehaviour createPlainYewSapling() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_GROW, 3, 0.5);
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 2, 1.0); // can produce every 2 turns
        return b;
    }

    // ====== Yew Berry Tree ======
    /**
     * Defines the behaviour of Yew Berry Tree in forest maps.
     * The tree produces berries every 5 turns.
     *
     * @return a configured {@link PlantBehaviour} for forest Yew Berry Tree
     */
    private static PlantBehaviour createForestYewTree() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 5, 1.0); // every 5 turns
        return b;
    }

    /**
     * Defines the behaviour of mature Yew Berry Tree in forest maps.
     * The tree produces berries when an actor is nearby every 5 turns.
     *
     * @return a configured {@link PlantBehaviour} for forest Yew Berry Tree
     */
    private static PlantBehaviour createForestMatureYewTree() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT_SURROUNDED, 1, 1.0); //triggered when actor is nearby
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 5, 1.0); // every 5 turns
        return b;
    }

    /**
     * Defines the behaviour of Yew Berry Tree in plains maps.
     * The tree produces berries every 5 turns and has an 80% chance to produce seeds every 2 turns.
     *
     * @return a configured {@link PlantBehaviour} for plains Yew Berry Tree
     */
    private static PlantBehaviour createPlainYewTree() {
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 5, 1.0);
        b.addAbility(PlantAbility.CAN_PRODUCE_SEED, 2, 0.8);
        return b;
    }

    /**
     * Defines the behaviour of Yew Berry Tree in plains maps.
     * The tree produces berries every 5 turns and when an actor is nearby.
     *
     * @return a configured {@link PlantBehaviour} for plains Yew Berry Tree
     */
    private static PlantBehaviour createPlainMatureYewTree(){
        PlantBehaviour b = new PlantBehaviour();
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT_SURROUNDED, 1, 1.0); //triggered when actor is nearby
        b.addAbility(PlantAbility.CAN_PRODUCE_FRUIT, 5, 1.0);
        return b;
    }

    /**
     * find the enum value based on the plant type
     *
     * @param type the type of the plant which is enum value
     *
     * @return plantTypeManager the enum value of it
     */
    public static PlantTypeManager searchPlantType(PlantType type) {
        for (PlantTypeManager manager : PlantTypeManager.values()) {
            if (manager.name().equals(type.name())) {
                return manager;
            }
        }
        return null; // or throw an exception if not found
    }

}


