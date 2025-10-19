Project: A* Pathfinding
Author: Teymur Abdullyev
Date: 2025-10-19

## What is this?

This is my homework assignment for my AI class. It's a program that uses the A* algorithm to find the shortest path in a graph. The graph is loaded from a text file.

The program runs the search three times to compare different methods:
1.  With h=0 (like Dijkstra's algorithm)
2.  With Euclidean distance heuristic
3.  With Manhattan distance heuristic

## Files Included

- `PathFinder.java`: The main file with the A* logic and main function.
- `GraphData.java`: Defines the data types like `Vertex`, `Connection`, etc.
- `GraphLoader.java`: Reads the graph from the .txt file.
- `Heuristics.java`: Contains the math for the Euclidean and Manhattan heuristics.

## How to Run

1.  Make sure all `.java` files are in the same folder.
2.  Open a terminal and compile them:
    `javac *.java`
3.  Run the main program and tell it which graph file to use:
    `java PathFinder "path/to/your/graph.txt"`

**Note:** You have to change the file path inside `PathFinder.java` if you don't give one when you run it.

## Graph File Format

The program reads text files with lines like this:
- `1,11` (Node ID, Coordinates)
- `1,2,5.0` (Node 1, Node 2, Cost)
- `S,1` (Start Node)
- `D,4` (Destination Node)

Lines starting with `#` are ignored.