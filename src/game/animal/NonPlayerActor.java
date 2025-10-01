package game.animal;

import edu.monash.fit2099.engine.actors.Actor;

public abstract class NonPlayerActor extends Actor {

    /**
     * The constructor of the NonPlayerActor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the
     *                    display
     * @param hitPoints   the Actor's starting hit points
     */
    public NonPlayerActor(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }


}
