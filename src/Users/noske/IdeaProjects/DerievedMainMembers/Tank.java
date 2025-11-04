//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Users.noske.IdeaProjects.DerievedMainMembers;
import Users.noske.IdeaProjects.GUI.Gameplay;
import Users.noske.IdeaProjects.mainMembers.WarMachine;
import Users.noske.IdeaProjects.misc.Cargo;
import Users.noske.IdeaProjects.misc.EnemyBullet;
import Users.noske.IdeaProjects.misc.PlayerBullet;
import Users.noske.IdeaProjects.misc.brick;

import java.awt.*;
import java.util.Random;
import java.util.concurrent.CountDownLatch;


import java.io.*;

public class Tank extends WarMachine implements Serializable {
    private static brick brickMap;
    private long lastShootTime;
    private static final Random random = new Random();

    public enum CannonType {
        NONE, FIREBIRD, RAILGUN, THUNDER
    }

    public enum HullType {
        NONE, HORNET, WASP, HUNTER
    }

    public static final int tankWidth = 50;
    public static final int tankHeight = 50;
    private CannonType cannonType;
    private HullType hullType;
    private int attackDamage;
    private int baseAttackDamage;
    private final int BASE_SPEED;
    private float BASE_FIRE_RATE;
    private float fireRate;
    private Gameplay gameplay;
    private String direction;

    private String color; // Blue, cyan, brown, gold

    public Tank(int MakeYear, int CurrentHealth, int xPos, int yPos, int speed, boolean isNpc, CannonType cannonType, HullType hullType, int damage, float fireRate, String color) {
        super(MakeYear, CurrentHealth, xPos, yPos, speed, isNpc);
        this.cannonType = cannonType;
        this.hullType = hullType;
        this.attackDamage = damage;
        this.fireRate = fireRate;
        this.baseAttackDamage = damage;
        this.BASE_FIRE_RATE = fireRate;
        this.BASE_SPEED = speed;
        this.color = color;
//        lastShootTime = System.currentTimeMillis();
    }

    public Tank(int baseSpeed) {
        super();
        BASE_SPEED = baseSpeed;
        this.cannonType = CannonType.NONE;
        this.hullType = HullType.NONE;
        this.attackDamage = 0;
        this.fireRate = 0;
//        lastShootTime = System.currentTimeMillis();
    }

    public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
    }

    public void setCannonType(CannonType cannonType) {
        this.cannonType = cannonType;
    }

    public CannonType getCannonType() {
        return this.cannonType;
    }

    public void setHullType(HullType hullType) {
        this.hullType = hullType;
    }

    public HullType getHullType() {
        return this.hullType;
    }

    public void setAttackDamage(int attackDamage) {
        this.attackDamage = attackDamage;
    }

    public float getAttackDamage() {
        return (float) this.attackDamage;
    }

    public void setFireRate(float fireRate) {
        this.fireRate = fireRate;
    }

    public float getFireRate() {
        return this.fireRate;
    }

    public void pickUpCargo(Cargo cargo) {
        if (this.xPos == cargo.getXPos() && this.yPos == cargo.getYPos()) {
            switch (cargo.getCargoType()) {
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

    public void attack(WarMachine target) {
        target.takeDamage(this.attackDamage);
    }

    public void returnToBase() {
        setxPos(0);
        setyPos(0);
        attackDamage = baseAttackDamage;
        speed = BASE_SPEED;
        fireRate = BASE_FIRE_RATE;
    }

    @Override
    public String toString() {
        return "Tank{" +
                "cannonType=" + cannonType +
                ", hullType=" + hullType +
                ", attackDamage=" + attackDamage +
                ", baseAttackDamage=" + baseAttackDamage +
                ", BASE_SPEED=" + BASE_SPEED +
                ", BASE_FIRE_RATE=" + BASE_FIRE_RATE +
                ", fireRate=" + fireRate +
                ", color='" + color + '\'' +
                ", makeYear=" + makeYear +
                ", currentHealth=" + currentHealth +
                ", xPos=" + xPos +
                ", yPos=" + yPos +
                ", xBound=" + xBound +
                ", yBound=" + yBound +
                ", speed=" + speed +
                ", isNpc=" + isNpc +
                '}';
    }

    public String getStats() {
        return "Speed: " + this.getSpeed() + "\nHealth: " + this.currentHealth + "\nDamage: " + this.attackDamage + "\nFire Rate: " + this.fireRate + "\nPosition: " + this.xPos + "\n" + this.yPos + "\n";
    }

    public static void serialize(Tank tank, String fileName) {
        try {
            var fileOutputStream = new FileOutputStream(fileName);

            var objOutputStream = new ObjectOutputStream(fileOutputStream);

            objOutputStream.writeObject(tank);
            fileOutputStream.close();
            objOutputStream.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static Tank deserialize(String fileName) {
        Tank tank = null;

        try {
            var fileInputStream = new FileInputStream(fileName);
            var objectInputStream = new ObjectInputStream(fileInputStream);


            tank = (Tank) objectInputStream.readObject();

            objectInputStream.close();
            fileInputStream.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return tank;
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);
        if (gameplay != null) {
            gameplay.updateHealthDisplay();
        }
        if (this.currentHealth <= damage && !this.isNpc) {
            gameplay.gameOver = true;
        }
    }

    public static void setBrickMap(brick bricks) {
        brickMap = bricks;
    }

    // NPC movement logic
    public void npcMove() {
        if (brickMap != null) {
            if (objectUp) {
                if (!brickMap.checkCollision(this.getxPos(), this.getyPos() - speed) && yPos > 5 && !brickMap.checkSolidCollision(this.getxPos(), this.getyPos() - speed)) {
                    this.setyPos(this.getyPos() - speed);
                    direction = "up";
                } else {
                    changeDirection();
                }
            } else if (objectDown) {
                if (!brickMap.checkCollision(this.getxPos(), this.getyPos() + speed) && yPos < 545 && !brickMap.checkSolidCollision(this.getxPos(), this.getyPos() + speed)) {
                    this.setyPos(this.getyPos() + speed);
                    direction = "down";
                } else {
                    changeDirection();
                }
            } else if (objectLeft) {
                if (!brickMap.checkCollision(this.getxPos() - speed, this.getyPos()) && xPos > 5 && !brickMap.checkSolidCollision(this.getxPos() - speed, this.getyPos())) {
                    this.setxPos(this.getxPos() - speed);
                    direction = "left";
                } else {
                    changeDirection();
                }
            } else if (objectRight) {
                if (!brickMap.checkCollision(this.getxPos() + speed, this.getyPos()) && xPos < 595 && !brickMap.checkSolidCollision(this.getxPos() + speed, this.getyPos())) {
                    this.setxPos(this.getxPos() + speed);
                    direction = "right";
                } else {
                    changeDirection();
                }
            }
            // Check if the player is in sight and shoot
//          canSeePlayer();
        }
    }

    private void changeDirection() {
        int newDirection = random.nextInt(4); // Randomly choose a new direction (0: up, 1: right, 2: down, 3: left)
        switch (newDirection) {
            case 0:
                objectUp = true;
                objectRight = false;
                objectDown = false;
                objectLeft = false;
                direction = "up";
                break;
            case 1:
                objectUp = false;
                objectRight = true;
                objectDown = false;
                objectLeft = false;
                direction = "right";
                break;
            case 2:
                objectUp = false;
                objectRight = false;
                objectDown = true;
                objectLeft = false;
                direction = "down";
                break;
            case 3:
                objectUp = false;
                objectRight = false;
                objectDown = false;
                objectLeft = true;
                direction = "left";
                break;
        }
    }

    public String getDirection() {
        return this.direction;
    }
}
