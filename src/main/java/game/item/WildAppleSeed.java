package game.item;

import edu.monash.fit2099.engine.positions.Location;
import game.plant.WildAppleSprout;

/**
 * Represents a wild apple seed item that can grow into a {@link WildAppleSprout}.
 * When successfully germinated, it replaces the ground with a new sprout.
 *
 * @author TAN YING BIN
 */
public class WildAppleSeed extends Seed{

    /** Creates a new wild apple seed item. */
    public WildAppleSeed() {
        super("Wild Apple Seed", '"');
        this.itemType = ItemType.WILD_APPLE_SEED;
    }

    /**
     * Updates the seed each turn. Once germination succeeds,
     * it removes itself and spawns a {@link WildAppleSprout} on the same location.
     *
     * @param currentLocation the location where the seed currently resides
     */
    @Override
    public void tick(Location currentLocation) {
        super.tick(currentLocation);
        if(success){
            currentLocation.removeItem(this);
            currentLocation.setGround(new WildAppleSprout());
        }
    }

}
