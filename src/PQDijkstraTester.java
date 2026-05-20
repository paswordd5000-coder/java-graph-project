import java.util.*;

public class PQDijkstraTester {
    public static void main(String[] args) {
        PQDijkstra g = new PQDijkstra();
        g.loadGraph("sample.txt");

        int n = g.getNodes().size();

        //最短経路木の表示
        System.out.println("start最短経路木（ノードごとの親ノード番号）");
        for (int start = 0; start < n; start++) {
            int[] parent = g.doDijkstra(start);
            System.out.print(start + " ");
            for (int i = 0; i < parent.length; i++) {
                if (parent[i] == -1) {
                    System.out.print("x");
                } else {
                    System.out.print(parent[i]);
                }
                if (i != parent.length - 1) System.out.print(", ");
            }
            System.out.println();
        }

        //最短経路の表示
        System.out.println();
        System.out.println("ノード0からの最短経路:");
        for (int end = 0; end < n; end++) {
            int[] path = g.getShortestPath(0, end);
            System.out.print("0 -> " + end + ": ");
            if (path.length == 0) {
                System.out.println("No path found.");
            } else {
                System.out.println(pathToString(path));
            }
        }
    }

    // 経路の出力
    private static String pathToString(int[] path) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.length; i++) {
            sb.append(path[i]);
            if (i < path.length - 1) sb.append("->");
        }
        return sb.toString();
    }
}
