package view;
import javax.swing.JFrame;

import model.Maze;
import model.ObserverGame;
import model.PacmanGame;

public class ViewPacmanGame implements ObserverGame {

     private JFrame frame;
     private PanelPacmanGame panelPacmanGame;
     private PacmanGame pacmanGame;

     public ViewPacmanGame(PacmanGame pacmanGame) {

        this.pacmanGame = pacmanGame;
        frame = new JFrame("Pacman Game");
        
        Maze maze = pacmanGame.getMaze();
        int mazeWidth = maze.getSizeX();
        int mazeHeight = maze.getSizeY();
        
        // Taille de cellule en pixels
        int cellSize = 20; 
        
        // Calcul des dimensions de la fenêtre
        int windowWidth = mazeWidth * cellSize;
        int windowHeight = mazeHeight * cellSize;
        
        // Ajouter de l'espace pour la bordure et la barre de titre
        windowWidth += 20;
        windowHeight += 60;
        
        frame.setSize(windowWidth, windowHeight);
        panelPacmanGame = new PanelPacmanGame(maze);
        frame.add(panelPacmanGame);
        
        // Centrer la fenêtre
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void onTurnChanged(int turn){
            //to do 
    }
    @Override

    public void onGameOver(){
            //to do 
    }
}
