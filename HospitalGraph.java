
import java.util.*;

public class HospitalGraph {

    private Map<String, List<String>> graph = new LinkedHashMap<>();

    // Add a hospital department
    public void addDepartment(String department) {
        graph.putIfAbsent(department, new ArrayList<>());
    }

    // Connect two departments
    public void addConnection(String department1, String department2) {
        addDepartment(department1);
        addDepartment(department2);

        if (!graph.get(department1).contains(department2)) {
            graph.get(department1).add(department2);
        }

        if (!graph.get(department2).contains(department1)) {
            graph.get(department2).add(department1);
        }
    }

    // Display all departments and their connections
    public void displayGraph() {
        System.out.println("=== HOSPITAL DEPARTMENT GRAPH ===");

        for (String department : graph.keySet()) {
            System.out.println(
                department + " -> " + graph.get(department)
            );
        }
    }

    // Breadth-First Search (BFS)
    public void BFS(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("Department not found.");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.println("=== BFS TRAVERSAL ===");

        while (!queue.isEmpty()) {
            String department = queue.poll();
            System.out.println(department);

            for (String neighbour : graph.get(department)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
    }

    // Depth-First Search (DFS)
    public void DFS(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("Department not found.");
            return;
        }

        Set<String> visited = new HashSet<>();

        System.out.println("=== DFS TRAVERSAL ===");
        dfsTraversal(start, visited);
    }

    private void dfsTraversal(String department, Set<String> visited) {
        visited.add(department);
        System.out.println(department);

        for (String neighbour : graph.get(department)) {
            if (!visited.contains(neighbour)) {
                dfsTraversal(neighbour, visited);
            }
        }
    }
}
