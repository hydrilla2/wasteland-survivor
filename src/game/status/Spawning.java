package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Spawnable;

import java.util.Random;

/**
 * A {@link Status} effect that periodically triggers an animal spawning event
 * for a {@link Spawnable} ground or entity.
 *
 * <p>This status enables any ground that implements {@link Spawnable}
 * to self-manage its creature spawning logic in a modular and probabilistic manner.</p>
 *
 * @author NG MING JUN, TAN YING BIN, HNG WEI EN
 * @version 1.0
 * @since 2025-10-8
 */
public class Spawning implements Status {

    /**
     * Probability of spawning an animal when the spawning condition is checked.
     */
    private final int PROBABILITY_TO_BE_SPAWN;

    /**
     * The number of turns required between spawn checks.
     */
    private final int TURN;

    /**
     * Random number generator used to determine if spawning occurs.
     */
    private Random RNG = new Random();

    /**
     * The {@link Spawnable} entity that owns this spawning behaviour.
     */
    private Spawnable spawnable;

    /**
     * Counter to keep track of the number of turns passed.
     */
    private int counter;

    /**
     * Constructs a {@code Spawning} status that controls how often and how likely
     * a {@link Spawnable} will generate new creatures.
     *
     * @param spawnable               the spawnable entity responsible for creating animals
     * @param TURN                    number of turns between spawn checks
     * @param PROBABILITY_TO_BE_SPAWN probability (0–100) of spawning occurring on each check
     */
    public Spawning(Spawnable spawnable, int TURN, int PROBABILITY_TO_BE_SPAWN){
        this.spawnable = spawnable;
        this.TURN = TURN;
        this.PROBABILITY_TO_BE_SPAWN = PROBABILITY_TO_BE_SPAWN;
    }

    /**
     * Periodically checks if a spawn attempt should occur based on the
     * turn counter and probability settings.
     *
     * @param gameEntity the entity affected by this status (typically a ground tile)
     * @param location   the location associated with this entity in the map
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (isThisTurn()) {
            if (isSpawned()){
                spawnable.spawnAnimal(location);
            }
        }
        this.counter++;
    }

    /**
     * Checks whether the burning effect is still active.
     *
     * @return true if duration is greater than zero, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.counter > 0;
    }

    /**
     * Checks if the current turn is one where a spawn attempt should occur.
     *
     * @return {@code true} if {@code counter} is divisible by {@code TURN},
     *         {@code false} otherwise
     */
    public boolean isThisTurn(){
        return counter > 0 && counter % TURN == 0;
    }

    /**
     * Determines whether the spawn attempt succeeds this turn
     * based on the configured probability.
     *
     * @return {@code true} if the random roll is less than
     *         {@code PROBABILITY_TO_BE_SPAWN}, {@code false} otherwise
     */
    public boolean isSpawned(){
        return RNG.nextInt(100) < PROBABILITY_TO_BE_SPAWN;
    }

    /**
     * Returns a string representation of the burning status showing remaining duration.
     *
     * @return a description of the status including turns remaining
     */
    @Override
    public String toString() {
        return "turn: " + counter;
    }
}
