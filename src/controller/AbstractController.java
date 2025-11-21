package controller;
import model.Game;
import view.ViewPacmanGame;

public abstract class AbstractController {
   protected Game game;
    public AbstractController(Game game){
        this.game=game;
    }
    public void restart(){
        game.pause();  // Arrête le thread en cours si il existe
        try {
            Thread.sleep(100);  // Petite pause pour que le thread se termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        game.init();
        game.launch();
    }
    public void step(){
        game.step();
    }
    public void play(){
        // Si le jeu n'a jamais été lancé, on l'initialise
        if(game.getTurn() == 0 && !game.isRunning()){
            game.init();
        }
        game.resume();    
    }

    public void pause(){
        game.pause();
    }
    public void setSpeed(double speed){
        if(speed <= 0) speed = 0.5;  // Éviter division par zéro
        long delay = (long)(1000 / speed);  // 1000ms divisé par tours/seconde
        game.setTime(delay);

    }   

    protected Game getGame() {
        return game;
    }

    public void setGame(Game game){
        this.game=game;
    }


}
