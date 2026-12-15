package aoc2026;

import static common.FileReader.readFile;
import static org.assertj.core.api.Assertions.assertThat;
import common.Point;
import common.StopWatchGauge;
import common.Task;
import org.junit.jupiter.api.Test;

public class Day6Test {

    @Test
    public void testPart1Short() {
        long result = Day6.part1("""
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
        """);
        assertThat(result).isEqualTo(6);
    }

    @Test
    public void testPart1Full() {
        String input = readFile("inputs/aoc2026/day6-full");
        long result = Day6.part1(input);
        assertThat(result).isEqualTo(1315L);
    }

    @Test
    public void testPart2Short6() {
        long result = Day6.part2("""
                7-8
                6-9,8
                1-4,6
                5-7,6,2
                9-2,4
                3-1
                8-3
                """, Point.of(11, 20), Point.of(10, 20), Point.of(12, 22)
        );
        assertThat(result).isEqualTo(6);
    }

    @Test
    public void testPart2Full() {
        String input = readFile("inputs/aoc2026/day6-full");
        long result = Day6.part2(input, Point.of(47, 30), Point.of(29, 59), Point.of(56, 35));
        assertThat(result).isEqualTo(821L);
    }

    @Test
    public void measureSpeed() {
        String input = readFile("inputs/aoc2026/day6-full");
        StopWatchGauge.run(() -> Day6.part1(Day6.parse(input)), 100, Task.FIRST);
        StopWatchGauge.run(() -> Day6.part2(Day6.parse(input), Point.of(47, 30), Point.of(29, 59), Point.of(56, 35)), 100, Task.SECOND);
    }
}
