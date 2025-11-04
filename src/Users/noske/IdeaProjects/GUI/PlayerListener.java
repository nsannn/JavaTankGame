package Users.noske.IdeaProjects.GUI;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
import Users.noske.IdeaProjects.misc.PlayerBullet;
import Users.noske.IdeaProjects.misc.brick;

import java.awt.event.*;

class PlayerListener implements KeyListener {
    private Tank tank;
    private Gameplay gameplay;
    private brick bricks;

    public PlayerListener(Tank tank, Gameplay gameplay, brick bricks) {
        this.tank = tank;
        this.gameplay = gameplay;
        this.bricks = bricks;
    }

    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}

    public void keyPressed(KeyEvent e) {
        int newXPos = tank.getxPos();
        int newYPos = tank.getyPos();

        if(e.getKeyCode()== KeyEvent.VK_L)
        {
            if(!gameplay.playerShoot)
            {
                if(gameplay.playerUp)
                {
                    gameplay.playerBullet = new PlayerBullet(tank.getxPos() + 20, tank.getyPos());
                }
                else if(gameplay.playerDown)
                {
                    gameplay.playerBullet = new PlayerBullet(tank.getxPos() + 20, tank.getyPos() + 40);
                }
                else if(gameplay.playerRight)
                {
                    gameplay.playerBullet = new PlayerBullet(tank.getxPos() + 40, tank.getyPos() + 20);
                }
                else if(gameplay.playerLeft)
                {
                    gameplay.playerBullet = new PlayerBullet(tank.getxPos() + 40, tank.getyPos() + 20);
                }

                gameplay.playerShoot = true;
            }
            gameplay.checkBulletTankCollision(gameplay.playerBullet.getX(), gameplay.playerBullet.getY());
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            tank.setxPos(200);
            tank.setyPos(550);
            tank.objectRight = false;
            tank.objectLeft = false;
            tank.objectDown = false;
            tank.objectUp = true;
            gameplay.setPlay(true);
            gameplay.repaint();
        }

        if (e.getKeyCode() == KeyEvent.VK_W) {
            tank.objectRight = false;
            tank.objectLeft = false;
            tank.objectDown = false;
            tank.objectUp = true;
            gameplay.playerUp = true;
            gameplay.playerDown = false;
            gameplay.playerLeft = false;
            gameplay.playerRight = false;


            if (!(tank.getyPos() < 5)) {
                newYPos -= tank.getSpeed();
            }
        }

        if (e.getKeyCode() == KeyEvent.VK_A) {
            tank.objectRight = false;
            tank.objectLeft = true;
            tank.objectDown = false;
            tank.objectUp = false;
            gameplay.playerUp = false;
            gameplay.playerDown = false;
            gameplay.playerLeft = true;
            gameplay.playerRight = false;

            if (!(tank.getxPos() < 5)) {
                newXPos -= tank.getSpeed();
            }
        }

        if (e.getKeyCode() == KeyEvent.VK_S) {
            tank.objectRight = false;
            tank.objectLeft = false;
            tank.objectDown = true;
            tank.objectUp = false;

            gameplay.playerUp = false;
            gameplay.playerDown = true;
            gameplay.playerLeft = false;
            gameplay.playerRight = false;

            if (!(tank.getyPos() > 545)) {
                newYPos += tank.getSpeed();
            }
        }

        if (e.getKeyCode() == KeyEvent.VK_D) {
            tank.objectRight = true;
            tank.objectLeft = false;
            tank.objectDown = false;
            tank.objectUp = false;

            gameplay.playerUp = false;
            gameplay.playerDown = false;
            gameplay.playerLeft = false;
            gameplay.playerRight = true;

            if (!(tank.getxPos() > 595)) {
                newXPos += tank.getSpeed();
            }
        }

        // Check for collisions before applying the new position
        if (!bricks.checkSolidCollision(newXPos, newYPos) && !bricks.checkCollision(newXPos, newYPos)) {
            tank.setxPos(newXPos);
            tank.setyPos(newYPos);
        }

        gameplay.repaint();
    }

}
