import java.util.ArrayList;
import java.util.List;

public class Vertex implements Comparable<Vertex> {
    private String name;
    private int distance;
    private boolean visited;
    private List<Edge> neighbors;
    Vertex predecessor;

    public Vertex(String name) {
        this.name = name;
        this.distance = Integer.MAX_VALUE;
        this.visited = false;
        this.neighbors = new ArrayList<>();
        predecessor = null;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    public String getName() {
        return name;
    }

    public List<Edge> getNeighbors() {
        return neighbors;
    }

    public Vertex getPredecessor() {
        return predecessor;
    }

    public void setPredecessor(Vertex predecessor) {
        this.predecessor = predecessor;
    }

    public void addNeighbor(Edge edge) {
        this.neighbors.add(edge);
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }
    
    @Override
    public int compareTo(Vertex other) {
        return Integer.compare(this.distance, other.distance);
    }
}