import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Factory implements Runnable {

    private final Map<PartType, Integer> inventory = new EnumMap<>(PartType.class);
    private final Random random = new Random();

    public Factory() {
        for (PartType type : PartType.values()) {
            inventory.put(type, 0);
        }
    }

    public synchronized void addPart(PartType type) {
        int current = inventory.get(type);
        inventory.put(type, current + 1);
    }


    public synchronized List<PartType> takeParts(int maxCount) {
        List<PartType> result = new ArrayList<>();
        int remaining = maxCount;

        while (remaining > 0) {
            boolean tookSomething = false;

            for (PartType type : PartType.values()) {
                int count = inventory.get(type);
                if (count > 0 && remaining > 0) {
                    inventory.put(type, count - 1);
                    result.add(type);
                    remaining--;
                    tookSomething = true;
                }
            }

            if (!tookSomething) {
                break;
            }
        }

        return result;
    }


    public synchronized Map<PartType, Integer> getInventorySnapshot() {
        return new EnumMap<>(inventory);
    }

    @Override
    public void run() {
        for (int day = 0; day < 100; day++) {
            int partsToday = 1 + random.nextInt(10);

            for (int i = 0; i < partsToday; i++) {
                int index = random.nextInt(PartType.values().length);
                PartType type = PartType.values()[index];
                addPart(type);
            }

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}