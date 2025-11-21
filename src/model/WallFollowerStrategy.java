package model;
//une strategie qui nous permet de de suivre les murs : utile pour expolorer le labyrith
public class WallFollowerStrategy implements MoveStrategie {
    private int lastAgentAction = AgentAction.NORTH;
    
    @Override
    public int getAction(Agent agent, Maze maze){
        // Essayer de tourner à droite d'abord
        int rightAgentAction = turnRight(lastAgentAction);
        if (agent.isLegalMove(maze, rightAgentAction)) {
            lastAgentAction = rightAgentAction;
            return rightAgentAction;
        }
        
        // Sinon continuer tout droit
        if (agent.isLegalMove(maze, lastAgentAction)) {
            return lastAgentAction;
        }
        
        // Sinon tourner à gauche
        int leftAgentAction = turnLeft(lastAgentAction);
        if (agent.isLegalMove(maze, leftAgentAction)) {
            lastAgentAction = leftAgentAction;
            return leftAgentAction;
        }
        
        // Sinon faire demi-tour
        lastAgentAction = turnAround(lastAgentAction);
        return lastAgentAction;
    }
    
    private int turnRight(int agentaction) {
        switch(agentaction) {
            case AgentAction.NORTH: return AgentAction.EAST;
            case AgentAction.EAST: return AgentAction.SOUTH;
            case AgentAction.SOUTH: return AgentAction.WEST;
            case AgentAction.WEST: return AgentAction.NORTH;
            default: return AgentAction.NORTH;
        }
         
    }
    
    private int turnLeft(int agentaction) {
        switch(agentaction) {
            case AgentAction.NORTH: return AgentAction.WEST;
            case AgentAction.WEST: return AgentAction.SOUTH;
            case AgentAction.SOUTH: return AgentAction.EAST;
            case AgentAction.EAST: return AgentAction.NORTH;
            default: return AgentAction.NORTH;
        }
    }
    
    private int turnAround(int agentaction) {
        switch(agentaction) {
            case AgentAction.NORTH: return AgentAction.SOUTH;
            case AgentAction.SOUTH: return AgentAction.NORTH;
            case AgentAction.EAST: return AgentAction.WEST;
            case AgentAction.WEST: return AgentAction.EAST;
            default: return AgentAction.NORTH;
        }
    }
}