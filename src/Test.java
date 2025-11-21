import controller.ControllerPacmanGame;
//tester avec un fichier deja insérer 
public class Test {
    public static void main(String[] args) {
        //new ControllerPacmanGame("layouts/smallSearch.lay");
        String layoutFile = "layouts/smallSearch.lay";
        ControllerPacmanGame controller = ControllerPacmanGame.getInstance(layoutFile);
    }

}
