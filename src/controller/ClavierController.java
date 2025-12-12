package controller;

import model.AgentAction;
import model.Agent;
import model.AgentManager;
import model.InteractiveStrategie;
import model.RandomMoveStrategie;
import model.WallFollowerStrategy;
import model.PacmanGame;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import model.MoveStrategie;

/**
 * Contrôleur clavier HYBRIDE :
 * - Les agents automatiques bougent à chaque tour
 * - L'agent interactif attend l'input du joueur pour bouger au prochain tour
 * - Si aucune touche n'est pressée, l'agent interactif reste immobile
 */
public class ClavierController implements KeyListener {
    private AgentManager agentManager;
    private PacmanGame game;

    public ClavierController(AgentManager agentManager, PacmanGame game) {
        this.agentManager = agentManager;
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        
        System.out.println("### Touche détectée: " + keyCode + " (" + KeyEvent.getKeyText(keyCode) + ")");

        // === SÉLECTION D'AGENT ===
        if (keyCode == KeyEvent.VK_TAB) {
            System.out.println(">>> TAB détecté !");
            if (e.isShiftDown()) {
                agentManager.selectPreviousAgent();
            } else {
                agentManager.selectNextAgent();
            }
            return;
        }

        // Sélection directe par numéro (1-9)
        if (keyCode >= KeyEvent.VK_1 && keyCode <= KeyEvent.VK_9) {
            int index = keyCode - KeyEvent.VK_1;
            agentManager.selectAgent(index);
            return;
        }

        // === CHANGEMENT DE STRATÉGIE ===
        if (keyCode == KeyEvent.VK_R) {
            agentManager.applyStrategyToSelected(new RandomMoveStrategie());
            System.out.println("✓ Stratégie Random appliquée");
            return;
        }

        if (keyCode == KeyEvent.VK_W) {
            agentManager.applyStrategyToSelected(new WallFollowerStrategy());
            System.out.println("✓ Stratégie WallFollower appliquée");
            return;
        }

        if (keyCode == KeyEvent.VK_I) {
            // Créer une NOUVELLE stratégie interactive
            InteractiveStrategie interactive = new InteractiveStrategie();
            agentManager.applyStrategyToSelected(interactive);
            System.out.println("✓ Stratégie Interactive appliquée à " + 
                             agentManager.getSelectedAgent().getName());
            System.out.println("→ Utilisez les flèches pour définir une direction");
            System.out.println("→ L'agent continuera dans cette direction");
            System.out.println("→ ESPACE pour arrêter le mouvement");
            return;
        }

        // === DÉFINIR LA DIRECTION (MOUVEMENT CONTINU) ===
        if (agentManager.hasSelectedAgent()) {
            Agent selectedAgent = agentManager.getSelectedAgent();
            MoveStrategie strat = selectedAgent.getStrategie();
            
            // Vérifier que c'est bien une stratégie interactive
            if (strat instanceof InteractiveStrategie) {
                // IMPORTANT : Utiliser directement la stratégie de l'agent
                // et non pas une instance stockée dans le controller
                InteractiveStrategie interactive = (InteractiveStrategie) strat;
                
                // Touche ESPACE pour arrêter
                if (keyCode == KeyEvent.VK_SPACE) {
                    interactive.stop();
                    System.out.println("✓ Agent arrêté");
                    return;
                }
                
                int action = convertKeyToAction(keyCode);

                if (action != AgentAction.STOP) {
                    // Définir la direction continue
                    interactive.setNextMove(action);
                    System.out.println("✓ Direction continue: " + getActionName(action) + 
                                     " pour " + selectedAgent.getName());
                }
            } else {
                // Seulement afficher l'avertissement pour les flèches
                int action = convertKeyToAction(keyCode);
                if (action != AgentAction.STOP) {
                    System.out.println("⚠ Agent pas en mode Interactive. Appuyez sur 'I' d'abord.");
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Non utilisé
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Non utilisé
    }

    private int convertKeyToAction(int keyCode) {
        return switch (keyCode) {
            case KeyEvent.VK_UP -> AgentAction.NORTH;
            case KeyEvent.VK_DOWN -> AgentAction.SOUTH;
            case KeyEvent.VK_RIGHT -> AgentAction.EAST;
            case KeyEvent.VK_LEFT -> AgentAction.WEST;
            default -> AgentAction.STOP;
        };
    }

    private String getActionName(int action) {
        return switch (action) {
            case AgentAction.NORTH -> "NORTH";
            case AgentAction.SOUTH -> "SOUTH";
            case AgentAction.EAST -> "EAST";
            case AgentAction.WEST -> "WEST";
            default -> "STOP";
        };
    }

    public AgentManager getAgentManager() {
        return agentManager;
    }
}