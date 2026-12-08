package aoc2026;

import static common.FileReader.readFile;
import static org.assertj.core.api.Assertions.assertThat;
import common.StopWatchGauge;
import common.Task;
import org.junit.jupiter.api.Test;

public class Day3Test {

    @Test
    public void testPart1Short() {
        long result = Day3.part1("""
                #...#
                .....
                .....
                .....
                #...#
        """);
        assertThat(result).isEqualTo(1);
    }

    @Test
    public void testPart1Short2() {
        long result = Day3.part1("""
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """);
        assertThat(result).isEqualTo(1);
    }

    @Test
    public void testPart1Short3() {
        long result = Day3.part1("""
                #..#
                .##.
                .##.
                #..#
                """);
        assertThat(result).isEqualTo(2);
    }

    @Test
    public void testPart1Short4() {
        long result = Day3.part1("""
                #...#
                .....
                ..#.#
                .....
                #.#.#
                """);
        assertThat(result).isEqualTo(2);
    }

    @Test
    public void testPart1Short5() {
        long result = Day3.part1("""
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """);
        assertThat(result).isEqualTo(5);
    }

    @Test
    public void testPart1Short6() {
        long result = Day3.part1("""
                #####
                #####
                #####
                #####
                #####
                """);
        assertThat(result).isEqualTo(30);
    }

    @Test
    public void testPart1Full() {
        String input = readFile("inputs/aoc2026/day3-full");
        long result = Day3.part1(input);
        assertThat(result).isEqualTo(270L);
    }

    @Test
    public void testPart2Short() {
        long result = Day3.part2("""
                #...#
                .....
                .....
                .....
                #...#
        """);
        assertThat(result).isEqualTo(1);
    }

    @Test
    public void testPart2Short2() {
        long result = Day3.part2("""
                .#...
                ....#
                .....
                #....
                ...#.
                """);
        assertThat(result).isEqualTo(1);
    }

    @Test
    public void testPart2Short3() {
        long result = Day3.part2("""
                #..#
                .##.
                .##.
                #..#
                """);
        assertThat(result).isEqualTo(2);
    }

    @Test
    public void testPart2Short4() {
        long result = Day3.part2("""
                #...#
                .....
                ..#.#
                .....
                #.#.#
                """);
        assertThat(result).isEqualTo(2);
    }

    @Test
    public void testPart2Short7() {
        long result = Day3.part2("""
                ...#...
                .......
                .......
                #.....#
                .......
                .......
                ...#...
                """);
        assertThat(result).isEqualTo(1);
    }

    @Test
    public void testPart2Short5() {
        long result = Day3.part2("""
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
                """);
        assertThat(result).isEqualTo(6);
    }

    @Test
    public void testPart2Short6() {
        long result = Day3.part2("""
                #######
                #######
                #######
                #######
                #######
                #######
                #######
                """);
        assertThat(result).isEqualTo(196);
    }

    @Test
    public void testPart2Full() {
        String input = readFile("inputs/aoc2026/day3-full");
        long result = Day3.part2(input);
        assertThat(result).isEqualTo(821L);
    }

    @Test
    public void measureSpeed() {
        String input = readFile("inputs/aoc2026/day3-full");
        StopWatchGauge.run(() -> Day3.part1(Day3.parse(input)), 100, Task.FIRST);
        StopWatchGauge.run(() -> Day3.part2(Day3.parse(input)), 100, Task.SECOND);
    }
}
