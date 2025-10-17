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


        public  Game(int maxTurn){
            this.maxTurn=maxTurn;
            this.isRunning=false; //au moment de la création le jeu ne tourne pas 
            this.time=500L; //par defaut on met le temps en 500 ms 
        }
      


        
        public void init(){
            this.turn=0;
            initializeGame();
            this.isRunning=true;
        }

        
        public void step(){
            if(gameContinue() & turn<this.maxTurn ){
                this.turn++;
                takeTurn();
                notifyObserversTurnChanged();
            }else{ //si le jeu est terminé
                isRunning=false;
                gameOver();   
                notifyObserversGameOver();
            }
            
        }
        
        public void pause(){
            this.isRunning=false;
        }
        
        public void run(){
            init();
            while(this.isRunning){
                step();
                try {
                    Thread.sleep(time); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }            }
        }
        public int getTurn(){
            return turn;
        }

        public void launch(){
            isRunning=true;
            thread = new Thread(this);
            thread.start();
        }

        //on donne la possibilité a l'utilisateur de definir le temps de pause entre chaque tour par defaut on a mis 500 ms
        public void setTime(Long time){
            this.time=time;
        }


        //observable 
        @Override
        public void addObserver (ObserverGame observerGame){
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
        public void notifyObserversGameOver(){
            for(ObserverGame obs : observers){
                obs.onGameOver();
            }
        }   
        @Override
        public void notifyObserversGameChanged(){
            for(ObserverGame obs : observers){
                obs.onGameChanged();
            }
        }   
        
    
        
        public abstract void initializeGame();
        public abstract Boolean gameContinue();
        public abstract void takeTurn();
        public abstract void gameOver();

}
