package Users.noske.IdeaProjects.misc;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;


public class EnemyBullet {
    private double x, y;

    public EnemyBullet(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public void move(String face)
    {
        if(face.equals("right"))
            x += 2;
        else if(face.equals("left"))
            x -= 2;
        else if(face.equals("up"))
            y -= 2;
        else
            y += 2;
    }

    public void draw(Graphics g)
    {
        g.setColor(Color.yellow);
        g.fillOval((int) x, (int) y, 12, 12);
    }

    public int getX()
    {
        return (int)x;
    }
    public int getY()
    {
        return (int)y;
    }

}
