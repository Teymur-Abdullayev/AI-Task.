package com.ltc.aitask.homeWork_1;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {

    public static Types.Graph parseGraph(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();
            String[] parts = line.split(" ");
            int source = Integer.parseInt(parts[0]);
            int destination = Integer.parseInt(parts[1]);

            Map<Integer, Types.Node> nodes = new HashMap<>();
            Map<Integer, List<Types.Edge>> adj = new HashMap<>();

            while ((line = reader.readLine()) != null) {
                parts = line.split(" ");
                if (parts.length == 3) { // Node definition
                    int id = Integer.parseInt(parts[0]);
                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    nodes.put(id, new Types.Node(x, y));
                } else if (parts.length == 2) { // Edge definition
                    int from = Integer.parseInt(parts[0]);
                    int to = Integer.parseInt(parts[1]);

                    Types.Node fromNode = nodes.get(from);
                    Types.Node toNode = nodes.get(to);

                    if(fromNode != null && toNode != null) {
                        double weight = Math.sqrt(Math.pow(fromNode.x - toNode.x, 2) + Math.pow(fromNode.y - toNode.y, 2));
                        adj.computeIfAbsent(from, k -> new ArrayList<>()).add(new Types.Edge(to, weight));
                    }
                }
            }
            return new Types.Graph(source, destination, nodes, adj);
        }
    }
}