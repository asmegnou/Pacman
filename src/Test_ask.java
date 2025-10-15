import controller.ControllerPacmanGame;
import java.util.Scanner;

public class Test_ask {
    // Liste de tous vos layouts disponibles
    private static final String[] SOME_LAYOUT = {
        "bigCorners.lay", "bigMaze.lay", "bigSafeSearch.lay", 
        "bigSearch_onePacman_oneGhost.lay", "bigSearch_twoPacmans_oneGhost.lay",
        "bigSearch_twoPacmans.lay", "bigSearch.lay", "original.lay",
        "mediumClassic.lay", "smallClassic.lay", "testMaze.lay", "trickyClassic.lay"
    };

    public static void main(String[] args) {
        String layoutFile;
        
        // Vérifier les arguments de ligne de commande
        if (args.length > 0) {
            layoutFile = args[0];
            if (!isValidLayout(layoutFile)) {
                System.out.println("Layout '" + layoutFile + "' non reconnu.");
                layoutFile = "layouts/"+ askUserForLayout();
            }
        } else {
            // Demander à l'utilisateur
            layoutFile = "layouts/" + askUserForLayout();
        }
        
        // Lancer le jeu avec le layout choisi
        System.out.println("Lancement de Pacman avec le layout: " + layoutFile);
        new ControllerPacmanGame(layoutFile);
    }
    
    private static String askUserForLayout() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("====================================");
        System.out.println("         PACMAN GAME");
        System.out.println("====================================");
        System.out.println("Layouts disponibles:");
        
        // Afficher tous les layouts avec numéros
        for (int i = 0; i < SOME_LAYOUT.length; i++) {
            System.out.println((i + 1) + ". " + SOME_LAYOUT[i]);
        }
        
        System.out.println("====================================");
        System.out.print("Choisissez un layout (1-" + SOME_LAYOUT.length + ") ou entrez le nom du fichier: ");
        
        String choice = scanner.nextLine().trim();
        
        try {
            int choiceNum = Integer.parseInt(choice);
            if (choiceNum >= 1 && choiceNum <= SOME_LAYOUT.length) {
                return SOME_LAYOUT[choiceNum - 1];
            }
        } catch (NumberFormatException e) {
            // Ce n'est pas un nombre, vérifier si c'est un nom de fichier valide
            if (isValidLayout(choice)) {
                return choice;
            }
        }
        
        System.out.println("Choix non reconnu, utilisation du layout par défaut.");
        return "layouts/bigCorners.lay";
    }
    
    private static boolean isValidLayout(String layout) {
        for (String validLayout : SOME_LAYOUT) {
            if (validLayout.equals(layout)) {
                return true;
            }
        }
        return false;
    }
}