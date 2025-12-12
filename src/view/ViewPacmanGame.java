package view;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Maze;
import model.ObserverGame;
import model.PacmanGame;
import model.PositionAgent;


public class ViewPacmanGame implements ObserverGame {

     private JFrame frame;
     private PanelPacmanGame panelPacmanGame;
     private PacmanGame pacmanGame;
     private JMenuItem loadLayoutFileItem;
     private JMenuItem quitItem;
     private JMenuItem interactiveItem;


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
        interactiveItem = new JMenuItem("Mode intéractive");
        menuFile.add(loadLayoutFileItem);
        menuFile.addSeparator();

        menuFile.add(quitItem);
        menuFile.add(interactiveItem);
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

    public JMenuItem getInteractive(){
        return interactiveItem;
    }
    @Override
    public void onTurnChanged(int turn){
        // Afficher les positions dans la console
        System.out.println("===== TOUR " + turn + " =====");

        for (PositionAgent p : pacmanGame.getCurrentPacmanPositions()) {
            System.out.println("PACMAN -> x=" + p.getX() + ", y=" + p.getY());
        }

        for (PositionAgent g : pacmanGame.getCurrentGhostPositions()) {
            System.out.println("GHOST -> x=" + g.getX() + ", y=" + g.getY());
     }

    }
    
    @Override

    public void onGameOver() {
      SwingUtilities.invokeLater(() -> {
        JOptionPane.showMessageDialog(frame, "GAME OVER!");
    });
    }

    @Override
    public void update() {
        panelPacmanGame.setMaze(pacmanGame.getMaze());

        // METTRE LES POSITIONS ACTUELLES !
        panelPacmanGame.setPacmans_pos(pacmanGame.getCurrentPacmanPositions());
        panelPacmanGame.setGhosts_pos(pacmanGame.getCurrentGhostPositions());

        redimentionner();
        panelPacmanGame.repaint();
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
    public PanelPacmanGame getGamePanel() {
        return panelPacmanGame;
    }
   
}
