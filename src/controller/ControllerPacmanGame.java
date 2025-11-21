package controller;

import controller.command.LoadLayoutCommand;
import controller.command.QuitCommand;
import model.PacmanGame;
import view.ViewCommand;
import view.ViewPacmanGame;

public class ControllerPacmanGame extends AbstractController {

    private static final int MAX_TURNS = 100;

    // --- Singleton : instance unique ---
    private static ControllerPacmanGame instance;

    // --- Singleton : constructeur privé ---
    private ControllerPacmanGame(String layoutFile) {
        super(new PacmanGame(MAX_TURNS, layoutFile));

        // Initialiser le modèle
        getGame().init();

        // Créer les vues
        PacmanGame pacmanGame = (PacmanGame) getGame();
        ViewPacmanGame viewGame = new ViewPacmanGame(pacmanGame);
        ViewCommand viewCommand = new ViewCommand(this);

        // Ajouter les observateurs
        getGame().addObserver(viewGame);
        getGame().addObserver(viewCommand);

        // Associer les commandes
        viewGame.getLoadMenuItem().addActionListener(e ->
            new LoadLayoutCommand(pacmanGame).execute()
        );

        viewGame.getQuitItem().addActionListener(e ->
            new QuitCommand().execute()
        );

        System.out.println("Jeu initialisé avec le layout: " + layoutFile);
    }

    // --- Singleton : méthode d'accès ---
    public static ControllerPacmanGame getInstance(String layoutFile) {
        if (instance == null) {
            instance = new ControllerPacmanGame(layoutFile);
        }
        return instance;
    }
}
