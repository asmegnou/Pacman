package model;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JFileChooser;

public class PacmanGame extends Game {
    private Maze maze;
    private String layoutFile; 
    private List<Agent> agents ; 
    private AgentManager agentManager;
    private boolean gameOver = false;

    public boolean isGameOver() {
        return gameOver;
    }
    public void setGameOver(boolean value) {
        this.gameOver = value;
    }


    public PacmanGame(int maxTurns, String layoutFile) {
        super(maxTurns); 
        this.layoutFile = layoutFile;
        this.agents = new ArrayList<>();
        this.agentManager = new AgentManager();
        System.out.println("PacmanGame créé avec layout: " + layoutFile);
        // Initialiser le jeu dès la création
        initializeGame();
    }
    
    public Maze getMaze() {
        return maze;
    }
    
    public void setLayoutFile(String fileName) {
        this.layoutFile = fileName;
        initializeGame();
        notifyObserversGameChanged();
    }
    
    public void loadLayoutFromFile() {
        JFileChooser chooser = new JFileChooser("layouts/");
        int result = chooser.showOpenDialog(null);
        if(result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            this.setLayoutFile("layouts/" + file.getName());
            System.out.println("Layout chargé : " + file.getName());
        }
    }
    
    public void initializeGame() {
        System.out.println("Début de initializeGame()...");
        try {
            // Sauvegarder les stratégies actuelles avant de réinitialiser
            Map<Integer, MoveStrategie> savedStrategies = new HashMap<>();
            if (agents != null) {
                for (int i = 0; i < agents.size(); i++) {
                    savedStrategies.put(i, agents.get(i).getStrategie());
                }
            }
            
            boolean isFirstInit = (agents == null || agents.isEmpty());
            
            if (agents == null) {
                agents = new ArrayList<>();
            } else {
                agents.clear();
            }
            
            if (isFirstInit) {
                agentManager.clear();
            }

            // Charger le labyrinthe
            this.maze = new Maze(layoutFile);
            System.out.println("✓ Maze chargé : " + layoutFile);
            System.out.println("  Taille: " + maze.getSizeX() + "x" + maze.getSizeY());
            System.out.println("  Pacmans: " + maze.getPacman_start().size());
            System.out.println("  Fantômes: " + maze.getGhosts_start().size());

            // --- Création des Pacmans ---
            AgentFactory pacmanFactory = new PacmanFactory();
            int agentIndex = 0;
            
            for (PositionAgent pos : maze.getPacman_start()) {
                MoveStrategie strategie;
                if (savedStrategies.containsKey(agentIndex)) {
                    strategie = savedStrategies.get(agentIndex);
                    // Réinitialiser si c'est une stratégie interactive
                    if (strategie instanceof InteractiveStrategie) {
                        ((InteractiveStrategie) strategie).reset();
                        System.out.println("→ Stratégie Interactive réinitialisée pour l'agent " + agentIndex);
                    }
                } else {
                    strategie = new WallFollowerStrategy();
                }
                
                Agent agent = pacmanFactory.createAgent(pos, strategie);
                agents.add(agent);
                
                if (isFirstInit) {
                    agentManager.addAgent(agent);
                }
                agentIndex++;
            }

            // --- Création des Fantômes ---
            AgentFactory fantomFactory = new FantomFactory();
            for (PositionAgent pos : maze.getGhosts_start()) {
                MoveStrategie strategie;
                if (savedStrategies.containsKey(agentIndex)) {
                    strategie = savedStrategies.get(agentIndex);
                } else {
                    strategie = new RandomMoveStrategie();
                }
                
                Agent agent = fantomFactory.createAgent(pos, strategie);
                agents.add(agent);
                
                if (isFirstInit) {
                    agentManager.addAgent(agent);
                }
                agentIndex++;
            }

            // Mettre à jour les références dans l'AgentManager si ce n'est pas la première init
            if (!isFirstInit) {
                updateAgentManagerReferences();
            }

            System.out.println("### Tous les agents créés : " + agents.size());

        } catch (Exception e) {
            System.err.println("Erreur chargement " + layoutFile + ": " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Fin de initializeGame()");
    }

    private void updateAgentManagerReferences() {
        System.out.println("=== Mise à jour AgentManager ===");

        // Sauvegarder l'état de sélection et les stratégies
        int selectedIndex = agentManager.getSelectedAgentIndex();
        System.out.println("Index sélectionné avant mise à jour : " + selectedIndex);
        
        // Vérifier que nous avons le même nombre d'agents
        List<Agent> oldAgents = new ArrayList<>(agentManager.getAllAgents());
        
        if (oldAgents.size() != agents.size()) {
            System.out.println("ATTENTION: Nombre différent d'agents! Ancien=" + oldAgents.size() + ", Nouveau=" + agents.size());
        }
        
        // Recréer l'AgentManager avec les nouveaux agents
        agentManager.clear();
        
        for (int i = 0; i < agents.size(); i++) {
            Agent newAgent = agents.get(i);
            
            // Essayer de conserver la stratégie si possible
            if (i < oldAgents.size()) {
                Agent oldAgent = oldAgents.get(i);
                MoveStrategie oldStrat = oldAgent.getStrategie();
                
                // Conserver la stratégie de l'ancien agent
                newAgent.setStrategie(oldStrat);
                
                // Si c'est une stratégie interactive, la réinitialiser
                if (oldStrat instanceof InteractiveStrategie) {
                    ((InteractiveStrategie) oldStrat).reset();
                    System.out.println("  → Stratégie Interactive RESET pour agent " + i);
                }
            }
            
            agentManager.addAgent(newAgent);
        }

        // Restaurer la sélection si possible
        if (selectedIndex >= 0 && selectedIndex < agents.size()) {
            agentManager.selectAgent(selectedIndex);
            System.out.println("Sélection restaurée : agent " + selectedIndex);
            System.out.println("Stratégie de l'agent sélectionné : " + 
                             agents.get(selectedIndex).getStrategie().getClass().getSimpleName());
        } else if (selectedIndex >= agents.size() && !agents.isEmpty()) {
            // Sélectionner le dernier agent si l'index précédent est trop grand
            agentManager.selectAgent(agents.size() - 1);
            System.out.println("Sélection ajustée au dernier agent : " + (agents.size() - 1));
        }

        System.out.println("=== Fin mise à jour AgentManager ===");
    }
    
    public AgentManager getAgentManager() {
        return agentManager;
    }
    
    @Override
    public Boolean gameContinue() {
        // Vérifier s'il reste au moins un Pacman vivant
        boolean pacmanAlive = false;
        for (Agent agent : agents) {
            if (agent instanceof Pacman && agent.isAlive()) {
                pacmanAlive = true;
                break;
            }
        }
        
        if (!pacmanAlive) {
            System.out.println("Game Over: Plus aucun Pacman vivant!");
            return false;
        }

        // Vérifier s'il reste des pac-gommes ou capsules
        boolean dotsRemaining = false;
        if (maze != null) {
            for (int x = 0; x < maze.getSizeX(); x++) {
                for (int y = 0; y < maze.getSizeY(); y++) {
                    if (maze.isFood(x, y) || maze.isCapsule(x, y)) {
                        dotsRemaining = true;
                        break;
                    }
                }
                if (dotsRemaining) break;
            }
        }
        
        if (!dotsRemaining) {
            System.out.println("Victoire! Toutes les pac-gommes mangées!");
        }

        // Le jeu continue seulement si un Pacman est vivant et qu'il reste des pac-gommes/capsules
        return dotsRemaining;
    }
    
    @Override
    public void takeTurn() {
        if (gameOver) {
            System.out.println("⚠️ takeTurn() ignoré : GAME OVER");
            return;
        }

        System.out.println("=== Tour " + getTurn() + " ===");

        // Phase 1 : Tous les agents vivants effectuent leur déplacement (si possible)
        List<Agent> agentsCopy = new ArrayList<>(agents);
        for (Agent agent : agentsCopy) {
            if (!agent.isAlive()) continue;

            try {
                int action = agent.getStrategie().getAction(agent, maze);

                if (agent.isLegalMove(maze, action)) {
                    agent.moveAgent(maze, action);
                    // garder onPositionChanged pour nourriture/capsule uniquement (mais sans collision fantôme)
                    agent.onPositionChanged(maze, agents);
                } else {
                    System.out.println(agent.getName() + ": mouvement illégal " + action);
                }
            } catch (Exception e) {
                System.err.println("Erreur lors du déplacement de " + agent.getName() + ": " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Phase 2 : Résolution centralisée des collisions (case par case)
        resolveCollisions();

        // Phase 3 : Nettoyage des agents morts
        List<Agent> deadAgents = new ArrayList<>();
        for (Agent agent : agents) {
            if (!agent.isAlive()) deadAgents.add(agent);
        }
        if (!deadAgents.isEmpty()) {
            System.out.println("=== Nettoyage des agents morts ===");
            for (Agent dead : deadAgents) {
                System.out.println("Retrait de " + dead.getName());
                agents.remove(dead);
                agentManager.removeAgent(dead);
            }
        }

        // Notifier les observateurs
        notifyObserversGameChanged();

        // Vérifier si le jeu est terminé après résolution
        if (!gameContinue()) {
            gameOver();
        }
    }
    /**
     * Construire une map position -> liste d'agents, puis résoudre collisions :
     * - Si une case contient au moins un Pacman et au moins un Fantome :
     *     pour chaque paire (pacman, fantome) :
     *       - si pacman est en PowerUp (ou fantome.scared) => fantome.die()
     *       - sinon => pacman.setState(DeadState) / pacman.die()
         * - On traite toutes les collisions d'une case avant de supprimer des agents (suppression faite après)
         */
    private void resolveCollisions() {
        // Map position -> liste d'agents pour collisions “normales”
        Map<String, List<Agent>> posMap = new HashMap<>();
        for (Agent a : agents) {
            PositionAgent p = a.getPositionAgent();
            String key = p.getX() + "," + p.getY();
            posMap.computeIfAbsent(key, k -> new ArrayList<>()).add(a);
        }

        for (Map.Entry<String, List<Agent>> entry : posMap.entrySet()) {
            List<Agent> cellAgents = entry.getValue();
            if (cellAgents.size() <= 1) continue;

            List<Pacman> pacmans = new ArrayList<>();
            List<Fantome> ghosts = new ArrayList<>();
            for (Agent a : cellAgents) {
                if (a instanceof Pacman && a.isAlive()) pacmans.add((Pacman) a);
                if (a instanceof Fantome && a.isAlive()) ghosts.add((Fantome) a);
            }

            for (Pacman pac : pacmans) {
                for (Fantome g : ghosts) {
                    if (!pac.isAlive() || !g.isAlive()) continue;
                    handlePacmanGhostCollision(pac, g, entry.getKey());
                }
            }
        }

        for (Agent a1 : agents) {
            for (Agent a2 : agents) {
                if (a1 == a2 || !a1.isAlive() || !a2.isAlive()) continue;
                if (a1 instanceof Pacman && a2 instanceof Fantome) {
                    Pacman pac = (Pacman) a1;
                    Fantome ghost = (Fantome) a2;

                    PositionAgent pacPrev = pac.getPreviousPosition();
                    PositionAgent ghostPrev = ghost.getPreviousPosition();
                    PositionAgent pacCurr = pac.getPositionAgent();
                    PositionAgent ghostCurr = ghost.getPositionAgent();

                    if (pacPrev != null && ghostPrev != null &&
                        pacPrev.getX() == ghostCurr.getX() && pacPrev.getY() == ghostCurr.getY() &&
                        ghostPrev.getX() == pacCurr.getX() && ghostPrev.getY() == pacCurr.getY()) {

                        handlePacmanGhostCollision(pac, ghost,
                            pacCurr.getX() + "," + pacCurr.getY() + " (cross)");
                    }
                }
            }
        }
    }

    // Gestion réelle d'une collision
    private void handlePacmanGhostCollision(Pacman pac, Fantome g, String key) {
        boolean pacmanPower = pac.getState() instanceof PowerUpState;
        boolean ghostScared = g.isScared();

        if (pacmanPower || ghostScared) {
            g.die();
            System.out.println("Fantôme mangé en collision (case " + key + ") !");
        } else {
            pac.setState(new DeadState());
            pac.die();
            System.out.println("Pacman tué par un fantôme en collision (case " + key + ") !");
        }
    }

    public void gameOver() {

        System.out.println("=====================================");
        System.out.println("           GAME OVER                 ");
        System.out.println("=====================================");
        System.out.println("Tours joués: " + getTurn());
        
        // Compter les Pacmans restants
        int pacmansAlive = 0;
        for (Agent agent : agents) {
            if (agent instanceof Pacman && agent.isAlive()) {
                pacmansAlive++;
            }
        }
        System.out.println("Pacmans survivants: " + pacmansAlive);
        
        // Vérifier si c'est une victoire
        boolean dotsRemaining = false;
        if (maze != null) {
            for (int x = 0; x < maze.getSizeX(); x++) {
                for (int y = 0; y < maze.getSizeY(); y++) {
                    if (maze.isFood(x, y) || maze.isCapsule(x, y)) {
                        dotsRemaining = true;
                        break;
                    }
                }
                if (dotsRemaining) break;
            }
        }
        
        if (!dotsRemaining) {
            System.out.println("VICTOIRE! Toutes les pac-gommes mangées!");
        } else {
            System.out.println("DÉFAITE! Plus de Pacmans vivants!");
        }
        
        // Notifier les observateurs que le jeu est terminé
        notifyObserversGameChanged();
    }
    
    public ArrayList<PositionAgent> getCurrentPacmanPositions() {
        ArrayList<PositionAgent> positions = new ArrayList<>();
        for (Agent a : agents) {
            if (a instanceof Pacman && a.isAlive()) {
                positions.add(a.getPositionAgent());
            }
        }
        return positions;
    }

    public ArrayList<PositionAgent> getCurrentGhostPositions() {
        ArrayList<PositionAgent> positions = new ArrayList<>();
        for (Agent a : agents) {
            if (a instanceof Fantome && a.isAlive()) {
                positions.add(a.getPositionAgent());
            }
        }
        return positions;
    }
    
    public List<Agent> getAgents() {
        return this.agents;
    }
    
    public String[] getAgentsNames() {
        String[] result = new String[agents.size()];
        for (int i = 0; i < agents.size(); i++) {
            result[i] = agents.get(i).getName() + " (index " + i + ")";
        }
        return result;
    }
    
    public int getRemainingFood() {
        int count = 0;
        if (maze != null) {
            for (int x = 0; x < maze.getSizeX(); x++) {
                for (int y = 0; y < maze.getSizeY(); y++) {
                    if (maze.isFood(x, y) || maze.isCapsule(x, y)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}