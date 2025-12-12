package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire des agents pour la sélection et l'application de stratégies.
 * Permet de sélectionner un agent spécifique et de lui appliquer une stratégie.
 */
public class AgentManager {
    private List<Agent> agents;
    private Agent selectedAgent;

    public AgentManager() {
        this.agents = new ArrayList<>();
        this.selectedAgent = null;
    }

    public AgentManager(List<Agent> agents) {
        this.agents = new ArrayList<>(agents);
        this.selectedAgent = agents.isEmpty() ? null : agents.get(0);
    }

  
    public void addAgent(Agent agent) {
        agents.add(agent);
        if (selectedAgent == null) {
            selectedAgent = agent;
        }
    }


    public void selectAgent(int index) {
        if (index >= 0 && index < agents.size()) {
            selectedAgent = agents.get(index);
            System.out.println("Agent sélectionné: " + selectedAgent.getName() + " (index " + index + ")");
        } else {
            System.out.println("Index invalide: " + index);
        }
    }

   
    public void selectNextAgent() {
        if (agents.isEmpty()) return;
        
        int currentIndex = agents.indexOf(selectedAgent);
        int nextIndex = (currentIndex + 1) % agents.size();
        selectedAgent = agents.get(nextIndex);
        System.out.println("Agent suivant sélectionné: " + selectedAgent.getName());
    }

  
    public void selectPreviousAgent() {
        if (agents.isEmpty()) return;
        
        int currentIndex = agents.indexOf(selectedAgent);
        int prevIndex = (currentIndex - 1 + agents.size()) % agents.size();
        selectedAgent = agents.get(prevIndex);
        System.out.println("Agent précédent sélectionné: " + selectedAgent.getName());
    }

  
    public void applyStrategyToSelected(MoveStrategie strategy) {
        if (selectedAgent != null) {
            selectedAgent.setStrategie(strategy);
            System.out.println("Stratégie appliquée à " + selectedAgent.getName());
        } else {
            System.out.println("Aucun agent sélectionné");
        }
    }

    
    public Agent getSelectedAgent() {
        return selectedAgent;
    }

  
    public List<Agent> getAllAgents() {
        return new ArrayList<>(agents);
    }

 
    public int getAgentCount() {
        return agents.size();
    }

   
    public int getSelectedAgentIndex() {
        return agents.indexOf(selectedAgent);
    }

   
    public boolean hasSelectedAgent() {
        return selectedAgent != null;
    }

    
    public void clear() {
        agents.clear();
        selectedAgent = null;
    }

    
    public String[] getAgentNames() {
        String[] names = new String[agents.size()];
        for (int i = 0; i < agents.size(); i++) {
            Agent agent = agents.get(i);
            String type = agent instanceof Pacman ? "Pacman" : "Fantôme";
            names[i] = type + " " + agent.getName() + " (index " + i + ")";
        }
        return names;
    }

   
    public String getStatus() {
        if (selectedAgent == null) {
            return "Aucun agent sélectionné";
        }
        int index = getSelectedAgentIndex();
        return "Agent sélectionné: " + selectedAgent.getName() + 
               " (index " + index + "/" + (agents.size() - 1) + ")";
    }

    public void removeAgent(Agent agent) {
        // Si c'est l'agent sélectionné, sélectionner un autre
        if (selectedAgent == agent) {
            int index = agents.indexOf(agent);
            agents.remove(agent);
            
            // Sélectionner l'agent suivant s'il existe
            if (!agents.isEmpty()) {
                int newIndex = Math.min(index, agents.size() - 1);
                selectedAgent = agents.get(newIndex);
                System.out.println("Agent mort retiré. Nouvel agent sélectionné: " + selectedAgent.getName());
            } else {
                selectedAgent = null;
                System.out.println("Plus aucun agent disponible");
            }
        } else {
            agents.remove(agent);
            System.out.println("Agent retiré de AgentManager: " + agent.getName());
        }
    }
}