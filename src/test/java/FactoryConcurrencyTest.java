import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FactoryConcurrencyTest {

    @Test
    void twoThreadsCannotTakeSamePart() throws InterruptedException {
        Factory factory = new Factory();

        factory.addPart(PartType.HEAD);

        final List<PartType>[] result1 = new List[1];
        final List<PartType>[] result2 = new List[1];

        Thread t1 = new Thread(() -> result1[0] = factory.takeParts(1));
        Thread t2 = new Thread(() -> result2[0] = factory.takeParts(1));

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        int takenTotal = result1[0].size() + result2[0].size();

        assertEquals(1, takenTotal);

        Map<PartType, Integer> inventory = factory.getInventorySnapshot();
        for (PartType type : PartType.values()) {
            assertTrue(inventory.get(type) >= 0);
        }
    }
}