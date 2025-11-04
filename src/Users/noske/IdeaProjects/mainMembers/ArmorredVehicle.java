/*package Users.noske.IdeaProjects.mainMembers;

import Users.noske.IdeaProjects.AmphibiousException;
import Users.noske.IdeaProjects.DerievedMainMembers.ArmoredVehicle;
import Users.noske.IdeaProjects.interfaces.Redeployable;

abstract class WarMachineActions implements Redeployable {
    protected int xPos;
    protected int yPos;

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

    public void changePos(int xOffset, int yOffset) {
        this.xPos += xOffset;
        this.yPos += yOffset;
    }

    public void changePos() {
        ++this.xPos;
        ++this.yPos;
    }

}
public class ArmorredVehicle extends WarMachineActions {

    public final int xBaseCoordinate = 0;
    public final int yBaseCoordinate = 0;
    private boolean isAmphibious;
    private int health;

    public void setIsAmphibious(boolean isAmphibious) {this.isAmphibious = isAmphibious;};
    public boolean getIsAmphibious() {
        return this.isAmphibious;
    }
    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public ArmorredVehicle() {
        this.xPos = 0;
        this.yPos = 0;
        this.health = 0;
        this.isAmphibious = false;
    }
    public ArmorredVehicle(int xPos, int yPos, int health, boolean isAmphibious) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.health = health;
        this.isAmphibious = isAmphibious;
    }

    public void moveThroughWater(int xOffset, int yOffset) throws AmphibiousException {
        if (this.isAmphibious) {
            changePos(xOffset, yOffset);
        } else {
            throw new AmphibiousException("Vechile is not ")
        }

    }
    public void returnToBase() {
        setyPos(0);
        setxPos(0);
        setHealth(100);
    }
    public String toString() {
        return "ArmorredVehicle{yPosition=" + this.yPos + ", xPosition=" + this.xPos + ", health=" + this.health + ", isAmphibious=" + this.isAmphibious + "}";
    }


}

 */