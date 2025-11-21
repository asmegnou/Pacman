package model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFileChooser;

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

            //les initialiser avec une strategie random
            MoveStrategie strategie = new RandomMoveStrategie();

            //creation des Pacmans
            AgentFactory pacmanFactory = new PacmanFactory();
            for(PositionAgent pos : maze.getPacman_start()){
                agents.add(pacmanFactory.createAgent(pos, strategie));
                System.out.println("la taille des agents: "+agents.size());

            }

            //creation des Fantomes 
            AgentFactory fantomFactory = new FantomFactory();
            for(PositionAgent pos : maze.getGhosts_start()){
                agents.add(fantomFactory.createAgent(pos, strategie));
            }
            
            System.out.println("### Tous les agents créer : "+ agents.size());
         
        } catch (Exception e) {
            System.err.println("✗ Erreur chargement " + layoutFile + ": " + e.getMessage());
            // Gestion d'erreur...
        }
        
        System.out.println("Fin de initializeGame()");

    }
    // Dans PacmanGame.java
    public void loadLayoutFromFile() {
        JFileChooser chooser = new JFileChooser("layouts/");
        int result = chooser.showOpenDialog(null);
        if(result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            this.setLayoutFile("layouts/" + file.getName());
            System.out.println("Layout chargé avec : " + file.getName());
        }
    }   

    
    
    @Override

    public Boolean gameContinue() {
        boolean pacmanAlive = false;
    
        // Vérifier s'il reste au moins un Pacman vivant
        for (Agent agent : agents) {
            if (agent instanceof Pacman && agent.isAlive()) {
                pacmanAlive = true;
                break;
            }
        }
    
        // Vérifier s'il reste des pac-gommes ou capsules
        boolean dotsRemaining = false;
        if (maze != null) {
            for (int x = 0; x < maze.getSizeX(); x++) {
                for (int y = 0; y < maze.getSizeY(); y++) {
                    if (maze.isFood(x, y) || maze.isCapsule(x, y)) {
                        dotsRemaining = true;
                        break;
                    }
                }
                if (dotsRemaining) break;
            }
        }
    
        // Le jeu continue seulement si un Pacman est vivant et qu'il reste des pac-gommes/capsules
        return pacmanAlive && dotsRemaining;
    }
    

    public void takeTurn() {

        //pour chaque agent on lui  fait choisi une action selon la strategie
        for (Agent agent: agents){
            int action = agent.getStrategie().getAction(agent, maze);
            //verifie  si l'action est legal
            if(agent.isLegalMove(maze, action)){ //alors appliquer l'action
                agent.moveAgent(maze, action);
                //verife que l'agent est un pacman si c'est le cas on verifie si'il y'a un pacgomme et le manger
                System.out.println("taille : "+ agents.size());
                agent.onPositionChanged(maze,agents);
                System.out.println("taille : "+ agents.size());
            }
            // Vérifier la fin de partie
        /*    if (!gameContinue()) {
                gameOver();
            }*/
            notifyObserversGameChanged();
        }
    }
  

    public ArrayList<PositionAgent> getCurrentPacmanPositions() {
        ArrayList<PositionAgent> positions = new ArrayList<>();
        for (Agent a : agents) {
            if (a instanceof Pacman && a.isAlive()) {
                positions.add(a.getPositionAgent());
            }
        }
        return positions;
    }

    public ArrayList<PositionAgent> getCurrentGhostPositions() {
        ArrayList<PositionAgent> positions = new ArrayList<>();
        for (Agent a : agents) {
            if (a instanceof Fantome && a.isAlive()) {
                positions.add(a.getPositionAgent());
            }
        }
        return positions;
    }


    public void gameOver() {
        System.out.println("je suis appeler");
    }
}