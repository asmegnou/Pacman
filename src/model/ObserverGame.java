package model;
public interface ObserverGame {
    public void onTurnChanged(int turn);
    public void onGameOver();
    public void onGameChanged();
} 