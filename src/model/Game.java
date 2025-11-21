package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Game implements Runnable, ObservableGame {
    private int turn;
    private int maxTurn;
    private Boolean isRunning;
    private Thread thread;
    private Long time;
    private List<ObserverGame> observers = new ArrayList<>();

    private boolean gameOverCalled=false;

    public Game(int maxTurn){
        this.maxTurn = maxTurn;
        this.isRunning = false;
        this.time = 500L;
    }

    public void init(){
        this.turn = 0;
        gameOverCalled=false;
        initializeGame();
    }

    public void step(){
        if(gameContinue() && turn < this.maxTurn){
            this.turn++;
            takeTurn();
            notifyObserversTurnChanged();
        } else {
            if(!gameOverCalled){
                gameOverCalled=true;
                isRunning = false;
                gameOver();
                notifyObserversGameOver();
            } 
        }
    }

    public void pause(){
        this.isRunning = false;
    }
    
    // NOUVELLE MÉTHODE pour reprendre
    public void resume(){
        if(!isRunning && (thread == null || !thread.isAlive())){
            isRunning = true;
            thread = new Thread(this);
            thread.start();
        } else {
            isRunning = true;
        }
    }

    public void run(){
        while(this.isRunning){
            step();
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public int getTurn(){
        return turn;
    }

    public void launch(){
        isRunning = true;
        thread = new Thread(this);
        thread.start();
    }

    public void setTime(Long time){
        this.time = time;
    }

    public boolean isRunning() {
        return isRunning;
    }

    // Observable methods 
    @Override
    public void addObserver(ObserverGame observerGame){
        observers.add(observerGame);
    }

    @Override
    public void removeObserver(ObserverGame observerGame){
        observers.remove(observerGame);
    }

    @Override
    public void notifyObserversTurnChanged(){
        for(ObserverGame obs : observers){
            obs.onTurnChanged(turn);
        }
    }

    @Override
   public void notifyObserversGameOver() {
    for (ObserverGame obs : observers) {
        obs.onGameOver();
    }
}

    @Override
    public void notifyObserversGameChanged(){
        for(ObserverGame obs : observers){
            obs.update();
        }
    }

    public abstract void initializeGame();
    public abstract Boolean gameContinue();
    public abstract void takeTurn();
    public abstract void gameOver();
}