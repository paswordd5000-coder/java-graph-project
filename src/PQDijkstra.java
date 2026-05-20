// 以下に必要な記述を追加せよ
//test
import java.util.*;

public class PQDijkstra extends Dijkstra {

    
    static class KeyValue {
        int id;
        double dist;

        KeyValue(int id, double dist) {
            this.id = id;
            this.dist = dist;
        }
    }

    @Override
    public int[] doDijkstra(int start) {
        int n = nodes.size();
        double[] dist = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);

        dist[start] = 0;
        parent[start] = start;

        // 優先度が小さい順に取り出す
        PriorityQueue<KeyValue> pq = new PriorityQueue<>(Comparator.comparingDouble(kv -> kv.dist));
        pq.offer(new KeyValue(start, 0));

        while (!pq.isEmpty()) {
            KeyValue kv = pq.poll();
            int u = kv.id;
            if (visited[u]) continue;
            visited[u] = true;

            for (Edge e : nodes.get(u).getList()) {
                int v = e.To();
                double w = e.Weight();
                if (!visited[v] && dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                    pq.offer(new KeyValue(v, dist[v]));
                }
            }
        }

        return parent;
    }
}
