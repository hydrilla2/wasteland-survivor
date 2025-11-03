package game.item;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.ground.GroundAbility;
import game.map.MapRegister;
import game.map.MapType;
import game.plant.PlantAbilitySetting;


/**
 * Abstract class representing a seed item that can grow into a plant.
 * Each seed has a chance to germinate depending on the map type and its
 * configured growth probability from SeedRegistry.
 *
 * Subclasses define the resulting plant that appears once the seed successfully germinates.
 *
 * @author TAN YING BIN
 *
 */
public abstract class Seed extends Item{

    /** Counter tracking how many turns the seed has existed. */
    private int count = 1;

    /** Whether the seed has successfully germinated. */
    protected boolean success = false;

    /** Number of turns before the seed attempts to germinate. */
    protected int interval;

    /** Probability that the seed successfully germinates after the interval. */
    protected double probability;

    /** The item type of this seed (used to query the correct settings). */
    protected ItemType itemType;

    /**
     * Constructs a seed item with a name and display character.
     *
     * @param name         the display name of the seed
     * @param displayChar  the character representing the seed on the map
     */
    public Seed(String name, char displayChar) {
        super(name, displayChar,true);
    }

    /**
     * Updates the state of the seed each turn.
     * On the first tick, retrieves its behaviour settings from {@link SeedRegistry}.
     * On subsequent ticks, it increments its counter and may attempt to germinate
     * if placed on suitable ground.
     *
     * @param currentLocation the location where the seed currently resides
     */
    @Override
    public void tick(Location currentLocation) {
        super.tick(currentLocation);
        if(count == 1){
            MapType mapType = MapRegister.getMapType(currentLocation.map());
            PlantAbilitySetting abilitySetting = SeedRegistry.getSetting(this.itemType,mapType);
            this.interval = abilitySetting.getInterval();
            this.probability = abilitySetting.getProbability();
        }
        if(count >= interval && currentLocation.getGround().hasAbility(GroundAbility.CAN_PLANT)){
            if (Math.random() < probability) {
                success = true;
            }
        }
        else {
            count += 1;
        }
    }


}
