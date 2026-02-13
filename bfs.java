// import java.util.*;

// public class BFS {
//     static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

//     static void addEdge(int src, int dest) {
//         graph.get(src).add(dest);
//     }

//     static void bfs(int start, int v) {
//         boolean[] visited = new boolean[v];
//         Queue<Integer> q = new LinkedList<>();

//         visited[start] = true;
//         q.add(start);

//         System.out.print("BFS: ");

//         while (!q.isEmpty()) {
//             int curr = q.poll();
//             System.out.print(curr + " ");

//             for (int i : graph.get(curr)) {
//                 if (!visited[i]) {
//                     visited[i] = true;
//                     q.add(i);
//                 }
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int v = 4;

//         for (int i = 0; i < v; i++) {
//             graph.add(new ArrayList<>());
//         }

//         addEdge(0, 1);
//         addEdge(0, 2);
//         addEdge(1, 3);

//         bfs(0, v);
//     }
// }


// import java.util.*;

// public class DFS {
//     static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

//     static void addEdge(int src, int dest) {
//         graph.get(src).add(dest);
//     }

//     static void dfs(int start, int v) {
//         boolean[] visited = new boolean[v];
//         Stack<Integer> stack = new Stack<>();

//         stack.push(start);

//         System.out.print("DFS: ");

//         while (!stack.isEmpty()) {
//             int curr = stack.pop();

//             if (!visited[curr]) {
//                 visited[curr] = true;
//                 System.out.print(curr + " ");

//                 for (int i : graph.get(curr)) {
//                     if (!visited[i]) {
//                         stack.push(i);
//                     }
//                 }
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int v = 4;

//         for (int i = 0; i < v; i++) {
//             graph.add(new ArrayList<>());
//         }

//         addEdge(0, 1);
//         addEdge(0, 2);
//         addEdge(1, 3);

//         dfs(0, v);
//     }
// }
// class GraphMatrix {
//     public static void main(String[] args) {
//         int vertices = 4;
//         int[][] graph = new int[vertices][vertices];

//         // Adding edges
//         graph[0][1] = 1; // A-B
//         graph[1][0] = 1;

//         graph[0][2] = 1; // A-C
//         graph[2][0] = 1;

//         graph[1][3] = 1; // B-D
//         graph[3][1] = 1;

//         graph[2][3] = 1; // C-D
//         graph[3][2] = 1;

//         // Printing matrix
//         for (int i = 0; i < vertices; i++) {
//             for (int j = 0; j < vertices; j++) {
//                 System.out.print(graph[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }
// class GraphList {

//     static int[][] adjList;
//     static int[] size;

//     public static void main(String[] args) {

//         int vertices = 4;
//         int maxEdges = 2; // each node max connections

//         adjList = new int[vertices][maxEdges];
//         size = new int[vertices];

//         addEdge(0, 1); // A-B
//         addEdge(0, 2); // A-C
//         addEdge(1, 3); // B-D
//         addEdge(2, 3); // C-D

//         // Print adjacency list
//         for (int i = 0; i < vertices; i++) {
//             System.out.print(i + " -> ");
//             for (int j = 0; j < size[i]; j++) {
//                 System.out.print(adjList[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     static void addEdge(int u, int v) {
//         adjList[u][size[u]++] = v;
//         adjList[v][size[v]++] = u; // undirected
//     }
// }
