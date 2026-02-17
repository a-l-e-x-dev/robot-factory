import java.util.Map;

public class Simulation {

    public static void main(String[] args) throws InterruptedException {
        Factory factory = new Factory();
        Faction world = new Faction("World", factory);
        Faction wednesday = new Faction("Wednesday", factory);

        Thread factoryThread = new Thread(factory);
        Thread worldThread = new Thread(world);
        Thread wednesdayThread = new Thread(wednesday);

        factoryThread.start();
        worldThread.start();
        wednesdayThread.start();

        factoryThread.join();
        worldThread.join();
        wednesdayThread.join();

        Map<PartType, Integer> factoryParts = factory.getInventorySnapshot();
        System.out.println("Остаток деталей на фабрике:");
        for (PartType type : PartType.values()) {
            System.out.println(type + ": " + factoryParts.get(type));
        }

        System.out.println("Роботов у фракции World: " + world.getRobotsBuilt());

        System.out.println("Роботов у фракции Wednesday: " + wednesday.getRobotsBuilt());

        if (world.getRobotsBuilt() > wednesday.getRobotsBuilt()) {
            System.out.println("Победила фракция World");
        } else if (world.getRobotsBuilt() < wednesday.getRobotsBuilt()) {
            System.out.println("Победила фракция Wednesday");
        } else {
            System.out.println("Ничья");
        }
    }
}