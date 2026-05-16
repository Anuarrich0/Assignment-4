import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo;

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        distTo = new HashMap<>();
        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, Vertex<V> start) {
        // Initialize all distances to infinity
        for (Vertex<V> v : graph.getVertices()) {
            distTo.put(v, Double.MAX_VALUE);
        }
        distTo.put(start, 0.0);
        marked.put(start, true);

        // Min-heap: (distance, vertex)
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distTo.getOrDefault(v, Double.MAX_VALUE))
        );
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();
            marked.put(current, true);

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDist = distTo.getOrDefault(current, Double.MAX_VALUE) + weight;

                if (newDist < distTo.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }
    }

    public double getDistanceTo(Vertex<V> destination) {
        return distTo.getOrDefault(destination, Double.MAX_VALUE);
    }
}
