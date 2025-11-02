package game.plant;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.item.ItemFactory;
import game.item.ItemType;
import game.map.MapType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the behaviour configuration for a plant, defining what abilities it can perform
 * (such as growing, producing fruit, or reproducing seeds), how frequently those actions occur,
 * and with what probability.
 * Each plant type and map type combination can have its own {@code PlantBehaviour}
 * that specifies different rules or probabilities for growth and item production.
 *
 *
 * This class acts as the core controller for plant lifecycle actions:
 *
 * Growth into another plant type
 * Fruit production
 * Seed reproduction
 *
 * @author TAN YING BIN
 * @version 1.0
 * @since 2025-10-29
 */
public class PlantBehaviour {

    /** Stores each plant ability and its associated settings (interval and probability). */
    private final Map<PlantAbility, PlantAbilitySetting> abilities = new HashMap<>();

    /**
     * Registers a new ability for this plant behaviour.
     *
     * @param ability     the type of plant ability (e.g. CAN_GROW, CAN_PRODUCE_FRUIT)
     * @param interval    number of turns between each attempt to perform the ability
     * @param probability probability (0–1) that the action occurs when triggered
     */
    public void addAbility(PlantAbility ability, int interval, double probability) {
        abilities.put(ability, new PlantAbilitySetting(interval, probability));
    }

    /**
     * Retrieves the configuration settings for a specific ability.
     *
     * @param ability the plant ability to look up
     * @return the {@link PlantAbilitySetting} for that ability, or {@code null} if not set
     */
    public PlantAbilitySetting getSetting(PlantAbility ability) {
        return abilities.get(ability);
    }

    /**
     * Attempts to grow the plant into its next growth stage based on its growth interval
     * and probability, as defined by {@link PlantGrowthRule}.
     *
     * @param mapType   the type of map this plant is in
     * @param plantType the current plant type
     * @param counter   the number of turns this plant has existed
     * @param location  the location of the plant
     */
    public void grow(MapType mapType, PlantType plantType, int counter, Location location){
        if (abilities.containsKey(PlantAbility.CAN_GROW)){
            PlantAbilitySetting abilitySetting =  getSetting(PlantAbility.CAN_GROW);
            if (counter % abilitySetting.getInterval() == 0 ){
                if (Math.random() <abilitySetting.getProbability()){
                    PlantType nextType = PlantGrowthRule.getNext(plantType, mapType);
                    if (nextType != null) {
                        Plant nextPlant = PlantFactory.create(nextType);
                        location.setGround(nextPlant);
                    }
                }
            }
        }
    }

    /**
     * Attempts to produce seeds around the plant based on its reproduction interval and settings.
     * The seed type is determined by {@link PlantReproduceRule}.
     *
     * @param plantType the current plant type
     * @param counter   the number of turns this plant has existed
     * @param location  the current location of the plant
     */
    public void reproduce(PlantType plantType, int counter, Location location){
        if (abilities.containsKey(PlantAbility.CAN_PRODUCE_SEED)){
            PlantAbilitySetting abilitySetting = getSetting(PlantAbility.CAN_PRODUCE_SEED);
            if (counter % abilitySetting.getInterval() == 0 ){
                if (Math.random() <abilitySetting.getProbability()) {
                    ItemType seedType = PlantReproduceRule.getSeed(plantType);
                    if (seedType != null) {
                        Item seed = ItemFactory.create(seedType);
                        Location chosen = chosenNearByLocation(location);
                        chosen.addItem(seed);
                    }
                }
            }
        }
    }

    /**
     * Attempts to produce fruit based on the configured interval and probability.
     * The fruit type is determined by {@link PlantProduceRule}.
     *
     * @param plantType the current plant type
     * @param counter   the number of turns this plant has existed
     * @param location  the location of the plant
     */
    public void produceFruit(PlantType plantType, int counter, Location location) {
        if(abilities.containsKey(PlantAbility.CAN_PRODUCE_FRUIT_SURROUNDED)) {
            for(Exit exit: location.getExits()){
                Location locOfExit = exit.getDestination();
                ItemType fruitType = PlantProduceRule.getFruit(plantType);

                if(locOfExit.containsAnActor() && fruitType != null){
                        Item fruit = ItemFactory.create(fruitType);
                        locOfExit.addItem(fruit);
                        break;

                }
            }
        }

        if (abilities.containsKey(PlantAbility.CAN_PRODUCE_FRUIT) || abilities.containsKey(PlantAbility.CAN_PRODUCE_FRUIT_SURROUNDED) ){
                PlantAbilitySetting abilitySetting = getSetting(PlantAbility.CAN_PRODUCE_FRUIT);
                if (counter % abilitySetting.getInterval() == 0) {
                    if (Math.random() < abilitySetting.getProbability()) {
                        ItemType fruitType = PlantProduceRule.getFruit(plantType);
                        if (fruitType != null) {
                            Item fruit = ItemFactory.create(fruitType);
                            Location chosen = chosenNearByLocation(location);
                            chosen.addItem(fruit);
                        }
                    }

            }
        }
    }

    /**
     * Applies all active behaviours for the plant on each turn.
     * This includes growth, fruit production, and reproduction.
     *
     * @param mapType   the current map type
     * @param plantType the current plant type
     * @param counter   the turn counter for the plant
     * @param location  the current location of the plant
     */
    public void apply(MapType mapType, PlantType plantType, int counter, Location location){
        grow(mapType,plantType,counter,location);
        produceFruit(plantType,counter,location);
        reproduce(plantType,counter,location);
    }

    /**
     * Randomly selects one nearby location within radius 1.
     * Used when placing dropped items such as seeds or fruits.
     *
     * @param location the current location
     * @return a randomly selected nearby location
     */
    public Location chosenNearByLocation(Location location){
        List<Location> nearby = location.getNearbyLocations(1);
        int index = (int)(Math.random() * nearby.size());
        Location chosen = nearby.get(index);
        return chosen;
    }
}

