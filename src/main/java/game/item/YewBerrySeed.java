package game.item;

import edu.monash.fit2099.engine.positions.Location;
import game.plant.YewBerrySapling;

/**
 * Represents a yew berry seed that grows into a {@link YewBerrySapling}.
 * When successfully germinated, it replaces the ground with the sapling.
 *
 * @author TAN YING BIN
 */
public class YewBerrySeed extends Seed {
    /** Creates a new yew berry seed item. */
    public YewBerrySeed() {
        super("Yew Berry Seed", ':');
        this.itemType = ItemType.YEW_BERRY_SEED;
    }

    /**
     * Updates the seed each turn. Once germination succeeds,
     * it removes itself and spawns a {@link YewBerrySapling} on the same location.
     *
     * @param currentLocation the location where the seed currently resides
     */
    @Override
    public void tick(Location currentLocation) {
        super.tick(currentLocation);
        if(success){
            currentLocation.removeItem(this);
            currentLocation.setGround(new YewBerrySapling());
        }
    }
}

