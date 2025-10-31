package game.zombies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;

public class ZombificationFactory {

    /** The minimum of max hp the actor needed to zombify into Tank Zombie */
    private static final int MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE = 200;

    public static Zombie createZombie(Actor actor){
        if (actor.getMaximumAttribute(BaseAttributes.HEALTH) >= MINIMUM_HP_THRESHOLD_TO_TANK_ZOMBIE){

            return new ZombieTank();
        }
        else{
            return new ZombieInfector();
        }
    }
}
