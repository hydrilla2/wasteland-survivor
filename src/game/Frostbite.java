package game;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;

public class Frostbite implements Status {
    private int duration;

    public Frostbite(int duration){
        this.duration = duration;
    }

    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (this.duration > 0) {
            location.getActor().modifyAttribute(Attribute.WARMTH,
                    ActorAttributeOperation.DECREASE,1);;
            duration--;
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
