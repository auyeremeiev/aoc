package aoc2026;

import common.Pair;
import common.Point;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7 {

    public static String part1(String input) {
        Map<String, Definition> definitions = parse(input);
        return part1(definitions);
    }

    public static String part1(Map<String, Definition> definitions) {
        Point result = getLocation("SHOVEL", definitions);

        return result.stringify();
    }

    private static Point getLocation(String currentNode, Map<String, Definition> definitions) {
        Definition currentDefinition = definitions.get(currentNode);

        return switch (currentDefinition) {
            case Location l -> l.getLocation();
            case RelativeLocation rl -> RelativeLocation.getLocation(getLocation(rl.anotherPoint, definitions), rl.getOffset());
            case BetweenLocation bl ->
                    BetweenLocation.getLocation(getLocation(bl.getNodeA(), definitions), getLocation(bl.getNodeB(), definitions));
            default -> throw new IllegalStateException("Unexpected value: " + currentDefinition);
        };
    }

    public static String part2(String input) {
        Map<String, Definition> definitions = parse(input);
        return part2(definitions);
    }

    public static String part2(Map<String, Definition> definitions) {
        return "";
    }

    public static Map<String, Definition> parse(String input) {
        String[] lines = input.split("\n");
        List<Definition> definitions = Arrays.stream(lines).map(Day7::parseLine).toList();
        Map<String, Definition> result = new HashMap<>();
        definitions.forEach(it -> result.put(it.getNodeName(), it));

        return result;
    }

    public static Definition parseLine(String line) {
        Optional<Location> location = Location.tryParse(line);
        if (location.isPresent()) {
            return location.get();
        }

        Optional<RelativeLocation> relativeLocation = RelativeLocation.tryParse(line);
        if (relativeLocation.isPresent()) {
            return relativeLocation.get();
        }

        Optional<BetweenLocation> betweenLocation = BetweenLocation.tryParse(line);
        if (betweenLocation.isPresent()) {
            return betweenLocation.get();
        }

        throw new IllegalStateException("Unknown type of definition: " + line);
    }

    public static abstract class Definition {
        private final String nodeName;

        public Definition(String nodeName) {
            this.nodeName = nodeName;
        }

        public String getNodeName() {
            return nodeName;
        }
    }

    public static final class Location extends Definition {
        public static final String REGEX = "(\\w*?) is at (-?\\d*),(-?\\d*)";
        public static final Pattern PATTERN = Pattern.compile(REGEX);

        private final Point point;

        public Location(String nodeName, Point point) {
            super(nodeName);
            this.point = point;
        }

        public Point getPoint() {
            return point;
        }

        public Point getLocation() {
            return point;
        }

        public static Optional<Location> tryParse(String line) {
            Matcher matcher = PATTERN.matcher(line);
            if (!matcher.find()) {
                return Optional.empty();
            }

            return Optional.of(new Location(
                    matcher.group(1),
                    Point.of(Integer.valueOf(matcher.group(2)), Integer.valueOf(matcher.group(3)))
            ));
        }
    }

    public static final class RelativeLocation extends Definition {
        public static final String REGEX = "(\\w*) is ([-+]?\\d*),([-+]?\\d*) from (\\w*)";
        public static final Pattern PATTERN = Pattern.compile(REGEX);

        private final String anotherPoint;
        private final Pair<Integer, Integer> offset;

        public RelativeLocation(String nodeName, String anotherPoint, Pair<Integer, Integer> offset) {
            super(nodeName);
            this.anotherPoint = anotherPoint;
            this.offset = offset;
        }

        public String getAnotherPoint() {
            return anotherPoint;
        }

        public Pair<Integer, Integer> getOffset() {
            return offset;
        }

        public static Point getLocation(Point anotherPoint, Pair<Integer, Integer> offset) {
            return new Point(anotherPoint.getLeft() + offset.getLeft(), anotherPoint.getRight() + offset.getRight());
        }

        public static Optional<RelativeLocation> tryParse(String line) {
            Matcher matcher = PATTERN.matcher(line);
            if (!matcher.find()) {
                return Optional.empty();
            }

            return Optional.of(new RelativeLocation(
                    matcher.group(1),
                    matcher.group(4),
                    Pair.of(Integer.valueOf(matcher.group(2)), Integer.valueOf(matcher.group(3)))
            ));
        }
    }

    public static final class BetweenLocation extends Definition {
        public static final String REGEX = "(\\w*) is between (\\w*) and (\\w*)";
        public static final Pattern PATTERN = Pattern.compile(REGEX);

        private final String nodeA;
        private final String nodeB;

        public BetweenLocation(String nodeName, String nodeA, String nodeB) {
            super(nodeName);
            this.nodeA = nodeA;
            this.nodeB = nodeB;
        }

        public String getNodeA() {
            return nodeA;
        }

        public String getNodeB() {
            return nodeB;
        }

        public static Point getLocation(Point pointA, Point pointB) {
            int x = Math.min(pointA.getLeft(), pointB.getLeft()) +
                    ((Math.max(pointA.getLeft(), pointB.getLeft()) - Math.min(pointA.getLeft(), pointB.getLeft())) / 2);

            int y = Math.min(pointA.getRight(), pointB.getRight()) +
                    ((Math.max(pointA.getRight(), pointB.getRight()) - Math.min(pointA.getRight(), pointB.getRight())) / 2);

            return new Point(x, y);
        }

        public static Optional<BetweenLocation> tryParse(String line) {
            Matcher matcher = PATTERN.matcher(line);
            if (!matcher.find()) {
                return Optional.empty();
            }

            return Optional.of(new BetweenLocation(matcher.group(1), matcher.group(2), matcher.group(3)));
        }
    }
}
