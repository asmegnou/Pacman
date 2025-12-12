package controller;
import model.Game;
import view.ViewPacmanGame;

public abstract class AbstractController {
    protected Game game;
    
    public AbstractController(Game game){
        this.game=game;
    }
    
    public void restart(){
        game.pause();
        try {
            Thread.sleep(100);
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
        
        // Juste reprendre le jeu
        game.resume();    
    }

    public void pause(){
        game.pause();
    }
    
    public void setSpeed(double speed){
        if(speed <= 0) speed = 0.5;
        long delay = (long)(1000 / speed);
        game.setTime(delay);
    }   

    protected Game getGame() {
        return game;
    }

    public void setGame(Game game){
        this.game=game;
    }

    abstract public void prepareAgents();
}