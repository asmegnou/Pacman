package view;
import javax.swing.*;

import model.ObserverGame;

import java.awt.*;

public class ViewSimpleGame implements ObserverGame {
    private JFrame frame;
    private JLabel messageLabel;

    public ViewSimpleGame() {
        // Création de la fenêtre
        frame = new JFrame();
        frame.setTitle("Game");
        frame.setSize(new Dimension(700, 700));

        // Centrer la fenêtre à l'écran (légèrement au-dessus du centre)
        Dimension windowSize = frame.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x - windowSize.width / 2;
        int dy = centerPoint.y - windowSize.height / 2 - 450;
        frame.setLocation(dx, dy);

        // Création du panneau principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Création du JLabel avec texte centré
        messageLabel = new JLabel("Le jeu va commencer...", JLabel.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 20)); // changer la police
        panel.add(messageLabel, BorderLayout.CENTER);

        // Ajout du panneau à la fenêtre
        frame.getContentPane().add(panel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Méthode pour mettre à jour le texte
    public void updateMessage(String message) {
        messageLabel.setText(message);
    }

    public void onGameOver(){
        messageLabel.setText("Game over (×_×)");
    }
    public void onTurnChanged(int turn){
        messageLabel.setText("tour : "+ turn);
    }


     @Override
    public void onGameChanged(){
        //TODO
        System.out.println("il ne se passe rien");
    }

}

