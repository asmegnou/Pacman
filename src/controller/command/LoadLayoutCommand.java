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
        JFileChooser chooser = new JFileChooser("layouts/");
        int result = chooser.showOpenDialog(null);
        if(result==JFileChooser.APPROVE_OPTION){
            File file= chooser.getSelectedFile();
            game.setLayoutFile("layouts/"+file.getName());
            System.out.println("layout chargé avec :"+file.getName());
        }

    }
}
