package aoc2026;

import static common.Number.isNatural;
import common.Point;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class Day4 {

    public static int part1(String input) {
        Set<Point> points = parse(input);

        return part1(points);
    }

    public static int part1(Set<Point> points) {
        return 0;
    }

    public static int part2(String input) {
        Set<Point> points = parse(input);

        return part2(points);
    }

    public static int part2(Set<Point> points) {
        return 0;
    }

    public static Set<Point> parse(String input) {
        Set<Point> points = new HashSet<>();
        String[] lines = input.split("\n");
        for (int i = 0; i < lines.length; i++) {
            for (int j = 0; j < lines[i].length(); j++) {
                if (lines[i].charAt(j) == '#') {
                    points.add(Point.of(i, j));
                }
            }
        }

        return points;
    }
}
