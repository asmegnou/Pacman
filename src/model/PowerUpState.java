package model;

import java.util.List;

public class PowerUpState implements PacmanState {
    private int remainingTurns;
    
    public PowerUpState(int duration) {
        this.remainingTurns = duration;
    }
    
    @Override
    public void handleGhostCollision(Pacman pacman, Fantome ghost) {
        // Dans cet état, Pacman mange toujours les fantômes
        ghost.die();
        System.out.println("Fantôme mangé en mode Power-Up ! ");
    }
    
    @Override
    public void consumeCapsule(Pacman pacman, List<Agent> allAgents) {
        // Prolonger le mode Power-Up
        this.remainingTurns +=5;
        
        // Effrayer à nouveau tous les fantômes
        for (Agent agent : allAgents) {
            if (agent instanceof Fantome) {
                ((Fantome) agent).setScared(5);
            }
        }
        
        System.out.println("Capsule mangée ! Mode invincible prolongé !");
    }
    
    @Override
    public void update(Pacman pacman) {
        remainingTurns--;
        
        if (remainingTurns <= 0) {
            // Retour à l'état normal
            pacman.setState(new AliveState());
            System.out.println("Mode invincible terminé !");
        } else if (remainingTurns == 5) {
            System.out.println("Attention ! Plus que 5 tours d'invincibilité !");
        }
    }
    
    @Override
    public boolean canMove() {
        return true;
    }
    
    @Override
    public String getStateName() {
        return "POWER_UP (" + remainingTurns + " tours restants)";
    }
    
    public int getRemainingTurns() {
        return remainingTurns;
    }
}