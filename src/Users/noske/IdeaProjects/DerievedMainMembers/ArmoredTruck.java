//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Users.noske.IdeaProjects.DerievedMainMembers;

import Users.noske.IdeaProjects.interfaces.Prototype;
import Users.noske.IdeaProjects.mainMembers.WarMachine;
import Users.noske.IdeaProjects.misc.Cargo;

import java.io.*;

public class ArmoredTruck extends WarMachine implements Cloneable, Serializable {
    private boolean hasCargo;
    private Cargo.CargoType currentCargo;
    private Cargo cargo;

    public ArmoredTruck(int MakeYear, int CurrentHealth, int xPos, int yPos, int speed, boolean isNpc, boolean hasCargo, Cargo.CargoType currentCargo, int cargoAmount, Cargo cargo) {
        super(MakeYear, CurrentHealth, xPos, yPos, speed, isNpc);
        this.hasCargo = hasCargo;
        this.currentCargo = currentCargo;
        this.cargo = cargo;
    }
    public ArmoredTruck() {
        super();
        this.hasCargo = false;
        this.currentCargo = Cargo.CargoType.NONE;
        this.cargo = null;
    }
//    public ArmoredTruck(ArmoredTruck armoredTruck) {
//        super(armoredTruck.makeYear, armoredTruck.currentHealth, armoredTruck.xPos, armoredTruck.yPos, armoredTruck.speed, armoredTruck.isNpc);
//        this.hasCargo = armoredTruck.hasCargo;
//        this.currentCargo = armoredTruck.currentCargo;
//        this.cargo = new Cargo(armoredTruck.cargo.getCargoType(), armoredTruck.cargo.getXPos(), armoredTruck.cargo.getYPos());
//    }

    public void setHasCargo(boolean hasCargo) {
        this.hasCargo = hasCargo;
    }
    public Cargo getCargo() {
        return this.cargo;
    }

    public boolean getHasCargo() {
        return this.hasCargo;
    }

    public void setCurrentCargo(Cargo.CargoType currentCargo) {
        this.currentCargo = currentCargo;
    }

    public Cargo.CargoType getCurrentCargo() {
        return this.currentCargo;
    }

    public Cargo dropCargo() {
        if (this.currentHealth <= 0 && this.hasCargo) {
            return cargo;
        }
        else {
            return null;
        }
    }

    @Override
    public String toString() {
        return "ArmoredTruck{" +
                "hasCargo=" + hasCargo +
                ", currentCargo=" + currentCargo +
                ", cargo=" + cargo +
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

    public Object clone() throws CloneNotSupportedException {
        ArmoredTruck armoredTruckClone = (ArmoredTruck) super.clone();
        //armoredTruckClone.cargo = (Cargo) cargo.clone();
        return armoredTruckClone;
    }
    public static void serialize(ArmoredTruck armoredTruck, String fileName) throws FileNotFoundException, IOException {

        try { var fileOutputStream = new FileOutputStream(fileName);
            var objOutputStream = new ObjectOutputStream(fileOutputStream);
            objOutputStream.writeObject(armoredTruck);

            fileOutputStream.close();
            objOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static ArmoredTruck deserialize(String fileName) {
        ArmoredTruck armoredTruck = null;

        try {
            var fileInputStream = new FileInputStream(fileName);
            var objectInputStream = new ObjectInputStream(fileInputStream);

            //read the binary file
            armoredTruck = (ArmoredTruck) objectInputStream.readObject();

            objectInputStream.close();
            fileInputStream.close();


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return armoredTruck;
    }

}

