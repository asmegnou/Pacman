package controller;
import model.Game;

public abstract class AbstractController {
   protected Game game;
    public AbstractController(Game game){
        this.game=game;
    }
    public void restart(){
        game.init();
        game.launch();
    }
    public void step(){
        game.step();
    }
    public void play(){
        game.launch();
    }
    public void pause(){
        game.pause();
    }
    public void setSpeed(double speed){
        game.setTime(  1000/(long)speed);
    }   

    protected Game getGame() {
        return game;
    }

    public void setGame(Game game){
        this.game=game;
    }


}
