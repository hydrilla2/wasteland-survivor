package game.coating;

import edu.monash.fit2099.engine.actors.Actor;
import game.ability.Abilities;

public interface Coating {
    public void applyEffect(Actor attacker, Actor target);

    public Abilities getAbility();
}
