package Users.noske.IdeaProjects.misc;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
import Users.noske.IdeaProjects.interfaces.Prototype;

import java.io.*;

public class Cargo implements Cloneable {

    public enum CargoType {
       NONE, MEDKIT, EXTRADMG, EXTRASPEED
    }
    protected CargoType cargoType;
    protected int cargoAmount;
    protected int xPos;
    protected int yPos;

    public Cargo(CargoType cargoType, int xPos, int yPos, int cargoAmount)
    {
        this.cargoType = cargoType;
        this.xPos = xPos;
        this.yPos = yPos;
        this.cargoAmount = cargoAmount;
    }
    public Cargo()
    {
        this.cargoType = CargoType.NONE;
        this.xPos = 0;
        this.yPos = 0;
        this.cargoAmount = 0;
    }
//    public Cargo(Cargo cargo) {
//        this.cargoType = cargo.cargoType;
//        this.xPos = cargo.xPos;
//        this.yPos = cargo.yPos;
//    }
    public CargoType getCargoType() {
        return cargoType;
    }

    public void setCargoType(CargoType cargoType) {
        this.cargoType = cargoType;
    }

    public int getXPos() {
        return xPos;
    }

    public void setXPos(int xPos) {
        this.xPos = xPos;
    }

    public int getYPos() {
        return yPos;
    }

    public void setYPos(int yPos) {
        this.yPos = yPos;
    }

    @Override
    public String toString() {
        return "Cargo{" +
                "cargoType=" + cargoType +
                ", cargoAmount=" + cargoAmount +
                ", xPos=" + xPos +
                ", yPos=" + yPos +
                '}';
    }

    @Override

    public Object clone() throws CloneNotSupportedException {

        return (Cargo) super.clone();
    }
    public static void serialize(Cargo cargo, String fileName) throws FileNotFoundException, IOException {

        try { var fileOutputStream = new FileOutputStream(fileName);
            var objOutputStream = new ObjectOutputStream(fileOutputStream);
            objOutputStream.writeObject(cargo);

            fileOutputStream.close();
            objOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static Cargo deserialize(String fileName) {
        Cargo cargo = null;

        try {
            var fileInputStream = new FileInputStream(fileName);
            var objectInputStream = new ObjectInputStream(fileInputStream);

            //read the binary file
            cargo = (Cargo) objectInputStream.readObject();

            objectInputStream.close();
            fileInputStream.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return cargo;
    }

}