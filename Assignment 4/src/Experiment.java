import java.util.ArrayList;
import java.util.List;

public class Experiment {
    private final List<Result> results;

    public Experiment() {
        results = new ArrayList<>();
    }

    public void runTraversals(Graph g) {
        System.out.println("===== SMALL GRAPH STRUCTURE =====");
        g.printGraph();

        System.out.println();

        System.out.println("===== TRAVERSAL OUTPUT =====");
        g.bfs(0);
        g.dfs(0);

        System.out.println();
    }

    public void runMultipleTests() {
        results.clear();

        int[] sizes = {10, 30, 100};

        for (int size : sizes) {
            Graph graph = createTestGraph(size);

            if (size == 10) {
                runTraversals(graph);
            }

            long bfsStart = System.nanoTime();
            graph.bfsOrder(0);
            long bfsEnd = System.nanoTime();

            long dfsStart = System.nanoTime();
            graph.dfsOrder(0);
            long dfsEnd = System.nanoTime();

            long bfsTime = bfsEnd - bfsStart;
            long dfsTime = dfsEnd - dfsStart;

            results.add(new Result(size, bfsTime, dfsTime));
        }
    }

    public void printResults() {
        System.out.println("===== PERFORMANCE RESULTS =====");
        System.out.printf("%-15s %-20s %-20s%n", "Graph Size", "BFS Time (ns)", "DFS Time (ns)");
        System.out.println("-------------------------------------------------------");

        for (Result result : results) {
            System.out.printf(
                    "%-15d %-20d %-20d%n",
                    result.graphSize,
                    result.bfsTime,
                    result.dfsTime
            );
        }
    }

    private Graph createTestGraph(int numberOfVertices) {
        Graph graph = new Graph();

        for (int i = 0; i < numberOfVertices; i++) {
            graph.addVertex(new Vertex(i));
        }

        for (int i = 0; i < numberOfVertices - 1; i++) {
            graph.addEdge(i, i + 1);
        }

        for (int i = 0; i < numberOfVertices - 2; i += 2) {
            graph.addEdge(i, i + 2);
        }

        for (int i = 0; i < numberOfVertices - 5; i += 5) {
            graph.addEdge(i, i + 5);
        }

        return graph;
    }

    private static class Result {
        private final int graphSize;
        private final long bfsTime;
        private final long dfsTime;

        public Result(int graphSize, long bfsTime, long dfsTime) {
            this.graphSize = graphSize;
            this.bfsTime = bfsTime;
            this.dfsTime = dfsTime;
        }
    }
}