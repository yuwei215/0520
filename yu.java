import java.util.*;

public class yu {

    public static void main(String[] args) {

        System.out.println("最佳化決策演算法 Java 模擬");
        System.out.println("================================");

        bfs();
        dijkstra();
        bellmanFord();
        knapsack();
    }

    // =========================
    // 1. BFS
    // =========================
    static void bfs() {

        System.out.println("\n【1】BFS 廣度優先搜尋");

        int n = 6;

        ArrayList<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<Integer>();
        }

        add(graph, 0, 1);
        add(graph, 0, 2);
        add(graph, 1, 3);
        add(graph, 2, 4);
        add(graph, 4, 5);

        boolean[] visited = new boolean[n];
        int[] distance = new int[n];

        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<Integer>();

        queue.add(0);

        visited[0] = true;
        distance[0] = 0;

        while (!queue.isEmpty()) {

            int now = queue.poll();

            System.out.println("拜訪節點：" + now +
                    "，距離：" + distance[now]);

            for (int next : graph[now]) {

                if (!visited[next]) {

                    visited[next] = true;

                    distance[next] = distance[now] + 1;

                    queue.add(next);

                    System.out.println("  將節點 " +
                            next + " 加入佇列");
                }
            }
        }

        System.out.println("\nBFS 最終結果：");

        for (int i = 0; i < n; i++) {

            System.out.println("0 -> " + i +
                    " 距離 = " + distance[i]);
        }

        System.out.println("\n時間複雜度：O(V + E)");
        System.out.println("V = 節點數量");
        System.out.println("E = 邊數量");
        System.out.println("原因：每個節點與邊都只會走訪一次");
    }

    static void add(ArrayList<Integer>[] graph,
            int a,
            int b) {

        graph[a].add(b);
        graph[b].add(a);
    }

    // =========================
    // 2. Dijkstra
    // =========================
    static void dijkstra() {

        System.out.println("\n【2】Dijkstra 最短路徑");

        int INF = 999999;

        int[][] graph = {

                { 0, 4, 2, INF, INF },

                { 4, 0, 1, 5, INF },

                { 2, 1, 0, 8, 10 },

                { INF, 5, 8, 0, 2 },

                { INF, INF, 10, 2, 0 }
        };

        int n = graph.length;

        int[] dist = new int[n];

        boolean[] visited = new boolean[n];

        Arrays.fill(dist, INF);

        dist[0] = 0;

        for (int i = 0; i < n; i++) {

            int min = INF;

            int u = -1;

            for (int j = 0; j < n; j++) {

                if (!visited[j]
                        && dist[j] < min) {

                    min = dist[j];

                    u = j;
                }
            }

            if (u == -1) {
                break;
            }

            visited[u] = true;

            System.out.println("鎖定節點：" + u +
                    "，目前最短距離：" +
                    dist[u]);

            for (int v = 0; v < n; v++) {

                if (!visited[v]
                        && graph[u][v] != INF
                        && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];

                    System.out.println(
                            "  更新節點 " + v +
                                    " 距離為：" +
                                    dist[v]);
                }
            }
        }

        System.out.println("\nDijkstra 結果：");

        for (int i = 0; i < n; i++) {

            System.out.println("0 -> " + i +
                    " 最短距離 = " + dist[i]);
        }

        System.out.println("\n時間複雜度：O(V²)");
        System.out.println("V = 節點數量");
        System.out.println("原因：每一輪都需要重新尋找最短距離節點");
        System.out.println("缺點：無法處理負權重");
    }

    // =========================
    // 3. Bellman-Ford
    // =========================
    static void bellmanFord() {

        System.out.println("\n【3】Bellman-Ford 最短路徑");

        System.out.println("此演算法可以處理負權重");
        System.out.println("例如：-4、-3、-2");

        int n = 5;

        // from, to, weight
        int[][] edges = {

                { 0, 1, 6 },

                { 0, 2, 7 },

                { 1, 2, 8 },

                { 1, 3, 5 },

                // 負權重
                { 1, 4, -4 },

                // 負權重
                { 2, 3, -3 },

                // 負權重
                { 3, 1, -2 },

                { 4, 3, 7 }
        };

        int[] dist = new int[n];

        Arrays.fill(dist, 999999);

        dist[0] = 0;

        // Relaxation
        for (int i = 1; i <= n - 1; i++) {

            System.out.println("\n第 " + i +
                    " 輪 Relaxation");

            for (int[] edge : edges) {

                int from = edge[0];

                int to = edge[1];

                int weight = edge[2];

                if (dist[from] != 999999
                        && dist[from] + weight < dist[to]) {

                    dist[to] = dist[from] + weight;

                    System.out.println(
                            "  " + from +
                                    " -> " + to +
                                    " 更新距離為 " +
                                    dist[to]);
                }
            }
        }

        // 負權重循環檢查
        boolean negativeCycle = false;

        for (int[] edge : edges) {

            int from = edge[0];

            int to = edge[1];

            int weight = edge[2];

            if (dist[from] != 999999
                    && dist[from] + weight < dist[to]) {

                negativeCycle = true;
            }
        }

        if (negativeCycle) {

            System.out.println(
                    "\n偵測到負權重循環！");

        } else {

            System.out.println(
                    "\nBellman-Ford 結果：");

            for (int i = 0; i < n; i++) {

                System.out.println(
                        "0 -> " + i +
                                " 最短距離 = " +
                                dist[i]);
            }
        }

        System.out.println("\n時間複雜度：O(V × E)");
        System.out.println("V = 節點數量");
        System.out.println("E = 邊數量");

        System.out.println(
                "原因：需要反覆對所有邊做 Relaxation");

        System.out.println(
                "優點：可以處理負權重");
    }

    // =========================
    // 4. Knapsack DP
    // =========================
    static void knapsack() {

        System.out.println("\n【4】0/1 背包問題 DP");

        int[] weight = { 2, 3, 4, 5 };

        int[] value = { 3, 4, 5, 8 };

        int capacity = 8;

        int n = weight.length;

        int[][] dp = new int[n + 1][capacity + 1];

        System.out.println("背包容量：" + capacity);

        for (int i = 1; i <= n; i++) {

            System.out.println(
                    "\n處理第 " + i +
                            " 個物品");

            System.out.println(
                    "重量：" + weight[i - 1]);

            System.out.println(
                    "價值：" + value[i - 1]);

            for (int j = 0; j <= capacity; j++) {

                // 不拿
                dp[i][j] = dp[i - 1][j];

                // 可以拿
                if (j >= weight[i - 1]) {

                    int notTake = dp[i - 1][j];

                    int take = dp[i - 1][j
                            - weight[i - 1]]
                            + value[i - 1];

                    dp[i][j] = Math.max(notTake,
                            take);
                }
            }
        }

        System.out.println(
                "\n最大價值：" +
                        dp[n][capacity]);

        System.out.println("\nDP 表格：");

        for (int i = 0; i <= n; i++) {

            for (int j = 0; j <= capacity; j++) {

                System.out.printf("%4d",
                        dp[i][j]);
            }

            System.out.println();
        }

        System.out.println(
                "\n時間複雜度：O(N × W)");

        System.out.println(
                "N = 物品數量");

        System.out.println(
                "W = 背包容量");

        System.out.println(
                "原因：需要建立 DP 二維表格");
    }
}