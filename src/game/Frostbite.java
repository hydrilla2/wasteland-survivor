package game;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.interfaces.Frostable;

public class Frostbite implements Status {
    private int duration;
    private final Frostable frostable;
    private int damage;

    public Frostbite(Frostable frostable, int duration, int damage){
        this.duration = duration;
        this.frostable = frostable;
        this.damage = damage;
    }

    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (this.duration <= 0) {
            return;
        }

        if (frostable != null) {
            frostable.frostbitten(this.damage);
            duration--;
            System.out.println(this);
        }
    }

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
        return "Frostbite (" + this.duration + " turns remaining)";
    }
}
