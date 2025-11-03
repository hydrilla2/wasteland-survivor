package game.plant;

/**
 * Represents configuration details for a specific plant ability.
 * Each setting defines how frequently the ability occurs and its success probability.
 *
 * @author TAN YING BIN
 */
public class PlantAbilitySetting {
    /**
     * the duration to produce/reproduce or grow
     */
    private final int interval;
    /**
     * the probability to produce/reproduce or grow
     */
    private final double probability;

    /**
     * Constructs a setting for a plant ability.
     *
     * @param interval the number of ticks between each attempt
     * @param probability the chance (0.0–1.0) that the ability occurs
     * @throws IllegalArgumentException if interval is non-positive or probability is out of range
     */
    public PlantAbilitySetting(int interval, double probability) {
        if (interval <= 0)
            throw new IllegalArgumentException("Interval must be positive");
        if (probability < 0 || probability > 1)
            throw new IllegalArgumentException("Probability must be between 0 and 1");
        this.interval = interval;
        this.probability = probability;
    }

    /** Returns the interval between ability activations. */
    public int getInterval() {
        return interval;
    }

    /** Returns the probability that the ability will trigger. */
    public double getProbability() {
        return probability;
    }
}
