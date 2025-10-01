package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Coatable;
import game.interfaces.Coating;

public class CoatingAction extends Action {
    private final Coatable weapon;
    private final Coating coating;

    public CoatingAction(Coatable weapon, Coating coating){
        this.weapon = weapon;
        this.coating = coating;
    }

    public String execute(Actor actor, GameMap map){

        if (weapon.getCurrentCoating() != null) {
            weapon.removeAbility(weapon.getCurrentCoating().getAbility());
        }

        weapon.addAbility(coating.getAbility());
        weapon.setCurrentCoating(coating);

        //if (actor.getItemInventory().contains((Item) coating)) {
        //    actor.removeItemFromInventory((Item) coating);
        //}

        return actor + " coats " + weapon + " with " + coating.getClass().getSimpleName();
    }

    public String menuDescription(Actor actor){
        return actor + " coats " + weapon + " with " + coating.getClass().getSimpleName();
    }
}
