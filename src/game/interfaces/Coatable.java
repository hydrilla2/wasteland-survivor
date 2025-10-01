package game.interfaces;

import game.ability.Abilities;
import game.ability.ItemAbility;

public interface Coatable {

    public void addAbility(ItemAbility ability);

    public void removeAbility(ItemAbility ability);

    public Coating getCurrentCoating();

    public void setCurrentCoating(Coating coating);

}
