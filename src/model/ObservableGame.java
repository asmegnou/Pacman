package model;
public interface ObservableGame {
    public void addObserver(ObserverGame observerGame);
    public void removeObserver(ObserverGame observerGame);
    public void notifyObserversTurnChanged();
    public void notifyObserversGameOver();
    public void notifyObserversGameChanged();

    
}