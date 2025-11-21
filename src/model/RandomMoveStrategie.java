package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomMoveStrategie implements MoveStrategie {
    private Random random = new Random();
    
    @Override
    public int getAction(Agent agent, Maze maze) {
        List<Integer> legalActions = new ArrayList<>();
        
        int[] allDirections = {AgentAction.NORTH, AgentAction.SOUTH, 
                               AgentAction.EAST, AgentAction.WEST};
        
        PositionAgent current = agent.getPositionAgent();
        PositionAgent previous = agent.getPreviousPosition();
        
        // Vérifier chaque direction
        for (int dir : allDirections) {
            // 1. Vérifier si le mouvement est légal dans le labyrinthe
            if (!agent.isLegalMove(maze, dir)) {
                continue;  // Mur ou hors limites
            }
            
            // 2. Calculer la nouvelle position
            int nx = current.getX();
            int ny = current.getY();
            switch(dir) {
                case AgentAction.NORTH: ny--; break;
                case AgentAction.SOUTH: ny++; break;
                case AgentAction.EAST:  nx++; break;
                case AgentAction.WEST:  nx--; break;
            }
            
            // 3. Éviter de revenir en arrière (optionnel)
            if (previous != null && previous.getX() == nx && previous.getY() == ny) {
                continue;  // Cette direction ramène à la position précédente
            }
            
            legalActions.add(dir);
        }
        
        // Si aucun mouvement n'est possible (coincé), rester sur place
        if (legalActions.isEmpty()) {
            return AgentAction.STOP;  // ou retourner une direction par défaut
        }
        
        // Choisir aléatoirement parmi les mouvements légaux
        return legalActions.get(random.nextInt(legalActions.size()));
    }
}