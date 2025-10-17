package model;

import java.util.List;

public class PacmanGame extends Game {
    private Maze maze;
    private String layoutFile; 
    private List<Agent> agents ; 

    public PacmanGame(int maxTurns, String layoutFile) {
        super(maxTurns); 
        this.layoutFile=layoutFile;
        System.out.println("PacmanGame créé avec layout: " + layoutFile);
        this.agents = new java.util.ArrayList<>(); //initialiser la liste des agents
    }
    public Maze getMaze() {
        return maze;
    }

    public void setLayoutFile(String fileName){
        this.layoutFile=fileName;
        initializeGame();
        notifyObserversGameChanged(); //notifier que le labyrithe a changer

    }
    public void initializeGame() {
        

        
        System.out.println("Début de initializeGame()...");
        
        try {
           
                agents.clear(); //pour eviter de rajouter des nouveaux agent sur une liste deja existante 
            
            //chargement de labyrinth
            this.maze = new Maze( layoutFile);
            System.out.println("✓ Maze chargé avec succès: " + layoutFile);
            System.out.println("  Taille: " + maze.getSizeX() + "x" + maze.getSizeY());
            System.out.println("  Pacmans: " + maze.getPacman_start().size());
            System.out.println("  Fantômes: " + maze.getGhosts_start().size());
            
            //creation des Pacmans
            AgentFactory pacmanFactory = new PacmanFactory();
            for(PositionAgent pos : maze.getPacman_start()){
                agents.add(pacmanFactory.createAgent(pos));
                            System.out.println("la taille des agents: "+agents.size());

            }

            //creation des Fantomes 
            AgentFactory fantomFactory = new FantomFactory();
            for(PositionAgent pos : maze.getGhosts_start()){
                agents.add(fantomFactory.createAgent(pos));
            }
            
            System.out.println("### Tous les agents créer : "+ agents.size());
         
        } catch (Exception e) {
            System.err.println("✗ Erreur chargement " + layoutFile + ": " + e.getMessage());
            // Gestion d'erreur...
        }
        
        System.out.println("Fin de initializeGame()");

    }
    
    public Boolean gameContinue() {
        // to do 
        return true;
    }
    
    public void takeTurn() {
        // to do 
    }
    
    public void gameOver() {
        // to do 
    }
}