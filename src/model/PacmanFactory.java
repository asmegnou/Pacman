package model;

public class PacmanFactory implements AgentFactory {
    public Pacman createAgent(PositionAgent pos){
        return new Pacman(pos);
    }
}
