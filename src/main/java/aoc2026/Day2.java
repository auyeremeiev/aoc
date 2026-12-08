package aoc2026;

import common.ArraysUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day2 {

    private static final String SEQUENCE = "roygbv";

    public static int part1(String input) {
        int[][] distance = createDistanceMatrix();

        int sum = getDistance('r', input.charAt(0), distance);
        char currentChar = input.charAt(0);
        for (int i = 1; i < input.length(); i++) {
            char charNextChar = input.charAt(i);
            sum += getDistance(currentChar, charNextChar, distance);
            currentChar = charNextChar;
        }

        return sum;
    }

    public static int getDistance(Character firstChar, Character secondChar, int[][] distanceMatrix) {
        return distanceMatrix[SEQUENCE.indexOf(firstChar)][SEQUENCE.indexOf(secondChar)];
    }

    public static long part2(String input) {
        int[][] distanceMatrix = createDistanceMatrix();
        Map<Character, Integer> occurrences = new HashMap<>();

        input.chars().mapToObj(it -> (char) it)
                .forEach(it -> occurrences.put(it, occurrences.getOrDefault(it, 0) + 1));

        Character[] distinctChars = distinctChars(occurrences);

        sortSequence(distinctChars, distanceMatrix);
        List<Character> expanded = expandWithOccurrences(distinctChars, occurrences);
        return part1(expanded.stream().map(String::valueOf).collect(Collectors.joining()));
    }

    private static List<Character> expandWithOccurrences(Character[] distinctChars, Map<Character, Integer> occurrences) {
        List<Character> result = new ArrayList<>();

        for (int i = 0; i < distinctChars.length; i++) {
            for (int j = 0; j < occurrences.getOrDefault(distinctChars[i], 0); j++) {
                result.add(distinctChars[i]);
            }
        }

        return result;
    }

    private static void sortSequence(Character[] distinctChars, int[][] distanceMatrix) {
        Character currentChar = 'r';

        Character nextChar = findMostDistanceChar(currentChar, distinctChars, 0, distanceMatrix);
        ArraysUtils.swap(distinctChars, 0, ArraysUtils.charAt(distinctChars, nextChar));

        currentChar = nextChar;
        for (int i = 1; i < distinctChars.length; i++) {
            nextChar = findMostDistanceChar(currentChar, distinctChars, i, distanceMatrix);
            ArraysUtils.swap(distinctChars, distinctChars[i], nextChar);
            currentChar = nextChar;
        }
    }

    public static Character findMostDistanceChar(Character curCharacter, Character[] distinctChars, int startingIndex, int[][] distanceMatrix) {
        int biggestDistance = 0;
        Character result = null;
        for (int i = startingIndex; i < distinctChars.length; i++) {
            int distance = getDistance(curCharacter, distinctChars[i], distanceMatrix);
            if (distance >= biggestDistance) {
                biggestDistance = distance;
                result = distinctChars[i];
            }
        }

        return result;
    }

    private static Character[] distinctChars(Map<Character, Integer> occurrences) {
        Map<Character, Integer> occurrencesWithR = new HashMap<>(occurrences);

        return occurrences.keySet().toArray(new Character[0]);
    }

    private static int[][] createDistanceMatrix() {
        int[][] distance =  new int[SEQUENCE.length()][SEQUENCE.length()];

        for (int i = 0; i < SEQUENCE.length(); i++) {
            for (int j = 0; j < SEQUENCE.length(); j++) {
                if (i < j) {
                    distance[i][j] = j - i;
                } else if (i == j) {
                    distance[i][j] = 6;
                } else {
                    distance[i][j] = SEQUENCE.length() - i + j;
                }
            }
        }
        return distance;
    }
}
