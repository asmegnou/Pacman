package model;

public interface MoveStrategie {
  //une methode qui retourn la direction a choisir
  int choosenAction(Agent agent, Maze maze);   
} 