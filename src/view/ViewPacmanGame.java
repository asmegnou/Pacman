package view;
import javax.swing.JFrame;
import model.ObserverGame;
import model.PacmanGame;

public class ViewPacmanGame implements ObserverGame {

     private JFrame frame;
     private PanelPacmanGame panelPacmanGame;
     private PacmanGame pacmanGame;

     public ViewPacmanGame(PacmanGame pacmanGame) {
        this.pacmanGame = pacmanGame;
        frame = new JFrame("Pacman Game");
        frame.setSize(800, 800);
        panelPacmanGame = new PanelPacmanGame(pacmanGame.getMaze());
        frame.add(panelPacmanGame);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
