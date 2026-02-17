import java.util.Map;

public class RobotBuilder {


    public static int calculateMaxRobots(Map<PartType, Integer> parts) {
        int heads = parts.getOrDefault(PartType.HEAD, 0);
        int torsos = parts.getOrDefault(PartType.TORSO, 0);
        int hands = parts.getOrDefault(PartType.HAND, 0);
        int feet = parts.getOrDefault(PartType.FEET, 0);

        int robotsByHead = heads;
        int robotsByTorso = torsos;
        int robotsByHands = hands / 2;
        int robotsByFeet = feet / 2;


        return Math.min(
                Math.min(robotsByHead, robotsByTorso),
                Math.min(robotsByHands, robotsByFeet)
        );
    }
}