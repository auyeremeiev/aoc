package aoc2026;

import static common.FileReader.readFile;
import static org.assertj.core.api.Assertions.assertThat;
import common.Point;
import common.StopWatchGauge;
import common.Task;
import org.junit.jupiter.api.Test;

public class Day7Test {

    @Test
    public void testPart1Short() {
        String result = Day7.part1("""
        A is at 10606,13707
        B is +17,-161 from A
        C is -91,+60 from D
        E is at 10379,13888
        G is +0,-0 from H
        SHOVEL is between F and C
        F is at 9960,13817
        D is between E and B
        """);
        assertThat(result).isEqualTo("10185,13797");
    }

    @Test
    public void testPart1Full() {
        String input = readFile("inputs/aoc2026/day7-full");
        String result = Day7.part1(input);
        assertThat(result).isEqualTo("18515,-59602");
    }

    @Test
    public void testPart2Short6() {
        String result = Day7.part2("""
                7-8
                6-9,8
                1-4,6
                5-7,6,2
                9-2,4
                3-1
                8-3
                """
        );
        assertThat(result).isEqualTo("10185,13797");
    }

    @Test
    public void testPart2Full() {
        String input = readFile("inputs/aoc2026/day6-full");
        String result = Day7.part2(input);
        assertThat(result).isEqualTo("10185,13797");
    }

    @Test
    public void measureSpeed() {
        String input = readFile("inputs/aoc2026/day6-full");
        StopWatchGauge.run(() -> Day7.part1(Day7.parse(input)), 100, Task.FIRST);
        StopWatchGauge.run(() -> Day7.part2(Day7.parse(input)), 100, Task.SECOND);
    }
}
