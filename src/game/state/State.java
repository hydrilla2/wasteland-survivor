package game.state;

import game.StatefulCreature;

public abstract class State {
    protected final StatefulCreature stateOwner;

    public State(StatefulCreature stateOwner){
        this.stateOwner = stateOwner;
    }

    public abstract State nextState();

    public abstract void removeEffect();

    public abstract void applyEffect();

}
