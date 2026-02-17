import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Faction implements Runnable {

    private final String name;
    private final Factory factory;

    private final Map<PartType, Integer> ownParts = new EnumMap<>(PartType.class);

    private int robotsBuilt;

    public Faction(String name, Factory factory) {
        this.name = name;
        this.factory = factory;

        for (PartType type : PartType.values()) {
            ownParts.put(type, 0);
        }
    }

    private void addPart(PartType type) {
        int current = ownParts.get(type);
        ownParts.put(type, current + 1);
    }

    public String getName() {
        return name;
    }

    public int getRobotsBuilt() {
        return robotsBuilt;
    }

    public Map<PartType, Integer> getOwnPartsSnapshot() {
        return new EnumMap<>(ownParts);
    }

    @Override
    public void run() {
        for (int night = 0; night < 100; night++) {
            List<PartType> taken = factory.takeParts(5);
            for (PartType type : taken) {
                addPart(type);
            }

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        robotsBuilt = RobotBuilder.calculateMaxRobots(ownParts);
    }
}