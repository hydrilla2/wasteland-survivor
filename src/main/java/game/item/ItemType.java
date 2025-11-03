package game.item;

/**
 * Represents the types of items that can be produced by plants.
 * Items include fruits and seeds dropped by various plant types.
 *
 * @author TAN YING BIN
 */
public enum ItemType {
    /** Apple dropped from wild apple trees or sprout. */
    APPLE,

    /** Yew berry dropped from yew berry trees or sapling. */
    YEW_BERRY,

    /** Seed dropped by wild apple trees for reproduction. */
    WILD_APPLE_SEED,

    /** Seed dropped by yew berry trees for reproduction. */
    YEW_BERRY_SEED
}
