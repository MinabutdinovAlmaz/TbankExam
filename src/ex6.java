import java.util.*;
import java.io.*;
public class ex6 {
    static class Edge {
        int to, index;
        Edge(int to, int index) {
            this.to = to;
            this.index = index;
        }
    }

    static List<Edge>[] graph;
    static boolean[] visited;
    static boolean[] flipEdge; // flipEdge[i] = true если ребро i нужно перевернуть
    static int[] parity; // parity[v] = текущая нечётность вершины v (0 - чётная, 1 - нечётная)

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int vertices = scanner.nextInt();
        int edges = scanner.nextInt();

        // Проверка: количество рёбер должно быть чётным
        if (edges % 2 != 0) {
            System.out.println(-1);
            return;
        }

        initializeGraph(vertices);
        int[] edgeStarts = new int[edges];
        int[] edgeEnds = new int[edges];

        // Чтение рёбер и построение графа
        readEdges(scanner, edges, edgeStarts, edgeEnds);

        // Инициализация массивов для алгоритма
        initializeArrays(vertices, edges);

        // Вычисление начальной нечётности вершин
        computeInitialParity(edges, edgeStarts);

        // Обработка всех компонент связности
        processConnectedComponents(vertices, edgeStarts, edgeEnds);

        // Вывод результата
        printOrientedEdges(edges, edgeStarts, edgeEnds);
    }

    private static void initializeGraph(int vertices) {
        graph = new ArrayList[vertices + 1];
        for (int i = 1; i <= vertices; i++) {
            graph[i] = new ArrayList<>();
        }
    }

    private static void readEdges(Scanner scanner, int edges, int[] edgeStarts, int[] edgeEnds) {
        for (int i = 0; i < edges; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            edgeStarts[i] = u;
            edgeEnds[i] = v;
            graph[u].add(new Edge(v, i));
            graph[v].add(new Edge(u, i));
        }
    }

    private static void initializeArrays(int vertices, int edges) {
        visited = new boolean[vertices + 1];
        flipEdge = new boolean[edges];
        parity = new int[vertices + 1];
    }

    private static void computeInitialParity(int edges, int[] edgeStarts) {
        // Начальная нечётность вершины = степень вершины по модулю 2
        for (int i = 0; i < edges; i++) {
            parity[edgeStarts[i]] = (parity[edgeStarts[i]] + 1) % 2;
        }
    }

    private static void processConnectedComponents(int vertices, int[] edgeStarts, int[] edgeEnds) {
        for (int i = 1; i <= vertices; i++) {
            if (!visited[i]) {
                dfs(i, -1, -1);
            }
        }
    }

    /**
     * Обход в глубину для определения ориентации рёбер
     * @param currentVertex текущая вершина
     * @param parentVertex родительская вершина
     * @param parentEdgeIndex индекс ребра к родительской вершине
     */
    private static void dfs(int currentVertex, int parentVertex, int parentEdgeIndex) {
        visited[currentVertex] = true;

        // Обрабатываем всех соседей (кроме родителя)
        for (Edge edge : graph[currentVertex]) {
            if (edge.to == parentVertex) continue;
            if (!visited[edge.to]) {
                dfs(edge.to, currentVertex, edge.index);
            }
        }

        // После обработки всех потомков, если у текущей вершины нечётная степень,
        // переворачиваем ребро к родителю
        if (parentEdgeIndex != -1 && parity[currentVertex] == 1) {
            flipEdge[parentEdgeIndex] = true;
            parity[parentVertex] = (parity[parentVertex] + 1) % 2; // Меняем нечётность родителя
        }
    }

    private static void printOrientedEdges(int edges, int[] edgeStarts, int[] edgeEnds) {
        for (int i = 0; i < edges; i++) {
            if (!flipEdge[i]) {
                System.out.println(edgeStarts[i] + " " + edgeEnds[i]);
            } else {
                System.out.println(edgeEnds[i] + " " + edgeStarts[i]);
            }
        }
    }
}
