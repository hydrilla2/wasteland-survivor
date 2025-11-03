package game.map;

import edu.monash.fit2099.engine.positions.GameMap;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class responsible for registering and retrieving the {@link MapType}
 * associated with each {@link GameMap} instance.
 *
 * This allows game entities (such as plants and seeds) to adjust their
 * behaviours dynamically depending on which type of map they are on.
 *
 * @author TAN YING BIN
 *
 */
public class MapRegister {
    /** Stores mappings between GameMap instances and their corresponding MapType. */
    private static final Map<GameMap, MapType> MAP_TYPE = new HashMap<>();

    /**
     * Registers a game map with its associated map type.
     *
     * @param map  the game map instance to register
     * @param type the type of map (e.g. FOREST, PLAINS)
     */
    public static void register(GameMap map, MapType type) {
        MAP_TYPE.put(map, type);
    }

    /**
     * Retrieves the map type of a given game map.
     *
     * @param map the map to look up
     * @return the associated {@link MapType}, or null if not registered
     */
    public static MapType getMapType(GameMap map) {
        return MAP_TYPE.get(map);
    }
}
