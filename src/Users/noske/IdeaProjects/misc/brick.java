package Users.noske.IdeaProjects.misc;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class brick {
    // Arrays for brick positions
    public int bricksXPos[] = {50,350,450,550,50,300,350,450,550,150,150,450,550,
            250,50,100,150,550,250,350,450,550,50,250,350,550,
            50,150,250,300,350,550,50,150,250,350,450,550,50,
            250,350,550};

    public int bricksYPos[] = {50,50,50,50,100,100,100,100,100,150,200,200,200,250,
            300,300,300,300,350,350,350,350,400,400,400,400,450,
            450,450,450,450,450,500,500,500,500,500,500,550,550,
            550,550};

    public int solidBricksXPos[] = {150,350,150,500,450,300,600,400,350,200,0,200,500};

    public int solidBricksYPos[] = {0,0,50,100,150,200,200,250,300,350,400,400,450};

    public int allBricksYpos[] = {50,50,50,50,100,100,100,100,100,150,200,200,200,250,
            300,300,300,300,350,350,350,350,400,400,400,400,450,
            450,450,450,450,450,500,500,500,500,500,500,550,550,
            550,550, 0,0,50,100,150,200,200,250,300,350,400,400,450};
    public int allBricksXpos[] = {50,350,450,550,50,300,350,450,550,150,150,450,550,
            250,50,100,150,550,250,350,450,550,50,250,350,550,
            50,150,250,300,350,550,50,150,250,350,450,550,50,
            250,350,550, 150,350,150,500,450,300,600,400,350,200,0,200,500 };
    int brickON[] = new int[42];

    // Images for bricks
    private ImageIcon breakBrickImage;
    private ImageIcon solidBrickImage;

    public brick() {
        // Initialize images
        breakBrickImage = new ImageIcon("break_brick.jpg");
        solidBrickImage = new ImageIcon("solid_brick.jpg");

        // Initialize the brick status
        for (int i = 0; i < brickON.length; i++) {
            brickON[i] = 1;
        }
    }

    // Method to draw the brick
    public void draw(Component c, Graphics g) {
        for (int i = 0; i < bricksXPos.length; i++) {
            if (brickON[i] == 1) {
                breakBrickImage.paintIcon(c, g, bricksXPos[i], bricksYPos[i]);
            }
        }
    }

    // Method to draw all solid bricks
    public void drawSolids(Component c, Graphics g) {
        for (int i = 0; i < solidBricksXPos.length; i++) {
            solidBrickImage.paintIcon(c, g, solidBricksXPos[i], solidBricksYPos[i]);
        }
    }

    // Method to check collision with the regular brick
    public boolean checkCollision(int x, int y) {
        boolean collided = false;
        for (int i = 0; i < bricksXPos.length; i++) {
            if (brickON[i] == 1) {
                Rectangle brickRect = new Rectangle(bricksXPos[i], bricksYPos[i], 45, 45);
                Rectangle objectRect = new Rectangle(x, y, 45, 45); // Adjusted size to match the tank's size
                if (objectRect.intersects(brickRect)) {
                    collided = true;
                    break;
                }
            }
        }
        return collided;
    }

    // Method to check collision with the solid brick
    public boolean checkSolidCollision(int x, int y) {
        boolean collided = false;
        for (int i = 0; i < solidBricksXPos.length; i++) {
            Rectangle solidBrickRect = new Rectangle(solidBricksXPos[i], solidBricksYPos[i], 45, 45);
            Rectangle objectRect = new Rectangle(x, y, 45, 45); // Adjusted size to match the tank's size
            if (objectRect.intersects(solidBrickRect)) {
                collided = true;
                break;
            }
        }
        return collided;
    }
    public boolean checkBulletCollision(int x, int y)
    {
        boolean collided = false;
        for(int i=0; i< brickON.length;i++)
        {
            if(brickON[i]==1)
            {
                if(new Rectangle(x, y, 12, 12).intersects(new Rectangle(bricksXPos[i], bricksYPos[i], 50, 50)))
                {
                    brickON[i] = 0;
                    collided = true;
                    break;
                }
            }
        }

        return collided;
    }

    public boolean checkBulletSolidCollision(int x, int y)
    {
        boolean collided = false;
        for(int i=0; i< solidBricksXPos.length;i++)
        {
            if(new Rectangle(x, y, 12, 12).intersects(new Rectangle(solidBricksXPos[i], solidBricksYPos[i], 50, 50)))
            {
                collided = true;
                break;
            }
        }

        return collided;
    }
}