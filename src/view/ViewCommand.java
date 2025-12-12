package view;
import javax.swing.*;

import controller.AbstractController;
import model.ObserverGame;

import java.awt.*;
import java.awt.event.*;

public class ViewCommand implements ObserverGame {
    private JFrame frame;
    private JButton restartButton;
    private JButton pauseButton;
    private JButton runButton;
    private JButton stepButton;
    private JSlider speedSlider;
    private JLabel tourLabel;
    private JLabel infoLabel;

    private AbstractController controller;

    public ViewCommand(AbstractController controller) {
        this.controller=controller;
        // Création de la fenêtre
        frame = new JFrame();
        frame.setTitle("Commandes du jeu");
        frame.setSize(new Dimension(700, 200));

        // Centrer la fenêtre légèrement en dessous du centre
        Dimension windowSize = frame.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x - windowSize.width / 2;
        int dy = centerPoint.y - windowSize.height / 2 + 260;
        frame.setLocation(dx, dy);

        // Panneau principal avec GridLayout (2 lignes)
        JPanel mainPanel = new JPanel(new GridLayout(2, 1));

        // --- Panneau du haut : 4 boutons ---
        JPanel topPanel = new JPanel(new GridLayout(1, 4));

        // Boutons avec icônes
        restartButton = new JButton(new ImageIcon("icons/icon_restart.png"));
        pauseButton   = new JButton(new ImageIcon("icons/icon_pause.png"));
        runButton     = new JButton(new ImageIcon("icons/icon_run.png"));
        stepButton    = new JButton(new ImageIcon("icons/icon_step.png"));

        topPanel.add(restartButton);
        topPanel.add(pauseButton);
        topPanel.add(runButton);
        topPanel.add(stepButton);

        // --- Panneau du bas : slider + label tour ---
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2));

        speedSlider = new JSlider(1, 10, 2); // valeur initiale 2 qui corespond a 500 ms
        speedSlider.setMajorTickSpacing(1);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);

        tourLabel = new JLabel("Tour : 0", JLabel.CENTER);
        tourLabel.setFont(new Font("Arial", Font.BOLD, 16));
        infoLabel = new JLabel("Number of turns per second");
        bottomPanel.add(infoLabel);
        bottomPanel.add(speedSlider);
        bottomPanel.add(tourLabel);

        mainPanel.add(topPanel);
        mainPanel.add(bottomPanel);

        frame.getContentPane().add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        //ajout des listners 
        restartButton.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { controller.restart(); } }); 
        pauseButton.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { controller.pause(); } }); 
        runButton.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { controller.prepareAgents(); controller.play();} }); 
        stepButton.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) {controller.step(); } }); 

        speedSlider.addChangeListener(e -> {
            int speed = speedSlider.getValue();       // valeur du slider : 1 à 10
            controller.setSpeed(speed);      // applique la vitesse au modèle
});
    }
// Masquer les contrôles de jeu
public void hideGameControls() {
  frame.setVisible(false);
}

// Afficher les contrôles de jeu
public void showGameControls() {
     frame.setVisible(false);

}
    // Méthodes Observer
    @Override
    public void onGameOver() {
        tourLabel.setText("Game Over (×_×)");
    }

    @Override
    public void onTurnChanged(int turn) {
        tourLabel.setText("Tour : " + turn);
    }

    @Override
    public void update(){
        //TODO
        System.out.println("deplacement des agent et changement de labyrithe");
    }

    // Accesseurs pour les boutons et le slider
    public JButton getRestartButton() { return restartButton; }
    public JButton getPauseButton()   { return pauseButton; }
    public JButton getRunButton()     { return runButton; }
    public JButton getStepButton()    { return stepButton; }
    public JSlider getSpeedSlider()   { return speedSlider; }
}
