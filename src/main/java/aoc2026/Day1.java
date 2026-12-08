package aoc2026;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day1 {

    public static long part1(String input) {
        return part1(Day1.parse(input));
    }

    public static Long part1(List<Long> input) {
        Map<Long, Long> map = new HashMap<>();

        input.forEach(it -> map.put(it, map.getOrDefault(it, 0L) + 1));

        Set<Long> goneThrough = new HashSet<>();

        long[] top = new long[3];
        input.forEach(it -> {
            if (!goneThrough.contains(it)) {
                for (int i = 0; i < top.length; i++) {
                    if (map.getOrDefault(top[i], Long.MIN_VALUE) < map.get(it)) {
                        long currentTop = top[i];
                        top[i] = it;

                        i = i + 1;
                        while (i < top.length) {
                            long temp = top[i];
                            top[i] = currentTop;
                            currentTop = temp;
                            i++;
                        }
                    }
                }
                goneThrough.add(it);
            }
        });

        return Arrays.stream(top).reduce(1L, (a, b) -> a * b);
    }

    public static long part2(String input) {
        return part2(Day1.parse(input));
    }

    public static Long part2(List<Long> input) {
        Map<Long, Long> map = new HashMap<>();

        input.forEach(it -> map.put(it, map.getOrDefault(it, 0L) + 1));

        Set<Long> goneThrough = new HashSet<>();

        long[] top = new long[3];
        input.forEach(it -> {
            if (!goneThrough.contains(it)) {
                for (int i = 0; i < top.length; i++) {
                    if (map.getOrDefault(top[i], Long.MAX_VALUE) > map.get(it)) {
                        long currentTop = top[i];
                        top[i] = it;

                        i = i + 1;
                        while (i < top.length) {
                            long temp = top[i];
                            top[i] = currentTop;
                            currentTop = temp;
                            i++;
                        }
                    }
                }
                goneThrough.add(it);
            }
        });

        return Arrays.stream(top).reduce(1L, (a, b) -> a * b);
    }

    public static final List<Long> parse(String input) {
        return Arrays.stream(input.split("\n")).map(Long::parseLong).toList();
    }
}
