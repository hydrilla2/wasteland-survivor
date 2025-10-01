package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ability.Abilities;
import game.coating.Coating;

public class CoatingAction extends Action {
    private final Item weapon;
    private final Coating coating;

    private final Item coatingItem;

    public CoatingAction(Item weapon, Coating coating, Item item){
        this.weapon = weapon;
        this.coating = coating;
        this.coatingItem = item;
    }

    public String execute(Actor actor, GameMap map){
        // replace existing coating
        weapon.enableAbility(coating.getAbility());
        //weapon.addAbility(coating.getAbility());

        actor.removeItemFromInventory(coatingItem);


        return actor + " coats " + weapon + " with " + coatingItem + " and has poisson on it.";
    }

    public String menuDescription(Actor actor){
        return actor + " coats " + weapon + " with " + coatingItem;
    }
}
