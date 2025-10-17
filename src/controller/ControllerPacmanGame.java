package controller;

import controller.command.LoadLayoutCommand;
import controller.command.QuitCommand;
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
        ViewCommand viewCommand = new ViewCommand(this);
        
        // Ajouter les observateurs
        getGame().addObserver(viewGame);
        getGame().addObserver(viewCommand);        

        viewGame.getLoadMenuItem().addActionListener(e->{
            new LoadLayoutCommand(pacmanGame).execute();
        });
      
        viewGame.getQuitItem().addActionListener(e -> new QuitCommand().execute());

        System.out.println("Jeu initialisé avec le layout: " + layoutFile);
    }
}
    
    