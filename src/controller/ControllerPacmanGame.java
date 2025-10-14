package controller;

import model.PacmanGame;
import view.ViewCommand;
import view.ViewPacmanGame;

public class ControllerPacmanGame extends AbstractController {
    
    private static final int MAX_TURNS = 10;
    
    public ControllerPacmanGame(String layoutFile) {

        
       super(new PacmanGame(MAX_TURNS, layoutFile));

        //initialiser le model
         getGame().init();
        //creer les vues 
         PacmanGame pacmanGame = (PacmanGame) getGame();
        ViewPacmanGame viewGame = new ViewPacmanGame(pacmanGame);
        //ViewCommand viewCommand = new ViewCommand(this, getGame());
        
        // Ajouter les observateurs
        getGame().addObserver(viewGame);
       // getGame().addObserver(viewCommand);
        
        System.out.println("Jeu initialisé avec le layout: " + layoutFile);
    }
}
    
    