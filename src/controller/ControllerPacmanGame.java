package controller;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import controller.command.InteractiveCommand;
import controller.command.LoadLayoutCommand;
import controller.command.QuitCommand;
import model.*;
import view.ViewCommand;
import view.ViewPacmanGame;

public class ControllerPacmanGame extends AbstractController {

    private static final int MAX_TURNS = 100;
    private static ControllerPacmanGame instance;
    private MoveStrategie selectedStrategy = new RandomMoveStrategie();

    private ViewPacmanGame viewGame;
    private ViewCommand viewCommand;
    private ClavierController clavierController; // AJOUTER CETTE LIGNE

    private ControllerPacmanGame(String layoutFile) {
        super(new PacmanGame(MAX_TURNS, layoutFile));

        getGame().init();
        PacmanGame pacmanGame = (PacmanGame) getGame();

        viewGame = new ViewPacmanGame(pacmanGame);
        viewCommand = new ViewCommand(this);

        getGame().addObserver(viewGame);
        getGame().addObserver(viewCommand);

        // === AJOUTER CES LIGNES : Attacher le clavier dès le début ===
        attachKeyboardController();
        
        viewGame.getLoadMenuItem().addActionListener(e ->
            new LoadLayoutCommand(pacmanGame).execute()
        );

        viewGame.getQuitItem().addActionListener(e ->
            new QuitCommand().execute()
        );

        viewGame.getInteractive().addActionListener(e ->
            new InteractiveCommand(this).execute()
        );

        System.out.println("Jeu initialisé avec le layout: " + layoutFile);
    }

    // === NOUVELLE MÉTHODE : Attacher le contrôleur clavier ===
    private void attachKeyboardController() {
        PacmanGame pacmanGame = (PacmanGame) getGame();
        
        // Créer le contrôleur clavier avec l'AgentManager ET le game
        clavierController = new ClavierController(pacmanGame.getAgentManager(), pacmanGame);
        
        var gamePanel = viewGame.getGamePanel();
        
        // Retirer les anciens KeyListeners (au cas où)
        for (java.awt.event.KeyListener kl : gamePanel.getKeyListeners()) {
            gamePanel.removeKeyListener(kl);
        }
        
        // Ajouter le nouveau contrôleur
        gamePanel.addKeyListener(clavierController);
        gamePanel.setFocusable(true);
        
        SwingUtilities.invokeLater(() -> {
            gamePanel.requestFocusInWindow();
            System.out.println("Focus mis sur le panel de jeu");
        });

        System.out.println("Contrôleur clavier attaché");
        System.out.println("=== COMMANDES DISPONIBLES ===");
        System.out.println("TAB : changer d'agent");
        System.out.println("SHIFT+TAB : agent précédent");
        System.out.println("1-9 : sélectionner agent directement");
        System.out.println("I : mode Interactive (mouvement continu)");
        System.out.println("R : mode Random");
        System.out.println("W : mode WallFollower");
        System.out.println("Flèches : définir direction (l'agent continue dans cette direction)");
        System.out.println("ESPACE : arrêter le mouvement");
        
        // Afficher l'état initial
        PacmanGame pg = (PacmanGame) getGame();
        System.out.println(">>> État initial: " + pg.getAgentManager().getStatus());
    }

    public static ControllerPacmanGame getInstance(String layoutFile) {
        if (instance == null) {
            instance = new ControllerPacmanGame(layoutFile);
        }
        return instance;
    }

    @Override
    public void restart() {
        System.out.println("=== RESTART appelé ===");
        
        // Sauvegarder si on était en mode interactif
        PacmanGame pacmanGame = (PacmanGame) getGame();
        boolean wasInteractive = false;
        for (Agent agent : pacmanGame.getAgents()) {
            if (agent.getStrategie() instanceof InteractiveStrategie) {
                wasInteractive = true;
                break;
            }
        }
        
        // Appeler le restart parent
        super.restart();
        
        // Si on était en mode interactif, remettre le focus
        if (wasInteractive && clavierController != null) {
            javax.swing.SwingUtilities.invokeLater(() -> {
                viewGame.getGamePanel().requestFocusInWindow();
                System.out.println("→ Focus restauré après restart (mode interactif)");
                System.out.println("→ Appuyez sur une flèche pour contrôler l'agent");
            });
        }
        
        System.out.println("=== RESTART terminé ===");
    }

    public void activateInteractiveMode() {
        PacmanGame model = (PacmanGame) getGame();
        
        // S'assurer que le clavier est bien attaché
        if (clavierController == null) {
            attachKeyboardController();
        }
        
        // Mettre le focus sur le panel
        SwingUtilities.invokeLater(() -> {
            viewGame.getGamePanel().requestFocusInWindow();
        });
        
        // MASQUER les contrôles Play/Pause/Step
        //viewCommand.hideGameControls();
        
        // S'assurer que tous les autres agents ont une stratégie automatique
        ensureOtherAgentsHaveStrategy(model);
        
        // Lancer le jeu automatiquement pour que les autres agents bougent
        if (!model.isRunning()) {
            this.play();
            System.out.println("→ Jeu lancé automatiquement pour les autres agents");
        }
        
        System.out.println("Mode interactif activé !");
        System.out.println("Appuyez sur 'I' pour contrôler un agent");
        System.out.println("Les autres agents continuent de bouger automatiquement");
    }
    
    /**
     * S'assurer que tous les agents sauf celui en mode interactif ont une stratégie automatique
     */
    private void ensureOtherAgentsHaveStrategy(PacmanGame model) {
        for (Agent agent : model.getAgents()) {
            // Ne pas toucher aux agents déjà en mode interactif
            if (!(agent.getStrategie() instanceof InteractiveStrategie)) {
                // Pacmans → WallFollower
                if (agent instanceof Pacman) {
                    agent.setStrategie(new WallFollowerStrategy());
                } 
                // Fantômes → Random
                else if (agent instanceof Fantome) {
                    agent.setStrategie(new RandomMoveStrategie());
                }
            }
        }
        System.out.println("✓ Stratégies automatiques assignées aux autres agents");
    }

    public MoveStrategie getSelectedStrategy() {
        return selectedStrategy;
    }

    public ViewPacmanGame getViewGame() {
        return viewGame;
    }

    public ViewCommand getViewCommand() {
        return viewCommand;
    }

    public void prepareAgents() {
        // Les agents ont déjà leurs stratégies par défaut
        System.out.println("Agents prêts");
    }

    @Override
    public void play() {
        prepareAgents();
        super.play();
    }
}