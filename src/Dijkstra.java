// 以下に必要な記述を追加せよ
//test

// クラス宣言はGraphクラスを継承するよう変更する
import java.util.*;

public class Dijkstra extends Graph {

    public Dijkstra() {
        super();
    }

    public int[] doDijkstra(int start) {
        int n = nodes.size();
        double[] dist = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);
        dist[start] = 0;
        parent[start] = start;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> a[1]));
        pq.offer(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            if (visited[u]) continue;
            visited[u] = true;

            for (Edge e : nodes.get(u).getList()) {
                int v = e.To();
                double cost = e.Weight();
                if (dist[v] > dist[u] + cost) {
                    dist[v] = dist[u] + cost;
                    parent[v] = u;
                    pq.offer(new int[]{v, (int) dist[v]});
                }
            }
        }

        return parent;
    }

    public int[] getShortestPath(int start, int end) {
        int[] parent = doDijkstra(start);

        if (parent[end] == -1) return new int[0];

        List<Integer> path = new ArrayList<>();
        for (int at = end; at != start; at = parent[at]) {
            path.add(at);
        }
        path.add(start);
        Collections.reverse(path);

        return path.stream().mapToInt(i -> i).toArray();
    }
}
