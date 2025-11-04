package Users.noske.IdeaProjects;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
import Users.noske.IdeaProjects.GUI.Gameplay;
import Users.noske.IdeaProjects.GUI.optionButtons;

import javax.swing.*;
import java.awt.*;

public class Frame {

    public static void main(String[] args) {

        JFrame obj = new JFrame();

        Tank tankas = new Tank(2000, 100, 0, 0, 5, false, Tank.CannonType.FIREBIRD, Tank.HullType.HORNET, 10, 2, "NOJUS");
        Gameplay gamePlay = new Gameplay(tankas);
        tankas.setGameplay(gamePlay);
        optionButtons buttons = new optionButtons(gamePlay, tankas);
        gamePlay.setOptionButtons(buttons);

        obj.setBounds(10, 10, 800, 630);
        obj.setTitle("Tanks 2D");
        obj.setResizable(false);
        obj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Creating main panel
        Container mainPanel = new Container();
        mainPanel.setLayout(new BorderLayout());

        // Adding gameplay to the main panel
        mainPanel.add(gamePlay, BorderLayout.CENTER);

        // Creating buttons panel
        Container buttonsPanel = new Container();
        buttonsPanel.setLayout(new FlowLayout());
        buttonsPanel.add(buttons);

        //Player tank health displayer
        JLabel healthLabel = new JLabel("Health: " + tankas.getCurrentHealth());
        buttonsPanel.add(healthLabel);

       buttonsPanel.setPreferredSize(new Dimension(130, 630));
        // Adding buttons panel to the main panel on the EAST side
        mainPanel.add(buttonsPanel, BorderLayout.EAST);

        // Adding the main panel to the JFrame
        obj.add(mainPanel);
        gamePlay.requestFocusInWindow();
        obj.setVisible(true);

        // Updating health label when the tank's health changes
        gamePlay.setHealthLabel(healthLabel);
    }
}
