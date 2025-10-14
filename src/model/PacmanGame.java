package model;

public class PacmanGame extends Game {
    private Maze maze;
    private String layoutFile; 

    public PacmanGame(int maxTurns, String layoutFile) {
        super(maxTurns); 
        this.layoutFile=layoutFile;
        System.out.println("PacmanGame créé avec layout: " + layoutFile);
    }
    public Maze getMaze() {
        return maze;
    }

    public void initializeGame() {

        System.out.println("Début de initializeGame()...");
        
        try {
            this.maze = new Maze( layoutFile);
            System.out.println("✓ Maze chargé avec succès: " + layoutFile);
            System.out.println("  Taille: " + maze.getSizeX() + "x" + maze.getSizeY());
            System.out.println("  Pacmans: " + maze.getPacman_start().size());
            System.out.println("  Fantômes: " + maze.getGhosts_start().size());
            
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