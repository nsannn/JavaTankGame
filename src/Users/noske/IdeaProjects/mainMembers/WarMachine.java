//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Users.noske.IdeaProjects.mainMembers;


import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
import Users.noske.IdeaProjects.Exceptions.NotAliveException;
import Users.noske.IdeaProjects.Exceptions.OutOfBoundsException;
import Users.noske.IdeaProjects.interfaces.Prototype;

import java.awt.geom.NoninvertibleTransformException;
import java.io.*;

public class WarMachine implements Cloneable, Serializable {
    public boolean objectRight = false;
    public boolean objectLeft = false;
    public boolean objectDown = false;
    public boolean objectUp = true;
    protected int makeYear;
    private final int MAX_HEALTH = 100;
    protected int currentHealth;
    protected int xPos;
    protected int yPos;
    protected final int xBound = 600;
    protected final int yBound = 600;
    protected int speed;
    protected boolean isNpc;
    private static int createdObjectCount = 0;

    public static int getCreatedObjectCount() {
        return createdObjectCount;
    }

    public WarMachine() {
        this.makeYear = 0;
        this.currentHealth = 100;
        this.xPos = 0;
        this.yPos = 0;
        this.speed = 0;
        this.isNpc = false;
        ++createdObjectCount;
    }

    public WarMachine(int MakeYear, int CurrentHealth, int xPos, int yPos, int speed, boolean isNpc) {
        this();
        this.makeYear = MakeYear;
        this.currentHealth = CurrentHealth;
        this.xPos = xPos;
        this.yPos = yPos;
        this.speed = speed;
        this.isNpc = isNpc;
    }
    public void setGameplay() {}

    public int getMakeYear() {
        return this.makeYear;
    }

    public void setMakeYear(int makeYear) {
        this.makeYear = makeYear;
    }

    public int getMaxHealth() {
        return 100;
    }

    public int getCurrentHealth() {
        return this.currentHealth;
    }

    public void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    public int getxPos() {
        return this.xPos;
    }

    public void setxPos(int xPosition) {
        this.xPos = xPosition;
    }

    public int getyPos() {
        return this.yPos;
    }

    public void setyPos(int yPosition) {
        this.yPos = yPosition;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return this.speed;
    }

    public void setisNpc(boolean isNpc) {
        this.isNpc = isNpc;
    }

    public boolean getisNpc() {
        return this.isNpc;
    }

    // Metodas kuri draudziama uzkloti
    public void takeDamage(int damage) {
        this.currentHealth -= damage;
        System.out.println("Tank took damage");
        if (this.currentHealth <= 0) {
            this.currentHealth = 0;
        }
    }
    public final void takeDamage() {
        this.currentHealth -= 5;
    }
    public void move(int xPos, int yPos) throws OutOfBoundsException {
        if(xPos <= xBound && yPos <= yBound) {
        this.xPos = xPos;
        this.yPos = yPos;
    } else {
            throw new OutOfBoundsException("Cannot move to destination! Out of bounds" + ((xPos > xBound) ? " X " : "  Y "), xPos, yPos);
        }
    }
    public void changePos(int xOffset, int yOffset) throws NotAliveException {
        if (currentHealth > 0) {
            this.xPos += xOffset;
            this.yPos += yOffset;
        } else {
            throw new NotAliveException(this.currentHealth, "Cannot move!");
        }
    }
    public void changeYpos(int yOffset) {
        this.yPos += yOffset;
    }
    public void changeXpos(int xOffset) {
        this.xPos += xOffset;
    }
    public void changePos() {
        ++this.xPos;
        ++this.yPos;
    }

    public void returnToBase() {
        setyPos(0);
        setxPos(0);
        setCurrentHealth(100);
    }

    public String getStats() {
        return "Speed " + this.speed + "\nHealth " + this.currentHealth + "\nPosition" + this.xPos + " " + this.yPos;
    }
    public Object clone() throws CloneNotSupportedException {
        return (WarMachine)super.clone();
    }
    public static void serialize(WarMachine warMachine, String fileName) {
        try {

            var fileOutputStream = new FileOutputStream(fileName);

            var objOutputStream = new ObjectOutputStream(fileOutputStream);

            objOutputStream.writeObject(warMachine);

            fileOutputStream.close();
            objOutputStream.close();

        } catch ( FileNotFoundException e ) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static WarMachine deserialize(String fileName) {
        WarMachine warMachine = null;

        try {

            var fileInputStream = new FileInputStream(fileName);
            var objectInputStream = new ObjectInputStream(fileInputStream);

            //read the binary file
            warMachine = (WarMachine) objectInputStream.readObject();

            objectInputStream.close();
            fileInputStream.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return warMachine;
    }
}