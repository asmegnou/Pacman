package model;
import model.PositionAgent;

public abstract class Agent {
    private PositionAgent positionAgent;
    public Agent(PositionAgent pos){
        this.positionAgent=pos;
    }
}
