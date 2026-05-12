# Assignment 4: Graph Traversal and Representation System

## Project Overview

This project is a Java implementation of a graph traversal and representation system.

A graph is a data structure that consists of vertices and edges. A vertex represents a node, and an edge represents a connection between two vertices.

In this project, the graph is represented using an adjacency list. This means that every vertex stores a list of its neighboring vertices.

The project implements two graph traversal algorithms:

- Breadth-First Search (BFS)
- Depth-First Search (DFS)

BFS explores the graph level by level, while DFS explores one path as deeply as possible before backtracking.

---

## Project Structure

```text
assignment4-graphs/
├── src/
│   ├── Vertex.java
│   ├── Edge.java
│   ├── Graph.java
│   ├── Experiment.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

---

## Class Descriptions

### Vertex.java

The `Vertex` class represents a single node in the graph.

It contains one private field:

```java
private final int id;
```

The class includes:

- constructor
- `getId()` method
- `toString()` method
- `equals()` method
- `hashCode()` method

The `id` field is used as a unique identifier for each vertex.

---

### Edge.java

The `Edge` class represents a connection between two vertices.

It contains two private fields:

```java
private final Vertex source;
private final Vertex destination;
```

The class includes:

- constructor
- `getSource()` method
- `getDestination()` method
- `toString()` method

This class helps describe the relationship between two vertices in the graph.

---

### Graph.java

The `Graph` class represents the main graph structure.

It stores vertices, edges, and the adjacency list.

The adjacency list is implemented using:

```java
Map<Integer, List<Vertex>> adjacencyList;
```

The class includes the following methods:

- `addVertex(Vertex v)` — adds a vertex to the graph
- `addEdge(int from, int to)` — adds an edge between two vertices
- `printGraph()` — prints the graph structure
- `bfs(int start)` — runs Breadth-First Search
- `dfs(int start)` — runs Depth-First Search
- `bfsOrder(int start)` — returns BFS traversal order
- `dfsOrder(int start)` — returns DFS traversal order

In this project, the graph is implemented as an undirected graph. This means that if vertex `0` is connected to vertex `1`, then vertex `1` is also connected to vertex `0`.

---

### Experiment.java

The `Experiment` class is responsible for running tests and measuring algorithm performance.

It creates graphs of different sizes:

- small graph — 10 vertices
- medium graph — 30 vertices
- large graph — 100 vertices

For each graph, the program runs BFS and DFS and measures execution time using:

```java
long start = System.nanoTime();
long end = System.nanoTime();
```

The results are printed in a comparison table.

---

### Main.java

The `Main` class starts the program.

It creates an `Experiment` object, runs all tests, and prints the results.

---

## Graph Representation: Adjacency List

An adjacency list stores each vertex together with a list of its connected neighbor vertices.

Example:

```text
0 -> 1 2 5
1 -> 0 2
2 -> 1 3 0 4
```

This means:

- vertex `0` is connected to vertices `1`, `2`, and `5`
- vertex `1` is connected to vertices `0` and `2`
- vertex `2` is connected to vertices `1`, `3`, `0`, and `4`

The adjacency list is efficient because it stores only existing connections.

---

## Breadth-First Search

Breadth-First Search is a graph traversal algorithm that visits vertices level by level.

### How BFS Works

1. Start from the selected vertex.
2. Mark the starting vertex as visited.
3. Add it to a queue.
4. Remove the first vertex from the queue.
5. Visit all its unvisited neighbors.
6. Add those neighbors to the queue.
7. Repeat until the queue is empty.

### BFS Use Cases

BFS is useful when we need to find the shortest path in an unweighted graph.

Examples:

- finding shortest paths
- checking connected components
- social network connection analysis
- level-by-level graph exploration

### BFS Time Complexity

The time complexity of BFS is:

```text
O(V + E)
```

Where:

- `V` is the number of vertices
- `E` is the number of edges

Each vertex and each edge is processed once.

---

## Depth-First Search

Depth-First Search is a graph traversal algorithm that explores one path as deeply as possible before backtracking.

### How DFS Works

1. Start from the selected vertex.
2. Mark the vertex as visited.
3. Visit one unvisited neighbor.
4. Continue going deeper.
5. If there are no unvisited neighbors, go back.
6. Repeat until all reachable vertices are visited.

### DFS Use Cases

DFS is useful when we need to explore paths and graph structure.

Examples:

- path finding
- cycle detection
- maze solving
- checking graph connectivity
- topological sorting

### DFS Time Complexity

The time complexity of DFS is:

```text
O(V + E)
```

Where:

- `V` is the number of vertices
- `E` is the number of edges

Each vertex and each edge is visited once.

---

## Experimental Results

The program was tested on three different graph sizes:

- 10 vertices
- 30 vertices
- 100 vertices

Execution time was measured using `System.nanoTime()`.

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|-----------:|--------------:|--------------:|
| 10 vertices | 116400 | 54000 |
| 30 vertices | 207700 | 149900 |
| 100 vertices | 633500 | 566200 |

---

## Observations

The results show that when the graph size increases, the execution time of BFS and DFS also increases.

This happens because larger graphs contain more vertices and more edges. Both algorithms need to process these vertices and edges.

In this experiment, DFS was slightly faster than BFS. This can happen because DFS uses recursion, while BFS uses a queue. However, the difference is small because both algorithms have the same theoretical time complexity.

The results match the expected complexity:

```text
O(V + E)
```

Both BFS and DFS visit every reachable vertex and process every edge only once.

---

## Analysis Questions

### 1. How does graph size affect BFS and DFS performance?

As the graph size increases, BFS and DFS require more time to complete.

A graph with 100 vertices takes more time than a graph with 10 vertices because the algorithms need to visit more vertices and process more edges.

---

### 2. Which traversal is faster in your experiments?

In my experiment, DFS was slightly faster than BFS.

However, the difference was not very large. This is expected because both BFS and DFS have the same time complexity:

```text
O(V + E)
```

The exact execution time can change depending on the computer, graph structure, and program execution conditions.

---

### 3. Do results match the expected complexity O(V + E)?

Yes, the results match the expected complexity.

Both algorithms process each vertex and each edge once. Therefore, when the number of vertices and edges increases, the execution time also increases.

---

### 4. How does graph structure affect traversal order?

Graph structure directly affects traversal order.

BFS visits vertices level by level. It first visits all neighbors of the starting vertex, then neighbors of those neighbors.

DFS goes deep into one path before returning back and exploring other paths.

Because of this, BFS and DFS can produce different traversal orders for the same graph.

---

### 5. When is BFS preferred over DFS?

BFS is preferred when we need to find the shortest path in an unweighted graph.

It is also useful when we need to explore the graph level by level.

Examples:

- shortest path search
- network routing
- finding the minimum number of steps
- social network distance search

---

### 6. What are the limitations of DFS?

DFS has several limitations:

- it does not guarantee the shortest path
- it can go very deep before checking other paths
- recursive DFS can cause stack overflow on very large graphs
- traversal order strongly depends on graph structure
- it is not ideal for level-by-level search

---

## Screenshots

### Graph Structure Output

![Graph Structure](docs/screenshots/graph-structure.png)

### BFS Traversal Output

![BFS Traversal](docs/screenshots/bfs-output.png)

### DFS Traversal Output

![DFS Traversal](docs/screenshots/dfs-output.png)

### Performance Results

![Performance Results](docs/screenshots/performance-results.png)

---

## Reflection

During this assignment, I learned how graphs can be represented in Java using an adjacency list. I also understood how vertices and edges are connected and how they can be stored in object-oriented programming.

The main difference between BFS and DFS is the traversal strategy. BFS uses a queue and explores the graph level by level. DFS uses recursion and explores one path deeply before backtracking.

The most challenging part was organizing the graph using multiple classes and keeping the code clean. Measuring execution time also helped me understand how graph size affects algorithm performance.

---

## How to Run

Compile the project:

```bash
javac src/*.java
```

Run the program:

```bash
java -cp src Main
```

---

## Git Commit Storyline

Example commit history:

```text
init: project structure
feat(vertex): implemented Vertex class
feat(edge): added Edge class
feat(graph): implemented adjacency list
feat(traversal): added BFS and DFS
feat(experiment): added performance testing
docs(readme): added analysis and results
perf(cleanup): improved code
release: v1.0
```

---

## Conclusion

This project demonstrates graph representation using an adjacency list and implements two important traversal algorithms: BFS and DFS.

Both algorithms have the same time complexity:

```text
O(V + E)
```

The experiment shows that graph size affects execution time, but both BFS and DFS remain efficient for the tested graph sizes.
