package game.status;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.interfaces.Coatable;
import game.interfaces.Flammable;
import game.interfaces.Poissonable;

public class Poissonate implements Status {


    private int duration;

    private final Poissonable poissonable;

    /** The amount of damage applied each turn. */
    private int damage;


    public Poissonate(Poissonable poissonable,int duration,int damage) {
        this.poissonable = poissonable;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Applies burn damage each turn and decreases duration.
     *
     * @param gameEntity the game entity holds this status
     * @param location   the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (this.duration <= 0) {
            return;
        }
        System.out.println(poissonable);
        if (poissonable != null) {
            System.out.println("asdasd////////////////////////////////////");
            poissonable.poissonate(this.damage);
            this.duration--;
        }
    }

    /**
     * Checks whether the burning effect has expired.
     *
     * @return true if duration is larger than zero, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.duration > 0;
    }

    /**
     *
     * @return a description of the status
     */
    @Override
    public String toString() {
        return "Poisson (" + this.duration + " turns remaining)";
    }

}