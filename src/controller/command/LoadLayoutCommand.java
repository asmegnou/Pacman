package controller.command;

import model.PacmanGame;
import javax.swing.JFileChooser;
import java.io.File;

public class LoadLayoutCommand implements Command{
    private PacmanGame game ;
    public LoadLayoutCommand(PacmanGame game){
        this.game=game;
    }

    //laisser le choix libre au joueur de choisir le fichier 
    public void execute(){
        game.loadLayoutFromFile();

    }
}
