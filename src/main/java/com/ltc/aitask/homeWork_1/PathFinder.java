package com.ltc.aitask.homeWork_1;
import java.io.IOException;
import java.util.*;

public class PathFinder {

    private static class NodeEntry {
        int nodeId;
        double fCost;
        double gCost;

        NodeEntry(int nodeId, double fCost, double gCost) {
            this.nodeId = nodeId;
            this.fCost = fCost;
            this.gCost = gCost;
        }
    }

    public interface HeuristicFunction {
        double calculate(Types.Node from, Types.Node to);
    }

    public static Types.PathResult findPath(Types.Graph graph, int startNode, int goalNode, HeuristicFunction heuristic) {
        long startTime = System.nanoTime();

        // Initialize g-costs to positive infinity
        Map<Integer, Double> gCosts = new HashMap<>();
        for (Integer nodeId : graph.nodes.keySet()) {
            gCosts.put(nodeId, Double.POSITIVE_INFINITY);
        }
        gCosts.put(startNode, 0.0);

        Map<Integer, Integer> predecessor = new HashMap<>();

        PriorityQueue<NodeEntry> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(a -> a.fCost));

        priorityQueue.add(new NodeEntry(startNode, heuristic.calculate(graph.nodes.get(startNode), graph.nodes.get(goalNode)), 0.0));
        int pushCount = 1;
        int expandedCount = 0;
        int maxFrontierSize = 1;

        if (!graph.nodes.containsKey(startNode) || !graph.nodes.containsKey(goalNode)) {
            double executionTime = (System.nanoTime() - startTime) / 1e9;
            return new Types.PathResult(false, 0.0, Collections.emptyList(), expandedCount, pushCount, maxFrontierSize, executionTime);
        }

        while (!priorityQueue.isEmpty()) {
            NodeEntry currentNode = priorityQueue.poll();

            double bestGCost = gCosts.getOrDefault(currentNode.nodeId, Double.POSITIVE_INFINITY);
            if (currentNode.gCost > bestGCost) {
                continue;
            }

            expandedCount++;

            if (currentNode.nodeId == goalNode) {
                double executionTime = (System.nanoTime() - startTime) / 1e9;
                // Reconstruct the path
                List<Integer> reconstructedPath = new ArrayList<>();
                int pathNode = goalNode;
                while (pathNode != startNode) {
                    reconstructedPath.add(pathNode);
                    pathNode = predecessor.get(pathNode);
                }
                reconstructedPath.add(startNode);
                Collections.reverse(reconstructedPath);
                return new Types.PathResult(true, gCosts.get(goalNode), reconstructedPath, expandedCount, pushCount, maxFrontierSize, executionTime);
            }

            List<Types.Edge> adjacentNodes = graph.adj.get(currentNode.nodeId);
            if (adjacentNodes != null) {
                for (Types.Edge edge : adjacentNodes) {
                    double tentativeGCost = currentNode.gCost + edge.weight;
                    double previousGCost = gCosts.getOrDefault(edge.to, Double.POSITIVE_INFINITY);
                    if (tentativeGCost < previousGCost) {
                        gCosts.put(edge.to, tentativeGCost);
                        predecessor.put(edge.to, currentNode.nodeId);
                        double fCost = tentativeGCost + heuristic.calculate(graph.nodes.get(edge.to), graph.nodes.get(goalNode));
                        priorityQueue.add(new NodeEntry(edge.to, fCost, tentativeGCost));
                        pushCount++;
                    }
                }
            }

            maxFrontierSize = Math.max(maxFrontierSize, priorityQueue.size());
        }

        double executionTime = (System.nanoTime() - startTime) / 1e9;
        return new Types.PathResult(false, 0.0, Collections.emptyList(), expandedCount, pushCount, maxFrontierSize, executionTime);
    }

    private static void displayResult(String algorithm, Types.PathResult result) {
        System.out.println("ALGORITHM: " + algorithm);
        if (!result.found) {
            System.out.println("Optimal cost: NO PATH FOUND");
        } else {
            System.out.println("Optimal cost: " + String.format(Locale.ROOT, "%.2f", result.cost));
            System.out.print("Path: ");
            for (int i = 0; i < result.path.size(); ++i) {
                System.out.print(result.path.get(i) + (i < result.path.size() - 1 ? " -> " : ""));
            }
            System.out.println();
        }
        System.out.println("Nodes Expanded: " + result.expanded);
        System.out.println("Nodes Pushed: " + result.pushes);
        System.out.println("Max Frontier Size: " + result.maxFrontier);
        System.out.printf(Locale.ROOT, "Execution Time (s): %.6f%n%n", result.runtime_s);
    }

    public static void main(String[] args) {
        // You need to provide the path to your graph file here.
        String graphFilePath;
        if (args.length > 0) {
            graphFilePath = args[0];
        } else {
            graphFilePath = "C:\\path\\to\\your\\graph_file.txt"; // Please change this path
        }

        Types.Graph graphData;
        try {
            graphData = Graph.parseGraph(graphFilePath);
        } catch (IOException e) {
            System.err.println("Error reading graph file: " + e.getMessage());
            return;
        }

        HeuristicFunction zeroHeuristic = Heuristics::hZero;
        HeuristicFunction euclideanHeuristic = Heuristics::hEuclidean;
        HeuristicFunction manhattanHeuristic = Heuristics::hManhattan;

        Types.PathResult resultUCS = findPath(graphData, graphData.source, graphData.destination, zeroHeuristic);
        displayResult("Uniform-Cost Search (h=0)", resultUCS);

        Types.PathResult resultAStarEuclidean = findPath(graphData, graphData.source, graphData.destination, euclideanHeuristic);
        displayResult("A* Search (Euclidean)", resultAStarEuclidean);

        Types.PathResult resultAStarManhattan = findPath(graphData, graphData.source, graphData.destination, manhattanHeuristic);
        displayResult("A* Search (Manhattan)", resultAStarManhattan);
    }
}