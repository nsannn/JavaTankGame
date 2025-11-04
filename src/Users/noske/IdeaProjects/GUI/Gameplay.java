package Users.noske.IdeaProjects.GUI;

import java.util.*;
import java.awt.event.*;

import javax.swing.*;

import java.awt.*;
import java.util.List;

import javax.swing.Timer;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
import Users.noske.IdeaProjects.misc.EnemyBullet;
import Users.noske.IdeaProjects.misc.PlayerBullet;
import Users.noske.IdeaProjects.misc.brick;

public class Gameplay  extends JPanel implements ActionListener {
    private brick br;
    private static final long SHOOT_INTERVAL = 100;
    private ImageIcon playerImg;
    private ImageIcon enemyImg;
    private Tank playerTank;
    private List<Tank> enemyTanks;
    private PlayerListener playerListener;
    private Timer timer;
    private Timer enemyShootTimer;
    private boolean play = true;
    public boolean spawnEnemy = false;
    private int delay = 12;
    private JLabel healthLabel;
    public boolean gameOver;
    public boolean playerRight = false;
    public boolean playerLeft = false;
    public boolean playerDown = false;
    public boolean playerUp = true;
    public boolean playerShoot = false;
    public boolean enemyShoot = false;
    public String bulletShootDir = "";
    public String enemyBulletShootDir = "";
    public PlayerBullet playerBullet = null;
    public EnemyBullet enemyBullet = null;
    private static int enemyCount;
    private static int killCount;

    private optionButtons optionsPanel; // Reference to optionButtons panel

    public Gameplay(Tank playerTank) {
        br = new brick();
        this.playerTank = playerTank;
        Tank.setBrickMap(br);
        playerListener = new PlayerListener(playerTank, this, br);
        setFocusable(true);
        addKeyListener(playerListener);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(delay, this);
        timer.start();
        enemyTanks = new ArrayList<>(); // Initialize the enemyTanks list
        gameOver = false;

//        enemyShootTimer = new Timer((int) SHOOT_INTERVAL, new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                for (Tank enemyTank : enemyTanks) {
//                    npcShoot(enemyTank);
//                }
//                repaint();
//            }
//        });
//        enemyShootTimer.start();


        System.out.println("Users.noske.IdeaProjects.GUI.Gameplay panel isFocusable: " + isFocusable());
    }

    public void setPlay(boolean play) {
        this.play = play;
    }

    public boolean getPlay() {
        return this.play;
    }

    public void setOptionButtons(optionButtons optionsPanel) {
        this.optionsPanel = optionsPanel;
    }

    @Override
    public void paint(Graphics g) {
        super.paintComponent(g);
        // play background
        g.setColor(Color.black);
        g.fillRect(0, 0, 650, 600);

        // right side background
        g.setColor(Color.DARK_GRAY);
        g.fillRect(660, 0, 140, 600);

        // draw solid bricks
        br.drawSolids(this, g);

        // draw Breakable bricks
        br.draw(this, g);

        if (play && playerTank.getCurrentHealth() > 0) {
            if (playerTank.objectUp)
                playerImg = new ImageIcon("player1_tank_up.png");
            else if (playerTank.objectDown)
                playerImg = new ImageIcon("player1_tank_down.png");
            else if (playerTank.objectRight)
                playerImg = new ImageIcon("player1_tank_right.png");
            else if (playerTank.objectLeft)
                playerImg = new ImageIcon("player1_tank_left.png");

            playerImg.paintIcon(this, g, playerTank.getxPos(), playerTank.getyPos());

            if (playerBullet != null && playerShoot) {
                if (bulletShootDir.equals("")) {
                    if (playerUp) {
                        bulletShootDir = "up";
                    } else if (playerDown) {
                        bulletShootDir = "down";
                    } else if (playerRight) {
                        bulletShootDir = "right";
                    } else if (playerLeft) {
                        bulletShootDir = "left";
                    }
                } else {
                    playerBullet.move(bulletShootDir);
                    playerBullet.draw(g);
                }

                if (this.playerBullet != null) {
                    if (br.checkBulletCollision(playerBullet.getX(), playerBullet.getY())
                            || br.checkBulletSolidCollision(playerBullet.getX(), playerBullet.getY())) {
                        playerBullet = null;
                        playerShoot = false;
                        bulletShootDir = "";
                    }
                }
                if (playerBullet != null && (playerBullet.getY() < 1
                        || playerBullet.getY() > 580
                        || playerBullet.getX() < 1
                        || playerBullet.getX() > 630)) {
                    playerBullet = null;
                    playerShoot = false;
                    bulletShootDir = "";
                }
            }
            if (enemyTanks != null) {
                for (Tank enemyTank : enemyTanks) {
                    if (spawnEnemy && enemyTank != null) {
                        if (enemyTank.objectUp) {
                            enemyImg = new ImageIcon("enemy_tank_up.png");
                            enemyImg.paintIcon(this, g, enemyTank.getxPos(), enemyTank.getyPos());
                        } else if (enemyTank.objectDown) {
                            enemyImg = new ImageIcon("enemy_tank_down.png");
                            enemyImg.paintIcon(this, g, enemyTank.getxPos(), enemyTank.getyPos());
                        } else if (enemyTank.objectRight) {
                            enemyImg = new ImageIcon("enemy_tank_right.png");
                            enemyImg.paintIcon(this, g, enemyTank.getxPos(), enemyTank.getyPos());
                        } else if (enemyTank.objectLeft) {
                            enemyImg = new ImageIcon("enemy_tank_left.png");
                            enemyImg.paintIcon(this, g, enemyTank.getxPos(), enemyTank.getyPos());
                        }
                        enemyTank.npcMove();
                    }
                }
            }

            if (enemyTanks != null) {
                for (Tank enemyTank : enemyTanks) {
                    npcShoot(enemyTank);
                    if (enemyBullet != null && enemyShoot) {
                        if (enemyBulletShootDir.equals("")) {
                            if (enemyTank.objectUp) {
                                enemyBulletShootDir = "up";
                            } else if (enemyTank.objectDown) {
                                enemyBulletShootDir = "down";
                            } else if (enemyTank.objectRight) {
                                enemyBulletShootDir = "right";
                            } else if (enemyTank.objectLeft) {
                                enemyBulletShootDir = "left";
                            }
                        } else {
                            enemyBullet.move(enemyBulletShootDir);
                            enemyBullet.draw(g);
                        }

                        if (this.enemyBullet != null) {
                            if (br.checkBulletCollision(enemyBullet.getX(), enemyBullet.getY())
                                    || br.checkBulletSolidCollision(enemyBullet.getX(), enemyBullet.getY())) {
                                enemyBullet = null;
                                enemyShoot = false;
                                enemyBulletShootDir = "";
                            }
                        }
                        if (enemyBullet != null && (enemyBullet.getY() < 1
                                || enemyBullet.getY() > 580
                                || enemyBullet.getX() < 1
                                || enemyBullet.getX() > 630)) {
                            enemyBullet = null;
                            enemyShoot = false;
                            enemyBulletShootDir = "";
                        }
                    }
                }
            }
        }
    }
    public void addEnemyTank(Tank enemyTank) {
        enemyTanks.add(enemyTank);
        spawnEnemy = true;
        repaint();
    }

    public void deleteEnemyTank(Tank enemyTank) {
        if (enemyTanks != null && enemyTanks.contains(enemyTank)) {
            enemyTanks.remove(enemyTank);
            repaint();
            System.out.println("Enemy tank deleted");
        } else {
            System.out.println("Enemy tank not found");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        timer.start();
        checkEnemyCount(); // Check enemy count on each actionPerformed call
        repaint();
    }

    public void setHealthLabel(JLabel healthLabel) {
        this.healthLabel = healthLabel;
    }

    public void updateHealthDisplay() {
        if (gameOver) {
            healthLabel.setText("PLAYER IS DEAD");
        } else if (healthLabel != null) {
            healthLabel.setText("Health: " + playerTank.getCurrentHealth());
//            System.out.println(gameOver);
        }
        System.out.println(gameOver);
    }

    public void checkBulletTankCollision(int x, int y) {
        for (int i = 0; i < enemyTanks.size(); i++) {

            // Calculate the hitbox of the tank based on its position and size

            // Check if the bullet intersects with the tank's hitbox
            if (new Rectangle(x, y, 12, 12).intersects(new Rectangle(enemyTanks.get(i).getxPos(), enemyTanks.get(i).getyPos(), 53, 53))) {
                // If the bullet hits the tank, make the tank take damage
                enemyTanks.get(i).takeDamage(10); // Adjust damage as needed

                // Check if the tank is destroyed
                if (enemyTanks.get(i).getCurrentHealth() <= 0) {
                    enemyTanks.remove(i); // Remove the enemy tank from the list if it's destroyed
                    killCount++;
                    System.out.println("KILL COUNT: " + killCount);
                }

                // Remove the bullet
                playerBullet = null;
                playerShoot = false;
                bulletShootDir = "";

                break; // Exit the loop since the bullet can only hit one tank
            }
        }
    }

    public Tank getPlayerTank() {
        return playerTank;
    }

    private void checkEnemyCount() {
        if (enemyTanks.isEmpty()) {
            enemyCount = 0;
            if (optionsPanel != null) {
                for (int i = 0; i < 3; i++) {
                    optionsPanel.addEnemy(300, 300); // Add 3 enemies when count reaches 0
                }
            }
        }
    }
    public void checkBulletPlayerTankCollision(int x, int y) {
            // Calculate the hitbox of the tank based on its position and size
            // Check if the bullet intersects with the tank's hitbox
            if (new Rectangle(x, y, 12, 12).intersects(new Rectangle(playerTank.getxPos(), playerTank.getyPos(), 53, 53))) {
                // If the bullet hits the tank, make the tank take damage
                playerTank.takeDamage(10); // Adjust damage as needed

                // Remove the bullet
                enemyBullet = null;
                enemyShoot = false;
                enemyBulletShootDir = "";

            }
        }

    public void npcShoot(Tank enemyTank) {
                if (!enemyShoot) {
                    int bulletX = enemyTank.getxPos();
                    int bulletY = enemyTank.getyPos();

                    // Adjust bullet position based on the direction the enemy tank is facing
                    if (enemyTank.objectUp) {
                        bulletX += 20;
                    } else if (enemyTank.objectDown) {
                        bulletX += 20;
                        bulletY += 40;
                    } else if (enemyTank.objectRight) {
                        bulletX += 40;
                        bulletY += 20;
                    } else if (enemyTank.objectLeft) {
                        bulletX += 40;
                        bulletY += 20;
                    }

                    // Create the bullet at the adjusted position
                    enemyBullet = new EnemyBullet(bulletX, bulletY);
                    enemyShoot = true;
                }
                checkBulletPlayerTankCollision(enemyBullet.getX(), enemyBullet.getY());
    }
}
