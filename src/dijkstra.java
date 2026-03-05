import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.List;

public class Dijkstra {
    PriorityQueue<Vertex> queue;

    public Dijkstra() {
      this.queue = new PriorityQueue<>();
    }

    public void compute(Vertex source){
      source.setDistance(0);
      queue.add(source);
      while(!queue.isEmpty()){
        Vertex current = queue.poll();
        if(current.isVisited()) continue;
        current.setVisited(true);

        for(Edge edge : current.getNeighbors()){
          Vertex neighbor = edge.getEnd();
          if(neighbor.isVisited()) continue;

          int newDist = current.getDistance() + edge.getWeight();
          if(newDist < neighbor.getDistance()){
            neighbor.setDistance(newDist);
            queue.add(neighbor);
            neighbor.setPredecessor(current);
          }
        }
      }
    }

    public List<String> showPath(Vertex end){
      List<Vertex> path = new ArrayList<>();
      List<String> reversedPath = new ArrayList<>();
      while(end != null){
        path.add(end);
        end = end.getPredecessor();
      }
      Collections.reverse(path);
      for(Vertex v : path){
        reversedPath.add(v.getName());
      }
      return reversedPath;
    }
}
