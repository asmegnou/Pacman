package model;

import java.util.List;

public class Fantome extends Agent {
    private int scaredTime =0;
    public Fantome(PositionAgent pos, MoveStrategie strategie){
        super(pos, strategie);
    }
    @Override
    public void onPositionChanged(Maze maze, List<Agent> allAgents) {
        // Ne fait rien pour l'instant
        update();
    }
    public void setScared(int duration){
        this.scaredTime=duration;
    }
    public boolean isScared(){
        return this.scaredTime>0;
    }
    public void update() {
    if (scaredTime > 0) {
        scaredTime--;
        System.out.println("👻 Fantôme scared: " + scaredTime + " tours restants");
        
        if (scaredTime == 0) {
            System.out.println("👻 Fantôme n'est PLUS effrayé !");
        }
    }
    
}
   public String getName(){
        return "Fantome";
    } 
}
