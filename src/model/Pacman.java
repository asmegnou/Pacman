package model;

import java.util.List;

public class Pacman extends Agent {
    private PacmanState state;
    public Pacman(PositionAgent pos, MoveStrategie strategie ){
        super(pos,strategie);
        this.state = new AliveState();
    }

    @Override
    public void onPositionChanged(Maze maze, List<Agent> allAgents) {
        state.update(this);
        PositionAgent position = this.getPositionAgent();
        int x = position.getX();
        int y = position.getY();
        //mange un pac-gommes 
        if (maze.isFood(x,y)) {
            maze.setFood(x,y, false);
            System.out.println("Pac-gomme mangée en " + position);
        }
        //mange une capsules
        if(maze.isCapsule(x,y)){
            maze.setCapsule(x, y, false);
            state.consumeCapsule(this,allAgents );
        }
        //gerer collision avec fantome et supprimer les agents mort  que ca soit fantom ou pacman
        
      
        
        for (Agent agent : allAgents){
            if(agent instanceof Fantome && agent.isAlive()){
                if(this.getPositionAgent().equals(agent.getPositionAgent())){
                    state.handleGhostCollision(this, (Fantome)agent);
                }
            }
            
        }

        
        for (int i = allAgents.size() - 1; i >= 0; i--) {
            if (!allAgents.get(i).isAlive()) {
                allAgents.remove(i); 
            }
        }
        
        

    }
    public PacmanState getState() {
        return state;
    }
    public void setState(PacmanState state) {
        this.state = state;
    }
     @Override
    public boolean isAlive() {
        return state.canMove();
    }
    // Pour l'affichage ou le debug
    public String getCurrentState() {
        return state.getStateName();
    }


    
}
