package controller.command;

import javax.swing.JOptionPane;

import model.PacmanGame;
import view.ViewPacmanGame;
import controller.*;

public class InteractiveCommand implements Command {
    private ControllerPacmanGame controller;

    public InteractiveCommand(ControllerPacmanGame controller) {
        this.controller = controller;
    }

    public void execute() {
        controller.activateInteractiveMode();
    }
}

