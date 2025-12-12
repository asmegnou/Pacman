package model;

import java.util.List;

public abstract class Agent {
    private PositionAgent positionAgent;
    private PositionAgent previousPosition;
    private MoveStrategie strategie;
    private boolean alive = true; 
    public Agent(PositionAgent pos, MoveStrategie strategie){
        this.positionAgent=pos;
        this.strategie=strategie;
    }
    public PositionAgent getPositionAgent(){
        return positionAgent;
    }
    public MoveStrategie getStrategie(){
        return strategie;
    }
    public boolean isLegalMove(Maze maze, int direction){
        PositionAgent position = this.getPositionAgent();
        int x =position.getX();
        int y =position.getY();
        
        if (direction == Maze.NORTH) { //je n'ai pas pu mettre un switch car il attend une expression constante ce qui n'est pas le cas des Maze.NORTH..
          y -= 1;
        } else if (direction == Maze.SOUTH) {
            y += 1;
        } else if (direction == Maze.EAST) {
            x += 1;
        } else if (direction == Maze.WEST) {
            x -= 1;
        }

        //verifier si la position  n'est pas dans la borne du maze
        if(x<0  || x>maze.getSizeX() || y<0 || y> maze.getSizeY() ){
            return false;
        }
        //verifier qu'il n'y a pas de mur dans la nouvel case 
        return !maze.isWall(x, y);
    }
    public void setStrategie(MoveStrategie strategie){
        this.strategie=strategie;
    }
    public void performeMove(Maze maze){
        int action = strategie.getAction(this, maze);
        moveAgent(maze, action);
    }

public void moveAgent(Maze maze, int direction){
    if(!this.isLegalMove(maze, direction)){
        System.out.println("###le movement est interdit");
        return;
    }

    // Sauvegarder la position précédente
    if (this.positionAgent != null) {
        this.previousPosition = new PositionAgent(
            positionAgent.getX(),
            positionAgent.getY(),
            positionAgent.getDir()
        );
    }

    // Déplacer
    PositionAgent position = this.getPositionAgent();
    if (direction == Maze.NORTH) {
        position.setY(position.getY() - 1);
    } else if (direction == Maze.SOUTH) {
        position.setY(position.getY() + 1);
    } else if (direction == Maze.EAST) {
        position.setX(position.getX() + 1);
    } else if (direction == Maze.WEST) {
        position.setX(position.getX() - 1);
    }
    position.setDir(direction);
}
    public boolean isAlive(){
        return alive;
    }
    public void die(){
        alive=false;
    }

    public PositionAgent getPreviousPosition() {
        return previousPosition;
    }

    public void setPreviousPosition(PositionAgent pos) {
        this.previousPosition = pos;
    }

    public abstract void onPositionChanged(Maze maze, List<Agent> allAgents);

    public abstract String getName();
}
