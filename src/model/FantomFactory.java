package model;

public class FantomFactory implements AgentFactory {
    public Fantome createAgent(PositionAgent pos){
        return new Fantome(pos);
    }
}
