package game.punishment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import game.interfaces.PunishmentStrategy;

public class HealthLossPunishment implements PunishmentStrategy {
    private final int HEALTH_LOSS = 5;
    private final Display display = new Display();
    @Override
    public String applyEffect(Actor player) {
        player.hurt(HEALTH_LOSS);
        return player + " decrease HP by " + HEALTH_LOSS;
    }
}
