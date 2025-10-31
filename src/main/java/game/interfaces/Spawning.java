package game.interfaces;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents an effect that occurs when a particular animal is spawned
 * at a particular {@link Location}.
 * <p>
 * Classes implementing this interface define custom post-spawn or spawn-related
 * effects, such as applying status conditions, environmental effects, or secondary
 * item generation (e.g., spawning berries near a new animal).
 * </p>
 *
 * @author Ng Ming Jun
 * @version 1.0
 * @since 2025-10-29
 */
public interface Spawning {

    /**
     * Applies the specific effect associated with a spawning event at the given location.
     * <p>
     * This method is invoked immediately after an entity (e.g., an animal) has been
     * spawned into the map. Implementations may modify the surrounding area, apply
     * status effects, or trigger secondary spawns.
     * </p>
     *
     * @param location the {@link Location} where the spawn occurred
     */
    public void applySpawningEffect(Location location);
}
