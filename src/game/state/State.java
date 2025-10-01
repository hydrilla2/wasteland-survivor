package game.state;


public abstract class State {
    private final StatefulCreature stateOwner;

    public abstract State nextState();


}
