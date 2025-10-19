package com.ltc.aitask.homeWork_1;

import java.util.List;
import java.util.Map;

public class Types {

    // To store the coordinates of a node.
    public static class Node {
        public int x;
        public int y;

        public Node(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    // To store an edge between nodes and its weight.
    public static class Edge {
        public int to;
        public double weight;

        public Edge(int to, double weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    // To store the entire graph (source, destination, nodes, and edges).
    public static class Graph {
        public int source;
        public int destination;
        public Map<Integer, Node> nodes;
        public Map<Integer, List<Edge>> adj;

        public Graph(int source, int destination, Map<Integer, Node> nodes, Map<Integer, List<Edge>> adj) {
            this.source = source;
            this.destination = destination;
            this.nodes = nodes;
            this.adj = adj;
        }
    }

    // To store the result of the search algorithm.
    public static class PathResult {
        public boolean found;
        public double cost;
        public List<Integer> path;
        public int expanded;
        public int pushes;
        public int maxFrontier;
        public double runtime_s;

        public PathResult(boolean found, double cost, List<Integer> path, int expanded, int pushes, int maxFrontier, double runtime_s) {
            this.found = found;
            this.cost = cost;
            this.path = path;
            this.expanded = expanded;
            this.pushes = pushes;
            this.maxFrontier = maxFrontier;
            this.runtime_s = runtime_s;
        }
    }
}