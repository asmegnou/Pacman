package model;

import java.util.List;

public class AliveState implements PacmanState {
    
    @Override
    public void handleGhostCollision(Pacman pacman, Fantome ghost) {
        if (!ghost.isScared()) {
            // Pacman meurt
            pacman.setState(new DeadState());
            pacman.die();
            System.out.println("Pacman tué par un fantôme !");
        } else {
            // Pacman mange le fantôme
            ghost.die();
            System.out.println("Fantôme mangé ! ");
        }
    }
    
    @Override
    public void consumeCapsule(Pacman pacman, List<Agent> allAgents) {
        // Passer en mode Power-Up
        pacman.setState(new PowerUpState(5));  // 20 tours
        
        // Effrayer tous les fantômes
        for (Agent agent : allAgents) {
            if (agent instanceof Fantome) {
                ((Fantome) agent).setScared(5);
            }
        }
        
        System.out.println("Capsule mangée ! Mode invincible activé !");
    }
    
    @Override
    public void update(Pacman pacman) {
        // Rien à faire dans l'état normal
    }
    
    @Override
    public boolean canMove() {
        return true;
    }
    
    @Override
    public String getStateName() {
        return "ALIVE";
    }

}