import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RobotBuilderTest {

    @Test
    void shouldReturnZeroWhenNotEnoughParts() {
        Map<PartType, Integer> parts = new EnumMap<>(PartType.class);
        parts.put(PartType.HEAD, 0);
        parts.put(PartType.TORSO, 0);
        parts.put(PartType.HAND, 1);
        parts.put(PartType.FEET, 1);

        int robots = RobotBuilder.calculateMaxRobots(parts);

        assertEquals(0, robots);
    }

    @Test
    void shouldCalculateCorrectNumberOfRobots() {
        Map<PartType, Integer> parts = new EnumMap<>(PartType.class);
        parts.put(PartType.HEAD, 3);
        parts.put(PartType.TORSO, 5);
        parts.put(PartType.HAND, 10);
        parts.put(PartType.FEET, 8);

        int robots = RobotBuilder.calculateMaxRobots(parts);
        
        assertEquals(3, robots);
    }
}