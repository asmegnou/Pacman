package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.Action;

public class RandomMoveStrategie implements MoveStrategie {
    private Random random = new Random();

    @Override
    public int  choosenAction (Agent agent, Maze maze) {
        List<Integer> legalActions = new ArrayList<>();
        legalActions.add(Maze.NORTH);
        legalActions.add(Maze.EAST);
        legalActions.add(Maze.WEST);
        legalActions.add(Maze.SOUTH);
        int chosenAction = legalActions.get(random.nextInt(legalActions.size()));
        return chosenAction;
    }


    
}
