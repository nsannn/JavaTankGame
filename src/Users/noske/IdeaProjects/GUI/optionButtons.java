package Users.noske.IdeaProjects.GUI;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
    import Users.noske.IdeaProjects.Threading.Loader;
    import Users.noske.IdeaProjects.Threading.Saver;

    import javax.swing.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import java.util.ArrayList;
    import java.util.List;

    public class optionButtons extends JPanel {
        private JButton saveButton;
        private JButton loadButton;
        private JButton addEnemy;
        private JButton minusHP;
        private JButton deleteEnemy;
        private JLabel healthLabel;
        private Gameplay gameplay;
        private List<Tank> enemyTanks;
        private Tank playerTank;
        private int tankCount;
        public optionButtons(Gameplay gameplay, Tank tank) {
            this.gameplay = gameplay;
            tankCount = 0;
            enemyTanks = new ArrayList<>();
            playerTank = tank;
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // Vertical arrangement

            saveButton = new JButton("Save");
            loadButton = new JButton("Load");
            addEnemy = new JButton("Add Enemy");
            deleteEnemy = new JButton("Delete enemy");
            minusHP = new JButton("Minus HP");

            addEnemy.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Prompt the user to enter X and Y positions
                    String xInput = JOptionPane.showInputDialog(null, "Enter X position of the tank:");
                    String yInput = JOptionPane.showInputDialog(null, "Enter Y position of the tank:");

                    // Convert input to integers
                    int xPosition = Integer.parseInt(xInput);
                    int yPosition = Integer.parseInt(yInput);
                        addEnemy(xPosition, yPosition);
                        // Create a new enemy tank and add it to the list
//                        Tank enemyTank = new Tank(2000, 10, xPosition, yPosition, 1, true, Tank.CannonType.FIREBIRD, Tank.HullType.HORNET, 5, 2, "Green");
//                        enemyTanks.add(enemyTank); // Add tank to the list
//                        gameplay.addEnemyTank(enemyTank);
//                        tankCount++; // Increment tank count
//                        System.out.println("Tank count: " + tankCount);
//                        System.out.println(enemyTank);
                }
            });

            deleteEnemy.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (tankCount != 0) {
                        // Remove the last tank from the list
                        Tank removedTank = enemyTanks.removeLast();
                        gameplay.deleteEnemyTank(removedTank);
                        tankCount--; // Decrement tank count
                        System.out.println("Tank count: " + tankCount);
                    }
                }
            });

            saveButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        Saver saver = new Saver(enemyTanks, tankCount);
                        saver.start();
                        saver.join();
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                    gameplay.repaint();
                }
            });

            loadButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        Loader loader = new Loader();
                        loader.start();
                        loader.join();
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                    enemyTanks = Loader.getTanksToDeserialize();
                    for (Tank tank : enemyTanks) {
                        gameplay.addEnemyTank(tank);
                    }
                    tankCount = Loader.getLoadedTanksCount();
                    gameplay.repaint();
                }
            });

            minusHP.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(playerTank.getCurrentHealth() > 0) {
                        playerTank.takeDamage(10);
                        System.out.println(playerTank.getCurrentHealth());
                    }
                }
            });
            add(saveButton);
            add(Box.createVerticalStrut(10));
            add(loadButton);
            add(Box.createVerticalStrut(10));
            add(addEnemy);
            add(Box.createVerticalStrut(10));
            add(deleteEnemy);
            add(Box.createVerticalStrut(10));
            add(minusHP);
        }
        public void setHealthLabel(JLabel healthLabel) {
            this.healthLabel = healthLabel;
        }

        public void updateHealthDisplay() {
            if(gameplay.gameOver)
            {
                healthLabel.setText("Player is dead");
            }
            if (healthLabel != null) {
                healthLabel.setText("Health: " + playerTank.getCurrentHealth());
            }

        }
        public void addEnemy(int x, int y) {
            Tank enemyTank = new Tank(2000, 10, x, y, 1, true, Tank.CannonType.FIREBIRD, Tank.HullType.HORNET, 5, 2, "Green");
            enemyTanks.add(enemyTank); // Add tank to the list
            gameplay.addEnemyTank(enemyTank);
            tankCount++; // Increment tank count
            System.out.println("Tank count: " + tankCount);
            System.out.println(enemyTank);
        }

    }
