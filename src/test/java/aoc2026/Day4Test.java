package aoc2026;

import static common.FileReader.readFile;
import static org.assertj.core.api.Assertions.assertThat;
import common.StopWatchGauge;
import common.Task;
import org.junit.jupiter.api.Test;

public class Day4Test {

    @Test
    public void testPart1Short() {
        long result = Day4.part1("rgbrgbrgbr");
        assertThat(result).isEqualTo(3);
    }

    @Test
    public void testPart1Short2() {
        long result = Day4.part1("?rv");
        assertThat(result).isEqualTo(2);
    }

    @Test
    public void testPart1Short3() {
        long result = Day4.part1("o??v???y");
        assertThat(result).isEqualTo(5);
    }

    @Test
    public void testPart1Short4() {
        long result = Day4.part1("??bg?v??");
        assertThat(result).isEqualTo(4);
    }

    @Test
    public void testPart1Short5() {
        long result = Day4.part1("??b?????");
        assertThat(result).isEqualTo(1);
    }

    @Test
    public void testPart1Short6() {
        long result = Day4.part1("""
                rgbrgbrgbr
                ?rv
                o??v???y
                ??bg?v??
                ??b?????
                ???
                """);
        assertThat(result).isEqualTo(16);
    }

    @Test
    public void testPart1Full() {
        String input = readFile("inputs/aoc2026/day4-full");
        long result = Day4.part1(input);
        assertThat(result).isEqualTo(8073L);
    }

    @Test
    public void testPart2Short6() {
        long result = Day4.part2("""
                rro??
                ?g
                ?g???
                ??r?????
                ??g?
                ??
                yy?v?o
                ???v
                b?g??
                ?y??v?or
                ????r?o
                ??
                ?????
                ?r??v?r
                """);
        assertThat(result).isEqualTo(1861);
    }

    @Test
    public void testPart2Full() {
        String input = readFile("inputs/aoc2026/day4-full");
        long result = Day4.part2(input);
        assertThat(result).isEqualTo(821L);
    }

    @Test
    public void measureSpeed() {
        String input = readFile("inputs/aoc2026/day4-full");
        StopWatchGauge.run(() -> Day4.part1(Day4.parse(input)), 100, Task.FIRST);
        StopWatchGauge.run(() -> Day4.part2(Day4.parse(input)), 100, Task.SECOND);
    }
}
