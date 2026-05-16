import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<Vertex<V>, Object> map;  // Set of vertices

    public WeightedGraph() {
        this.map = new HashMap<>();
    }

    public void addVertex(Vertex<V> vertex) {
        map.put(vertex, null);
    }

    public void addEdge(Vertex<V> source, Vertex<V> destination, double weight) {
        // Ensure both vertices exist in the graph
        if (!map.containsKey(source)) addVertex(source);
        if (!map.containsKey(destination)) addVertex(destination);

        source.addAdjacentVertex(destination, weight);
    }

    public Iterable<Vertex<V>> getVertices() {
        return map.keySet();
    }
}
