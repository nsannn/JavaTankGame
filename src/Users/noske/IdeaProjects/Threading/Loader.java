package Users.noske.IdeaProjects.Threading;

import Users.noske.IdeaProjects.DerievedMainMembers.Tank;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

public class Loader extends Thread implements Runnable {
    private static List<Tank> tanksToDeserialize = new ArrayList<>();
    private static int LoadedTanksCount;
    @Override
    public void run() {
        try {
            FileInputStream fileIn = new FileInputStream("enemy_tanks.bin");
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);
            LoadedTanksCount = objectIn.readInt();
            for (int i = 0; i < LoadedTanksCount; i++) {
                Tank tank = (Tank) objectIn.readObject(); // Deserialize each tank
                tanksToDeserialize.add(tank);
                System.out.println(tanksToDeserialize.get(i)); // Print the tank
            }
            objectIn.close();
            fileIn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Tank> getTanksToDeserialize() {
        return tanksToDeserialize;
    }
    public static int getLoadedTanksCount() {
        return LoadedTanksCount;
    }
}
