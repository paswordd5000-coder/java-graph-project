public class DijkstraTester {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("使い方: java DijkstraTester ファイル名");
            return;
        }

        Dijkstra g = new Dijkstra();
        g.loadGraph(args[0]);
        int n = g.getNodes().size();

        //最短経路木の表示
        //test
        System.out.println("start最短経路木（ノードごとの親ノード番号）");
        for (int start = 0; start < n; start++) {
            int[] parent = g.doDijkstra(start);

            System.out.print(start + " ");
            int reachable = 0;
            for (int i = 0; i < parent.length; i++) {
                if (parent[i] == -1) {
                    System.out.print("x");
                } else {
                    System.out.print(parent[i]);
                    reachable++;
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
                for (int i = 0; i < path.length; i++) {
                    System.out.print(path[i]);
                    if (i != path.length - 1) System.out.print("->");
                }
                System.out.println();
            }
        }
    }
}
