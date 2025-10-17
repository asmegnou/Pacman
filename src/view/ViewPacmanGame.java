package view;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import model.Maze;
import model.ObserverGame;
import model.PacmanGame;

import javax.swing.JFrame;

public class ViewPacmanGame implements ObserverGame {

     private JFrame frame;
     private PanelPacmanGame panelPacmanGame;
     private PacmanGame pacmanGame;
     private JMenuItem loadLayoutFileItem;
     private JMenuItem quitItem;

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
        //creation du menu 
        JMenuBar menuBar= new JMenuBar();
        JMenu menuFile= new JMenu("Menu");
        loadLayoutFileItem = new JMenuItem("charger un layout...");
        quitItem = new JMenuItem("Quitter");
        
        menuFile.add(loadLayoutFileItem);
        menuFile.addSeparator();

        menuFile.add(quitItem);
        menuBar.add(menuFile);


        frame.setJMenuBar(menuBar);


        panelPacmanGame = new PanelPacmanGame(maze);
        frame.add(panelPacmanGame);
        
        // Centrer la fenêtre
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
    public JMenuItem getLoadMenuItem() {
        return loadLayoutFileItem;
    }

    public JMenuItem getQuitItem() {
        return quitItem;
    }

    @Override
    public void onTurnChanged(int turn){
            //to do 
    }
    @Override

    public void onGameOver(){
            //to do 
    }
    @Override
    public void onGameChanged(){
        //Recharger le nouveau maze
        panelPacmanGame.setMaze(pacmanGame.getMaze());
        panelPacmanGame.repaint();
        //mettre a jour la position des agents 
        panelPacmanGame.setPacmans_pos(pacmanGame.getMaze().getPacman_start());
        panelPacmanGame.setGhosts_pos(pacmanGame.getMaze().getGhosts_start());
        //redimentionner la feuntre :
        redimentionner();

        

    }
    private void redimentionner(){
        Maze maze = pacmanGame.getMaze();
        int mazeWidth = maze.getSizeX();
        int mazeHeight = maze.getSizeY();
        int cellSize = 20; 
        
        // Calcul des dimensions de la fenêtre
        int windowWidth = mazeWidth * cellSize;
        int windowHeight = mazeHeight * cellSize;
        
        // Ajouter de l'espace pour la bordure et la barre de titre
        windowWidth += 20;
        windowHeight += 60;
        
        frame.setSize(windowWidth, windowHeight);
        frame.setLocationRelativeTo(null);

    }
}
