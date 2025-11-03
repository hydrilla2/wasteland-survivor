package game.animal;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.attribute.Attribute;
import game.injector.AbilityInjector;
import game.injector.BehaviourInjector;
import game.injector.StatusInjector;
import game.interfaces.Poissonable;
import game.weapon.Bite;

/**
 * Represents a Crocodile animal in the game world.
 * <p>
 * Crocodiles are hostile creatures that can attack nearby actors,
 * wander the map, and apply a poison effect to surrounding entities
 * when spawned.
 * </p>
 *
 * @author NG MING JUN
 * @version 1.0
 * @since 2025-10-28
 */
public class Crocodile extends Animal{

    /* The poison damage applied to a nearby actor when a crocodile is spawned */
    private final int POISON_DAMAGE = 10;

    /* The poison duration applied to a nearby actor when a crocodile is spawned */
    private final int POISON_DURATION = 3;

    /**
     * Constructs a new Crocodile with default stats and behaviours.
     */
    public Crocodile(){
        super("Crocodile", '<',300, 0.4);
        this.enableAbility(AbilityInjector.getCanAttack());
        this.enableAbility(AbilityInjector.getCanBeAttacked());
        this.enableAbility(AbilityInjector.getHostileToPlayer());
        this.setIntrinsicWeapon(new Bite(80, "bites", 75, "bite"));
        this.addBehaviour(2, BehaviourInjector.getAttackBehaviour());
        this.addBehaviour(3, BehaviourInjector.getWanderBehaviour());
        this.addNewStatistic(Attribute.WARMTH, new BaseActorAttribute(55));
        this.addNewStatistic(Attribute.HYDRATION, new BaseActorAttribute(55));
    }

    /**
     * Applies spawning effects to the surrounding area when a Crocodile spawns.
     * <p>
     * For each adjacent tile, if an actor implementing {@link Poissonable}
     * is present, it will be inflicted with a poison status effect
     * for 10 turns, dealing 5 damage per turn.
     * </p>
     *
     * @param location the location where the Crocodile has spawned
     */
    @Override
    public void applySpawningEffect(Location location){
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.containsAnActor()){
                Actor target = adjacent.getActor();
                Poissonable PoissonableTarget = adjacent.getActorAs(Poissonable.class);
                target.addStatus(StatusInjector.getPoissonateStatus(PoissonableTarget, POISON_DURATION,POISON_DAMAGE));
                display.println(target + "experiences poison effects!!");
            }

        }
    }

    /**
     * Adds new behaviour to the animal based on the priority when be tamed.
     * Crocodile can guard, collect, follow and wander.
     *
     * @param tamer the actor that tames the animal successfully
     */
    @Override
    public void addNewBehaviour(Actor tamer) {
        this.addBehaviour(1, BehaviourInjector.getGuardBehaviour());
        this.addBehaviour(2, BehaviourInjector.getCollectBehaviour());
        this.addBehaviour(3, BehaviourInjector.getFollowBehaviour(tamer));
        this.addBehaviour(4, BehaviourInjector.getWanderBehaviour());
    }

    /**
     * Creates a deep copy of this Crocodile instance.
     *
     * @return a new {@code Bear} instance with identical configuration
     */
    @Override
    public Animal copy(){
        return new Crocodile();
    }
}
