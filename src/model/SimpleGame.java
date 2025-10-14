package model;

public class SimpleGame extends Game{
    
        public SimpleGame(int maxTurn){
            super(maxTurn);
        }
        public Boolean gameContinue(){
            System.out.println("le Jeu continue");
            return true;
        }
        public void takeTurn(){
            System.out.println("Tour " + Integer.toString(getTurn()) +" du jeu en cours");
        }
        public void gameOver(){
            System.out.println("game over (×_×)");
        }

        public void initializeGame(){
            System.out.println("jeu initialisé");
        }
}
