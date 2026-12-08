package aoc2026;

import static common.FileReader.readFile;
import static org.assertj.core.api.Assertions.assertThat;
import aoc2025.Day11;
import common.Pair;
import common.StopWatchGauge;
import common.Task;
import java.util.List;
import org.junit.jupiter.api.Test;

public class Day2Test {

    @Test
    public void testPart1Short() {
        long result = Day2.part1("roygbv");
        assertThat(result).isEqualTo(11);
    }

    @Test
    public void testPart1Short2() {
        long result = Day2.part1("vbgyor");
        assertThat(result).isEqualTo(30);
    }

    @Test
    public void testPart1Short3() {
        long result = Day2.part1("vvvvvv");
        assertThat(result).isEqualTo(35);
    }

    @Test
    public void testPart1Short4() {
        long result = Day2.part1("obbvb");
        assertThat(result).isEqualTo(16);
    }

    @Test
    public void testPart1Full() {
        String input = readFile("inputs/aoc2026/day2-full");
        long result = Day2.part1(input);
        assertThat(result).isEqualTo(186276);
    }

    @Test
    public void testPart2Short() {
        long result = Day2.part2("rybryb");
        assertThat(result).isEqualTo(32);
    }

    @Test
    public void testPart2Short2() {
        long result = Day2.part2("vrvbvg");
        assertThat(result).isEqualTo(33);
    }

    @Test
    public void testPart2Short3() {
        long result = Day2.part2("groovyyoyo");
        assertThat(result).isEqualTo(55);
    }

    @Test
    public void testPart2Short4() {
        long result = Day2.part2("roygbvroygbvroygbv");
        assertThat(result).isEqualTo(103);
    }

    @Test
    public void testPart2Full() {
        String input = readFile("inputs/aoc2026/day2-full");
        long result = Day2.part2(input);
        assertThat(result).isEqualTo(186276);
    }

    @Test
    public void measureSpeed() {
        String input = readFile("inputs/aoc2026/day2-full");
        StopWatchGauge.run(() -> Day2.part1(input), 1000, Task.FIRST);
        StopWatchGauge.run(() -> Day2.part2(input), 100, Task.SECOND);
    }
}
