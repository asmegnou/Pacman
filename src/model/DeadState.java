package model;

import java.util.List;

public class DeadState implements PacmanState {
    
    @Override
    public void handleGhostCollision(Pacman pacman, Fantome ghost) {
        // Déjà mort, rien ne se passe
    }
    
    @Override
    public void consumeCapsule(Pacman pacman, List<Agent> allAgents) {
        // Ne peut pas manger de capsule
    }
    
    @Override
    public void update(Pacman pacman) {
        // Reste mort
    }
    
    @Override
    public boolean canMove() {
        return false;  // Ne peut plus bouger
    }
    
    @Override
    public String getStateName() {
        return "DEAD";
    }

}