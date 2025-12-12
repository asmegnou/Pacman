package controller;
import model.SimpleGame;
import view.ViewCommand;
import view.ViewSimpleGame;

public class ControllerSimpleGame  extends AbstractController{
    public ControllerSimpleGame(){
        super(new SimpleGame(10));
        
        // Crée et affiche la fenêtre d'affichage du jeu
        ViewSimpleGame viewGame = new ViewSimpleGame();

        // Crée et affiche la fenêtre des commandes
        ViewCommand viewCommand = new ViewCommand(this);
        this.getGame().addObserver(viewGame);
        this.getGame().addObserver(viewCommand);

    }
    @Override
    public void prepareAgents(){ //ne fait rien ici 
    }
}
