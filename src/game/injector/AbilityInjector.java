package game.injector;

import game.ability.Abilities;
import game.ability.ItemAbility;
import game.status.Status;

/**
 * Provides Abilities, ItemAbilities, and Status via static methods.
 *
 * @author Tan Ying Bin
 * @version 1.0
 * @since 2025-09-12
 */
public final class AbilityInjector {

    /**
     * Private constructor to prevent instantiation.
     */
    private AbilityInjector() {

    }

    /**
     * Provides the ability for an actor to attack others.
     *
     * @return Abilities.CAN_ATTACK
     */
    public static Abilities getCanAttack() {
        return Abilities.CAN_ATTACK;
    }

    /**
     * Provides the ability for an actor to be attacked.
     *
     * @return Abilities.CAN_BE_ATTACKED
     */
    public static Abilities getCanBeAttacked() {
        return Abilities.CAN_BE_ATTACKED;
    }

    /**
     * Provides the ability for an actor to tame animals.
     *
     * @return Abilities.CAN_TAME
     */
    public static Abilities getCanTame() {
        return Abilities.CAN_TAME;
    }

    /**
     * Provides the status representing hostility towards the player.
     *
     * @return Status.HOSTILE_TO_PLAYER
     */
    public static Status getHostileToPlayer() {
        return Status.HOSTILE_TO_PLAYER;
    }

    /**
     * Provides the status representing creating a new ground.
     *
     * @return Status.CREATE_GROUND
     */
    public static Status getCreateGround(){
        return Status.CREATE_GROUND;
    }

    /**
     * Provides the status representing absorb health from others.
     *
     * @return Status.ABSORB_HEALTH
     */
    public static Status getAbsorbHealth(){
        return Status.ABSORB_HEALTH;
    }

    /**
     * Provides the ability for an item to be consumed .
     *
     * @return ItemAbility.CAN_BE_EATEN
     */
    public static ItemAbility getCanBeEaten() {
        return ItemAbility.CAN_BE_EATEN;
    }

    /**
     * Provides the ability for an ANIMAL to be spawned .
     *
     * @return Abilities.CAN_SPAWN
     */
    public static Abilities getCanBeSpawn() {
        return Abilities.CAN_SPAWN;
    }

    /**
     * Provides the ability for an ANIMAL to consume .
     *
     * @return Abilities.CONSUMER
     */
    public static Abilities getConsumer() {
        return Abilities.CONSUMER;
    }

    /**
     * Provides the ability for an ANIMAL to have cold resistant .
     *
     * @return Abilities.COLD_RESISTANT
     */
    public static Abilities getColdResistant() {
        return Abilities.COLD_RESISTANT;
    }

    /**
     * Provides the ability for an fruit or item to have poison .
     *
     * @return ItemAbility.POISON
     */
    public static ItemAbility getPoison() {
        return ItemAbility.POISON;
    }

    /**
     * Provides the ability for a weapon to have frostbite effect .
     *
     * @return ItemAbility.FROSTBITE
     */
    public static ItemAbility getFrostbite() {
        return ItemAbility.FROSTBITE;
    }

    /**
     * Provides the ability for an actor to ignite surroundings.
     *
     * @return Abilities.CAN_IGNITE_SURROUNDING
     */
    public static Abilities getCanIgniteSurrounding() {
        return Abilities.CAN_IGNITE_SURROUNDING;
    }

    /**
     * Provides the ability for an actor to burn target.
     *
     * @return Abilities.CAN_BURN_TARGET
     */
    public static Abilities getCanBurnTarget() {
        return Abilities.CAN_BURN_TARGET;
    }

    /**
     * Provides the ability for an actor to frostbite target.
     *
     * @return Abilities.CAN_FROSTBITE_TARGET
     */
    public static Abilities getCanFrostbiteTarget() {
        return Abilities.CAN_FROSTBITE_TARGET;
    }
}
