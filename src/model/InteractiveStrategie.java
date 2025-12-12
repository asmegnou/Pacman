package model;

/**
 * Stratégie interactive avec mouvement CONTINU.
 * L'agent continue d'avancer dans la direction donnée jusqu'à :
 * - Changement de direction (nouvelle touche)
 * - Touche ESPACE pour arrêter
 */
public class InteractiveStrategie implements MoveStrategie {

    private int currentDirection = AgentAction.STOP;

    /**
     * Définir une nouvelle direction (appelé par le KeyListener)
     */
    public void setNextMove(int direction) {
        this.currentDirection = direction;
        System.out.println("→ Direction changée : " + getDirectionName(direction));
    }

    /**
     * Arrêter le mouvement
     */
    public void stop() {
        this.currentDirection = AgentAction.STOP;
        System.out.println("→ Agent arrêté");
    }

    /**
     * Retourne toujours la direction courante (mouvement continu)
     */
    @Override
    public int getAction(Agent agent, Maze maze) {
        // Continue dans la direction actuelle
        return currentDirection;
    }

    /**
     * Retourne la direction actuelle (pour debug)
     */
    public int getCurrentDirection() {
        return currentDirection;
    }

    private String getDirectionName(int direction) {
        return switch (direction) {
            case AgentAction.NORTH -> "HAUT ↑";
            case AgentAction.SOUTH -> "BAS ↓";
            case AgentAction.EAST -> "DROITE →";
            case AgentAction.WEST -> "GAUCHE ←";
            default -> "INCONNUE";
        };
    }
    
    public void reset() {
        this.currentDirection = AgentAction.STOP;
    }
}
