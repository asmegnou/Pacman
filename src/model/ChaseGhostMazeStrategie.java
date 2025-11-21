package model;
import java.util.List;

public class ChaseGhostMazeStrategie implements MoveStrategie {

    @Override
    public int getAction(Agent agent, Maze maze) {
        if (!(agent instanceof Pacman)) return -1;

        Pacman pacman = (Pacman) agent;
        PositionAgent pacPos = pacman.getPositionAgent();

        int closestDist = Integer.MAX_VALUE;
        PositionAgent target = null;

        // Chercher le fantôme le plus proche selon les positions du Maze
        for (PositionAgent ghostPos : maze.getGhosts_start()) {
            int dist = Math.abs(pacPos.getX() - ghostPos.getX()) + Math.abs(pacPos.getY() - ghostPos.getY());
            if (dist < closestDist) {
                closestDist = dist;
                target = ghostPos;
            }
        }

        if (target == null) return -1; // Aucun fantôme

        // Déplacer Pacman vers le fantôme
        int dx = target.getX() - pacPos.getX();
        int dy = target.getY() - pacPos.getY();

        // Priorité horizontal
        if (dx < 0 && pacman.isLegalMove(maze, Maze.WEST)) return Maze.WEST;
        if (dx > 0 && pacman.isLegalMove(maze, Maze.EAST)) return Maze.EAST;
        if (dy < 0 && pacman.isLegalMove(maze, Maze.NORTH)) return Maze.NORTH;
        if (dy > 0 && pacman.isLegalMove(maze, Maze.SOUTH)) return Maze.SOUTH;

        return -1; // Aucun mouvement légal disponible
    }
}
