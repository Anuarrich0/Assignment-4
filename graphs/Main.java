import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create vertices
        Vertex<String> almaty    = new Vertex<>("Almaty");
        Vertex<String> astana    = new Vertex<>("Astana");
        Vertex<String> shymkent  = new Vertex<>("Shymkent");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> aktobe    = new Vertex<>("Aktobe");
        Vertex<String> atyrau   = new Vertex<>("Atyrau");

        // Build the graph
        WeightedGraph<String> graph = new WeightedGraph<>();

        graph.addEdge(almaty,    astana,    1200.0);
        graph.addEdge(almaty,    shymkent,   700.0);
        graph.addEdge(astana,    karaganda,  200.0);
        graph.addEdge(astana,    aktobe,     800.0);
        graph.addEdge(shymkent,  karaganda,  900.0);
        graph.addEdge(shymkent,  aktobe,    1500.0);
        graph.addEdge(karaganda, aktobe,     700.0);
        graph.addEdge(aktobe,    atyrau,     600.0);

        System.out.println("=== Breadth-First Search (from Almaty) ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, almaty);

        printPath(bfs, almaty, atyrau);
        printPath(bfs, almaty, karaganda);
        printPath(bfs, almaty, aktobe);

        System.out.println();
        System.out.println("=== Dijkstra's Search (from Almaty) ===");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, almaty);

        printPath(dijkstra, almaty, atyrau);
        printPath(dijkstra, almaty, karaganda);
        printPath(dijkstra, almaty, aktobe);

        System.out.printf("  Distance Almaty → Atyrau:   %.1f km%n", dijkstra.getDistanceTo(atyrau));
        System.out.printf("  Distance Almaty → Karaganda: %.1f km%n", dijkstra.getDistanceTo(karaganda));
    }

    private static <V> void printPath(Search<V> search, Vertex<V> from, Vertex<V> to) {
        List<Vertex<V>> path = search.pathTo(to);
        if (path == null) {
            System.out.println("No path from " + from + " to " + to);
            return;
        }
        System.out.print("Path " + from + " → " + to + ": ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) System.out.print(" → ");
        }
        System.out.println();
    }
}
