import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graph {
    private final Map<Integer, Vertex> vertices;
    private final Map<Integer, List<Vertex>> adjacencyList;
    private final List<Edge> edges;

    public Graph() {
        vertices = new LinkedHashMap<>();
        adjacencyList = new LinkedHashMap<>();
        edges = new ArrayList<>();
    }

    public void addVertex(Vertex v) {
        if (v == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }

        vertices.putIfAbsent(v.getId(), v);
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        Vertex source = getOrCreateVertex(from);
        Vertex destination = getOrCreateVertex(to);

        if (!adjacencyList.get(from).contains(destination)) {
            adjacencyList.get(from).add(destination);
        }

        if (!adjacencyList.get(to).contains(source)) {
            adjacencyList.get(to).add(source);
        }

        edges.add(new Edge(source, destination));
    }

    private Vertex getOrCreateVertex(int id) {
        if (!vertices.containsKey(id)) {
            Vertex vertex = new Vertex(id);
            addVertex(vertex);
        }

        return vertices.get(id);
    }

    public void printGraph() {
        System.out.println("Graph adjacency list:");

        for (Map.Entry<Integer, List<Vertex>> entry : adjacencyList.entrySet()) {
            System.out.print(entry.getKey() + " -> ");

            for (Vertex neighbor : entry.getValue()) {
                System.out.print(neighbor.getId() + " ");
            }

            System.out.println();
        }

        System.out.println("Vertices: " + getVertexCount());
        System.out.println("Edges: " + getEdgeCount());
    }

    public void bfs(int start) {
        List<Integer> order = bfsOrder(start);
        System.out.println("BFS traversal from vertex " + start + ": " + order);
    }

    public void dfs(int start) {
        List<Integer> order = dfsOrder(start);
        System.out.println("DFS traversal from vertex " + start + ": " + order);
    }

    public List<Integer> bfsOrder(int start) {
        List<Integer> order = new ArrayList<>();

        if (!vertices.containsKey(start)) {
            return order;
        }

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            order.add(current);

            for (Vertex neighbor : adjacencyList.get(current)) {
                int neighborId = neighbor.getId();

                if (!visited.contains(neighborId)) {
                    visited.add(neighborId);
                    queue.add(neighborId);
                }
            }
        }

        return order;
    }

    public List<Integer> dfsOrder(int start) {
        List<Integer> order = new ArrayList<>();

        if (!vertices.containsKey(start)) {
            return order;
        }

        Set<Integer> visited = new HashSet<>();
        dfsRecursive(start, visited, order);

        return order;
    }

    private void dfsRecursive(int current, Set<Integer> visited, List<Integer> order) {
        visited.add(current);
        order.add(current);

        for (Vertex neighbor : adjacencyList.get(current)) {
            int neighborId = neighbor.getId();

            if (!visited.contains(neighborId)) {
                dfsRecursive(neighborId, visited, order);
            }
        }
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        return edges.size();
    }
}