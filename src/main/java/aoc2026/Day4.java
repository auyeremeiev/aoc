package aoc2026;

import org.apache.logging.log4j.util.Strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day4 {

    private static final Character WILDCARD = '?';

    public static int part1(String input) {
        List<String> parse = parse(input);
        return part1(parse);
    }

    public static Integer part1(List<String> parse) {
        return parse.stream().map(Day4::getResultForSequence).reduce(0, Integer::sum);
    }

    private static int getResultForSequence(String input) {
        StringBuilder currentSequence = new StringBuilder(String.valueOf(input.charAt(0)));

        while (currentSequence.length() < input.length()) {
            if (isResult(currentSequence.toString(), input)) {
                return currentSequence.length();
            }

            currentSequence.append(input.charAt(currentSequence.length()));
        }

        return currentSequence.length();
    }

    // abc <-> a?c
    private static boolean isResult(String currentSequence, String input) {
        int currentBeginning = 0;
        Map<Integer, Character> replacedWildcards = new HashMap<>();
        while(currentBeginning < input.length()) {
            if (!matchPatternWithCutOff(currentSequence, input, currentBeginning, replacedWildcards)) {
                return false;
            }

            // [0 1 2] 3 4 5 6 7
            currentBeginning += currentSequence.length();
        }

        return true;
    }

    private static boolean matchPatternWithCutOff(String pattern, String input, int from, Map<Integer, Character> replacedWildcards) {
        int i = from;
        while (i < from + pattern.length() && i < input.length()) {
            int patternIndex = i - from;
            char currentPatternChar = pattern.charAt(patternIndex);

            if (input.charAt(i) == WILDCARD) {
                i++;
                continue;
            }

            if (currentPatternChar == WILDCARD) {
                if (!replacedWildcards.containsKey(patternIndex)) {
                    replacedWildcards.put(patternIndex, input.charAt(i));
                }

                if (replacedWildcards.containsKey(patternIndex) && replacedWildcards.get(patternIndex) != input.charAt(i)) {
                    return false;
                }
                i++;
                continue;
            }

            if (currentPatternChar != input.charAt(i)) {
                return false;
            }

            i++;
        }

        return true;
    }


    public static int part2(String input) {
        List<String> parse = parse(input);
        return part2(parse);
    }

    public static Integer part2(List<String> parse) {
        return Day4.getResultForSequence(String.join("", parse));
    }

    public static List<String> parse(String input) {
        return Arrays.asList(input.split("\n"));
    }

}
