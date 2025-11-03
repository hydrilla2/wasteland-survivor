package game.plant;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Factory class responsible for creating Plant instances based on their PlantType.
 *
 * This class registers and maps each PlantType to its corresponding constructor
 * using a Supplier, allowing dynamic creation without switch statements.
 *
 *Plant creation here is independent of MapType.
 * Behaviour based on map type is handled later by the Plant itself.
 *
 * This class was written with assistance from OpenAI's GPT-5 (ChatGPT).
 * Prompt guidance was provided by human.
 *
 * @author TAN YING BIN
 *
 */
public class PlantFactory {

    /** Registry that maps each PlantType to its creation function. */
    private static final Map<PlantType, Supplier<Plant>> registry = new EnumMap<>(PlantType.class);

    static {
        // Register creation logic for each plant type
        register(PlantType.WILD_APPLE_SPROUT, WildAppleSprout::new);
        register(PlantType.WILD_APPLE_SAPLING, WildAppleSapling::new);
        register(PlantType.WILD_APPLE_TREE, WildAppleTree::new);
        register(PlantType.YEW_BERRY_SAPLING, YewBerrySapling::new);
        register(PlantType.YEW_BERRY_TREE, YewBerryTree::new);
    }

    /**
     * Registers a plant creation function for a specific PlantType.
     *
     * @param type the type of plant
     * @param creator the supplier used to create the plant instance
     */
    private static void register(PlantType type, Supplier<Plant> creator) {
        registry.put(type, creator);
    }

    /**
     * Creates a new instance of the specified PlantType.
     *
     * @param type the type of plant to create
     * @return a new Plant instance corresponding to the specified type
     * @throws IllegalArgumentException if no creation logic is registered for the given type
     */
    public static Plant create(PlantType type) {
        Supplier<Plant> creator = registry.get(type);
        if (creator == null)
            throw new IllegalArgumentException("No creator registered for: " + type);
        return creator.get();
    }
}
