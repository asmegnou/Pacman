package model;

public class PacmanFactory implements AgentFactory {
    public Pacman createAgent(PositionAgent pos, MoveStrategie strategie){
        return new Pacman(pos,strategie);
    }
}
