package aoc2026;

import static common.Number.isNatural;
import common.Point;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class Day3 {

    public static int part1(String input) {
        Set<Point> points = parse(input);

        return part1(points);
    }

    public static int part1(Set<Point> points) {
        Set<Rectangle> result = new HashSet<>();
        for (Point curPoint : points) {

            for (Point testingPoint : points) {
                if (curPoint.getLeft() < testingPoint.getLeft() && curPoint.getRight() < testingPoint.getRight() &&
                        testingPoint.getLeft() - curPoint.getLeft() == testingPoint.getRight() - curPoint.getRight()) {
                    if (points.contains(new Point(testingPoint.getLeft(), curPoint.getRight())) &&
                            points.contains(new Point(curPoint.getLeft(), testingPoint.getRight()))) {
                        result.add(new Rectangle(
                                curPoint,
                                new Point(curPoint.getLeft(), testingPoint.getRight()),
                                testingPoint,
                                new Point(curPoint.getLeft(), testingPoint.getRight())
                        ));

                    }
                }
            }
        }
        return result.size();
    }

    public static int part2(String input) {
        Set<Point> points = parse(input);

        return part2(points);
    }

    public static int part2(Set<Point> points) {
        Set<RectangleP2> result = new HashSet<>();
        for (Point curPoint : points) {

            for (Point testingPoint : points) {
                if (curPoint.getLeft() <= testingPoint.getLeft() && curPoint.getRight() <= testingPoint.getRight()
                    && !curPoint.equals(testingPoint)) {
                    Optional<Point> leftBottomPoint = getLeftBottomPoint(curPoint, testingPoint);
                    Optional<Point> rightUpperPoint = getRightUpperPoint(curPoint, testingPoint);
                    if (leftBottomPoint.isPresent() && points.contains(leftBottomPoint.get())
                            && rightUpperPoint.isPresent() && points.contains(rightUpperPoint.get())) {
                        result.add(new RectangleP2(
                                curPoint,
                                rightUpperPoint.get(),
                                testingPoint,
                                leftBottomPoint.get()
                        ));

                    }
                }
            }
        }
        return result.size();
    }

    private static Optional<Point> getRightUpperPoint(Point upperLeft, Point downRight) {
        double x = (double) (upperLeft.getLeft() + downRight.getLeft() + upperLeft.getRight() - downRight.getRight()) / 2;
        double y = (double) (upperLeft.getRight() + downRight.getRight() + downRight.getLeft() - upperLeft.getLeft()) / 2;

        if (!isNatural(x) || !isNatural(y)) {
            return Optional.empty();
        }

        return Optional.of(new Point((int) x, (int) y));
    }

    private static Optional<Point> getLeftBottomPoint(Point upperLeft, Point downRight) {
        double x = (double) (upperLeft.getLeft() + downRight.getLeft() - upperLeft.getRight() + downRight.getRight()) / 2;
        double y = (double) (upperLeft.getRight() + downRight.getRight() - downRight.getLeft() + upperLeft.getLeft()) / 2;

        if (!isNatural(x) || !isNatural(y)) {
            return Optional.empty();
        }

        return Optional.of(new Point((int) x, (int) y));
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

    public record Rectangle(Point leftUp, Point rightUp, Point rightBottom, Point leftBottom) {
    }

    public record RectangleP2(Point leftUp, Point rightUp, Point rightBottom, Point leftBottom) {

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }

            RectangleP2 rectangle = (RectangleP2) o;

            try {
                Set<Point> allPoints = Set.of(leftUp, rightUp, rightBottom, leftBottom);
                Set<Point> allPointsOfOther = Set.of(rectangle.leftUp, rectangle.rightUp, rectangle.rightBottom, rectangle.leftBottom);
                return allPoints.size() == allPointsOfOther.size() && allPoints.containsAll(allPointsOfOther);
            } catch (Exception ex) {
                throw ex;
            }

        }

        @Override
        public int hashCode() {
            int result = leftUp != null ? leftUp.hashCode() : 0;
            result = result + (rightUp != null ? rightUp.hashCode() : 0);
            result = result + (rightBottom != null ? rightBottom.hashCode() : 0);
            result = result + (leftBottom != null ? leftBottom.hashCode() : 0);
            return result;
        }
    }
}
