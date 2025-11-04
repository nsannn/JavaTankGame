package Users.noske.IdeaProjects.Threading;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class Saver extends Thread implements Runnable {

    private int savedTanks;
    private List<Tank> tanksToSerialize;

    public Saver(List<Tank> tanks, int tankCount) {
        super();
        this.tanksToSerialize = tanks;
        this.savedTanks = tankCount;
    }

    @Override
    public void run() {
        try {
            FileOutputStream fileOut = new FileOutputStream("enemy_tanks.bin");
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);
            objectOut.writeInt(savedTanks); // Write the number of tanks
            System.out.println(savedTanks);
            for (Tank tank : tanksToSerialize) {
                objectOut.writeObject(tank); // Serialize each tank
                System.out.println("Serialized tank: " + tank);
            }
            objectOut.close();
            fileOut.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}