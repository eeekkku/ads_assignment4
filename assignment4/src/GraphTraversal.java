import java.util.*;

public class GraphTraversal {
    private final Map<String, List<String>> adjacencyList = new HashMap<>();

    public GraphTraversal() {
        adjacencyList.put("A", Arrays.asList("C", "B", "D"));
        adjacencyList.put("B", Arrays.asList("A", "C","E", "G"));
        adjacencyList.put("C", Arrays.asList("A", "B","D"));
        adjacencyList.put("D", Arrays.asList("C","A"));
        adjacencyList.put("E", Arrays.asList("G","F", "B"));
        adjacencyList.put("F", Arrays.asList("G", "E"));
        adjacencyList.put("G", Arrays.asList("F", "B"));
    }

    public void DFS(String sourceVertex) {
        Set<String> visitedVertices = new HashSet<>();

        System.out.print("DFS traversal order: ");
        DepthFirst(sourceVertex, visitedVertices);
        System.out.println();
    }

    private void DepthFirst(String currentVertex, Set<String> visitedVertices) {
        visitedVertices.add(currentVertex);
        System.out.print(currentVertex + " ");

        for (String adjacentVertex : adjacencyList.get(currentVertex)) {
            if (!visitedVertices.contains(adjacentVertex)) {
                DepthFirst(adjacentVertex, visitedVertices);
            }
        }
    }

    public void BFS(String sourceVertex) {
        Set<String> visitedVertices = new HashSet<>();
        Queue<String> verticesQueue = new LinkedList<>();

        visitedVertices.add(sourceVertex);
        verticesQueue.offer(sourceVertex);
        System.out.print("BFS traversal order: ");

        while (!verticesQueue.isEmpty()) {

            String currentVertex = verticesQueue.poll();
            System.out.print(currentVertex + " ");

            for (String adjacentVertex : adjacencyList.get(currentVertex)) {

                if (!visitedVertices.contains(adjacentVertex)) {
                    visitedVertices.add(adjacentVertex);
                    verticesQueue.offer(adjacentVertex);
                }
            }
        } System.out.println();

    }


    public static void main(String[] args) {

        GraphTraversal graphTraversal = new GraphTraversal();

        graphTraversal.DFS("A");
        graphTraversal.BFS("A");
    }


}


