package model;

public class FantomFactory implements AgentFactory {
    public Fantome createAgent(PositionAgent pos, MoveStrategie strategie){
        return new Fantome(pos, strategie);
    }
}
