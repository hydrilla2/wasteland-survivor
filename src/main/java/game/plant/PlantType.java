package game.plant;

/**
 * Represents the different plant types in the game.
 * Used to identify plant categories and link them with specific behaviours.
 *
 * @author TAN YING BIN
 */
public enum PlantType {
    /** Early growth stage of a wild apple plant. */
    WILD_APPLE_SPROUT,

    /** Intermediate stage of a wild apple plant before becoming a tree. */
    WILD_APPLE_SAPLING,

    /** Fully grown wild apple tree capable of producing apples. */
    WILD_APPLE_TREE,

    /** Early stage of a yew berry plant. */
    YEW_BERRY_SAPLING,

    /** Fully grown yew berry tree capable of producing berries. */
    YEW_BERRY_TREE,

    /** yew berry tree with the special ability to produce fruit when an actor is nearby */
    MATURE_YEW_BERRY_TREE
}
