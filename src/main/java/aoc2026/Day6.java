package aoc2026;

import common.ListUtils;
import common.Number;
import common.Pair;
import common.Point;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Day6 {

    public static int part1(String input) {
        List<Pair<Integer, List<Integer>>> adjencyList = parse(input);
        return part1(adjencyList);
    }

    public static Integer part1(List<Pair<Integer, List<Integer>>> adjencyList) {
        Map<Integer, Set<Integer>> fullAl = new HashMap<>();

        adjencyList.forEach(it -> {
            List<Integer> adjacencyNodes = it.getRight();

            if (!fullAl.containsKey(it.getLeft())) {
                fullAl.put(it.getLeft(), new HashSet<>());
            }
            fullAl.get(it.getLeft()).addAll(it.getRight());

            adjacencyNodes.forEach(node -> fullAl.computeIfAbsent(node, (key) -> new HashSet<>()).add(it.getLeft()));
        });

        Integer corner = findCorner(fullAl);
        int dimension = (int) Math.sqrt(fullAl.size());
        int numberOfDiagonalSteps = dimension / 2;

        Integer currentNode = corner;
        Set<Integer> parents = new HashSet<>();
        for (int i = 0; i < numberOfDiagonalSteps; i++) {
            var diagonalMoveResult = makeDiagonalStep(currentNode, fullAl, parents);

            currentNode = diagonalMoveResult.getLeft();
            parents = diagonalMoveResult.getRight();
        }

        return currentNode;
    }

    private static Pair<Integer, Set<Integer>> makeDiagonalStep(
            Integer currentNode,
            Map<Integer, Set<Integer>> adjacencyList,
            Set<Integer> parents
    ) {
        Set<Integer> newParents = adjacencyList.get(currentNode).stream().filter(it -> !parents.contains(it)).collect(Collectors.toSet());

        List<Integer> list = newParents.stream()
                .flatMap((Integer key) -> adjacencyList.get(key).stream())
                .filter(it -> !Objects.equals(it, currentNode))
                .toList();

        return Pair.of(findSharedNote(list), newParents);
    }

    private static Integer findSharedNote(List<Integer> nodes) {
        Set<Integer> occurrences = new HashSet<>();
        for (Integer node : nodes) {
            if (occurrences.contains(node)) {
                return node;
            }
            occurrences.add(node);
        }

        throw new IllegalStateException("Didn't find sharedNode. Error in algorithm");
    }

    private static Integer findCorner(Map<Integer, Set<Integer>> fullAl) {
        for (Map.Entry<Integer, Set<Integer>> entry : fullAl.entrySet()) {
            if (entry.getValue().size() == 2) {
                return entry.getKey();
            }
        }

        throw new IllegalStateException("Didn't find a corner. Mistake in algorithm");
    }

    public static int part2(String input, Point p1, Point p2, Point p3) {
        List<Pair<Integer, List<Integer>>> adjencyList = parse(input);
        return part2(adjencyList, p1, p2, p3);
    }

    public static Integer part2(List<Pair<Integer, List<Integer>>> adjencyList, Point p1, Point p2, Point p3) {
        Map<Integer, Set<Integer>> fullAl = new HashMap<>();

        adjencyList.forEach(it -> {
            List<Integer> adjacencyNodes = it.getRight();

            if (!fullAl.containsKey(it.getLeft())) {
                fullAl.put(it.getLeft(), new HashSet<>());
            }
            fullAl.get(it.getLeft()).addAll(it.getRight());

            adjacencyNodes.forEach(node -> fullAl.computeIfAbsent(node, (key) -> new HashSet<>()).add(it.getLeft()));
        });

        List<List<Integer>> grid = buildGrid(fullAl);

        Point curPoint2026 = null;

        for (int i = 0; i < grid.size(); i++) {
            for (int j = 0; j < grid.size(); j++) {
                if (grid.get(i).get(j).equals(2026)) {
                    curPoint2026 = Point.of(i, j);
                }
            }
        }

        return Number.concat(curPoint2026.getLeft() + 20, curPoint2026.getRight() + 26);
    }

    private static List<List<Integer>> buildGrid(Map<Integer, Set<Integer>> fullAl) {
        int dimension = (int) Math.sqrt(fullAl.size());

        Integer corner = findCorner(fullAl);
        List<List<Integer>> grid = ListUtils.initMatrix(dimension, null);
        grid.get(0).set(0, corner);

        Integer currentDiagonal = makeDiagonalStep(corner, fullAl, Set.of()).getLeft();
        Point currentStartingNodeCoordinates = new Point(0, 1);
        Integer currentStartingNode = fullAl.get(corner).stream().findFirst().get();

        Set<Integer> pastLayers = new HashSet<>();
        pastLayers.add(corner);

        for (int i = 1; i < dimension - 1; i++) {
            grid.get(i).set(i, currentDiagonal);
            grid.get(0).set(i, currentStartingNode);

            Set<Integer> processedLayer = processNextLayer(
                    pastLayers,
                    currentStartingNode,
                    currentDiagonal,
                    currentStartingNodeCoordinates,
                    fullAl,
                    grid
            );
            pastLayers.addAll(processedLayer);

            currentDiagonal = makeDiagonalStep(currentDiagonal, fullAl, pastLayers).getLeft();
            currentStartingNode = fullAl.get(currentStartingNode)
                    .stream()
                    .filter(it -> !pastLayers.contains(it))
                    .filter(it -> fullAl.get(it).size() <= 3)
                    .findFirst()
                    .orElseThrow();

            currentStartingNodeCoordinates = Point.of(0, currentStartingNodeCoordinates.getRight() + 1);
        }

        grid.get(dimension - 1).set(dimension - 1, currentDiagonal);
        grid.get(0).set(dimension - 1, currentStartingNode);

        Set<Integer> processedLayer = processNextLayer(
                pastLayers,
                currentStartingNode,
                currentDiagonal,
                currentStartingNodeCoordinates,
                fullAl,
                grid
        );
        pastLayers.addAll(processedLayer);

        return grid;
    }

    private static Set<Integer> processNextLayer(
            Set<Integer> pastLayers,
            Integer startingNode,
            Integer diagonalAnchor,
            Point startingNodeCoordinates,
            Map<Integer, Set<Integer>> adj,
            List<List<Integer>> grid
    ) {
        Set<Integer> currentLayer = new HashSet<>();
        currentLayer.add(startingNode);
        Optional<Integer> currentNode = getNextNode(pastLayers, null, diagonalAnchor, startingNode, adj);

        Integer previousNode = startingNode;
        int row = 1;
        while (!currentNode.get().equals(diagonalAnchor)) {
            currentLayer.add(currentNode.get());

            grid.get(row).set(startingNodeCoordinates.getRight(), currentNode.get());
            Optional<Integer> nextNode = getNextNode(pastLayers, previousNode, diagonalAnchor, currentNode.get(), adj);
            previousNode = currentNode.get();
            currentNode = nextNode;
            row++;
        }

        currentLayer.add(diagonalAnchor);

        // diagonal should be marked as a setup for the next layer.

        currentNode = getNextNode(pastLayers, previousNode, diagonalAnchor, diagonalAnchor, adj);
        previousNode = diagonalAnchor;
        int column = row - 1;
        while (!currentNode.isEmpty()) {
            currentLayer.add(currentNode.get());

            grid.get(row).set(column, currentNode.get());
            Optional<Integer> nextNode = getNextNode(pastLayers, previousNode, diagonalAnchor, currentNode.get(), adj);
            previousNode = currentNode.get();
            currentNode = nextNode;
            column--;
        }

        return currentLayer;
    }

    private static Optional<Integer> getNextNode(
            Set<Integer> pastLayers,
            Integer lastNode,
            Integer diagonalAnchor,
            Integer currentNode,
            Map<Integer, Set<Integer>> adj
    ) {
        Set<Integer> adjNodes = adj.get(currentNode).stream().filter(it -> !pastLayers.contains(it)).filter(it -> {
            if (lastNode == null) {
                return true;
            }
            return !it.equals(lastNode);
        }).collect(Collectors.toSet());

        if (adjNodes.contains(diagonalAnchor)) {
            return Optional.of(diagonalAnchor);
        }

        List<Integer> nextNodesCandidates = adjNodes.stream()
                .filter(adjNode -> adj.get(adjNode).stream().anyMatch(pastLayers::contains))
                .toList();

        if (nextNodesCandidates.size() > 1) {
            throw new IllegalStateException("Found multiple aligned nodes. Shouldn't happen");
        }

        return nextNodesCandidates.stream().findFirst();
    }

    public static List<Pair<Integer, List<Integer>>> parse(String input) {
        String[] lines = input.split("\n");
        return Arrays.stream(lines).map(Day6::parseLine).toList();
    }

    public static Pair<Integer, List<Integer>> parseLine(String line) {
        String[] parts = line.split("-");
        String fromNodeNumber = parts[0];

        List<Integer> adjacencyList = Arrays.stream(parts[1].split(",")).map(Integer::valueOf).toList();
        return Pair.of(Integer.valueOf(fromNodeNumber), adjacencyList);
    }

}
