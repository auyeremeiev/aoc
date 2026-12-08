package aoc2026;

import static common.FileReader.readFile;
import static org.assertj.core.api.Assertions.assertThat;
import common.StopWatchGauge;
import common.Task;
import java.util.List;
import org.junit.jupiter.api.Test;

public class Day1Test {

    @Test
    public void testPart1Short() {
        String input = readFile("inputs/aoc2026/day1-short");
        long result = Day1.part1(input);
        assertThat(result).isEqualTo(186276);
    }

    @Test
    public void testPart1Full() {
        String input = readFile("inputs/aoc2026/day1-full");
        long result = Day1.part1(input);
        assertThat(result).isEqualTo(186276);
    }

    @Test
    public void testPart2Short() {
        String input = readFile("inputs/aoc2026/day1-short");
        long result = Day1.part2(input);
        assertThat(result).isEqualTo(193050);
    }

    @Test
    public void testPart2Full() {
        String input = readFile("inputs/aoc2026/day1-full");
        long result = Day1.part2(input);
        assertThat(result).isEqualTo(186276);
    }

    @Test
    public void measureSpeed() {
        List<Long> input = Day1.parse(readFile("inputs/aoc2026/day1-full"));
        StopWatchGauge.run(() -> Day1.part2(input), 1000, Task.FIRST);
        StopWatchGauge.run(() -> Day1.part2(input), 100, Task.SECOND);
    }
}
