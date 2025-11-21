package model;
import java.util.List;

public interface PacmanState {
    /**
     * Gère le comportement lors d'une collision avec un fantôme
     * @return points gagnés (0 si mort, 200 si fantôme mangé)
     */
    void handleGhostCollision(Pacman pacman, Fantome ghost);
    
    /**
     * Gère la consommation d'une capsule
     */
    void consumeCapsule(Pacman pacman, List<Agent> allAgents);
    
    /**
     * Met à jour l'état (par exemple décrémenter le timer de power-up)
     */
    void update(Pacman pacman);
    
    /**
     * Vérifie si Pacman peut se déplacer dans cet état
     */
    boolean canMove();
    
    /**
     * Retourne le nom de l'état (pour debug/affichage)
     */
    String getStateName();
}