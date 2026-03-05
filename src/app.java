public class app {
    public static void main(String[] args) {
        Vertex A = new Vertex("A");
        Vertex B = new Vertex("B");
        Vertex C = new Vertex("C");
        Vertex D = new Vertex("D");
        Vertex E = new Vertex("E");
        Vertex F = new Vertex("F");
        Vertex G = new Vertex("G");

        Edge AB = new Edge(A, B, 6);
        Edge AC = new Edge(A, C, 2);
        Edge AD = new Edge(A, D, 8);
        Edge BE = new Edge(B, E, 11);
        Edge CB = new Edge(C, B, 4);
        Edge CE = new Edge(C, E, 10);
        Edge CF = new Edge(C, F,5);
        Edge DG = new Edge(D, G, 3);
        Edge EF = new Edge(E, F, 7);
        Edge FG = new Edge(F, G, 9);

        A.addNeighbor(AB);
        A.addNeighbor(AC);
        A.addNeighbor(AD);
        B.addNeighbor(BE);
        C.addNeighbor(CB);
        C.addNeighbor(CE);
        C.addNeighbor(CF);
        D.addNeighbor(DG);
        E.addNeighbor(EF);
        F.addNeighbor(FG);

        Dijkstra dijkstra = new Dijkstra();
        dijkstra.compute(A);

        System.out.println("Distance from A to G: " + G.getDistance() + ". " + "Path: " + dijkstra.showPath(G));
        System.out.println("Distance from A to F: " + F.getDistance() + ". " + "Path: " + dijkstra.showPath(F));
        System.out.println("Distance from A to E: " + E.getDistance() + ". " + "Path: " + dijkstra.showPath(E));
    }
}