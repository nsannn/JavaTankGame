//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Users.noske.IdeaProjects.DerievedMainMembers;

import Users.noske.IdeaProjects.Exceptions.*;
import Users.noske.IdeaProjects.mainMembers.WarMachine;
import Users.noske.IdeaProjects.misc.Cargo;
public class ArmoredVehicle extends WarMachine {
    private final boolean canAttack;
    private int attackDamage;
    private int fireRate;
    private int baseAttackDamage;
    private int baseFireRate;
    private int baseSpeed;
    private boolean amphibious;

    public ArmoredVehicle(int MakeYear, int CurrentHealth, int xPos, int yPos, int speed, boolean isNpc, boolean canAttack, int damage, int fireRate, boolean amphibious) {
        super(MakeYear, CurrentHealth, xPos, yPos, speed, isNpc);
        // Panaudotas bazines klases konstruktorius
        this.canAttack = canAttack;
        if (canAttack) {
            this.attackDamage = 0;
            this.fireRate = 0;
            this.baseAttackDamage = 0;
            this.baseFireRate = 0;
            this.baseSpeed = getSpeed();
        } else {
            this.attackDamage = damage;
            this.fireRate = fireRate;
        }

        this.amphibious = amphibious;
    }
    public ArmoredVehicle() {
        super();
        this.canAttack = false;
        this.attackDamage = 0;
        this.fireRate = 0;
        this.amphibious = false;
    }

    public void setAttackDamage(int attackDamage) {
        this.attackDamage = attackDamage;
    }

    public int getAttackDamage() {
        return this.attackDamage;
    }

    public void setFireRate(int fireRate) {
        this.fireRate = fireRate;
    }

    public int getFireRate() {
        return this.fireRate;
    }

    public void setAmphibious(boolean amphibious) {
        this.amphibious = amphibious;
    }

    public boolean getAmphibious() {
        return this.amphibious;
    }

    public void moveThroughWater(int xOffset, int yOffset) throws AmphibiousException, OutOfBoundsException {
        if (this.amphibious) {
            // Panaudotas super metodas
            super.move(xOffset, yOffset);
        } else {
            throw new AmphibiousException("Vechile is not amphibious! Cannot move through water");
        }

    }

    public void attack(WarMachine target) throws NoWeaponException {
        if (this.canAttack) {
            target.takeDamage(this.attackDamage);
        } else {
            throw new NoWeaponException("The vehicle cannot attack!", this.canAttack);
        }

    }
    public void returnToBase()
    {
        setxPos(0);
        setyPos(0);
        setAttackDamage(baseAttackDamage);
        setSpeed(baseSpeed);
        setFireRate(baseFireRate);
    }

    public void pickUpCargo(Cargo cargo) {
        if(this.xPos == cargo.getXPos() && this.yPos == cargo.getYPos())
        {
            switch(cargo.getCargoType()) {
                case Cargo.CargoType.MEDKIT:
                    this.currentHealth += 10;
                    //System.out.println("Tank picked up a medkit");
                    break;
                case Cargo.CargoType.EXTRADMG:
                    this.attackDamage += 5;
                    //System.out.println("Tank picked up extraDmg");
                    break;
                case Cargo.CargoType.EXTRASPEED:
                    this.speed += 2;
                    //System.out.println("Tank picked up a extraSpeed");
                    break;
                default:
                    //System.out.println("Unknown cargo type");
            }
        }
    }
    public String toString() {
        return "ArmoredVechile{canAttack=" + this.canAttack + ", damage=" + this.attackDamage + ", fireRate=" + this.fireRate + ", amphibious=" + this.amphibious + "}";
    }

    public String getStats() {
        return "Speed: " + this.speed + "\nHealth: " + this.currentHealth + "\nDamage: " + this.attackDamage + "\nFire rate: " + this.fireRate + "\nPosition: " + this.xPos + " " + this.yPos + "\n";
    }
}
