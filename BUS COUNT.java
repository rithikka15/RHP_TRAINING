import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int m = sc.nextInt();

        int[][] distMatrix = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                distMatrix[i][j] = sc.nextInt();
            }
        }

        int[] emp = new int[m];
        for (int i = 1; i < m; i++) {
            emp[i] = sc.nextInt();
        }

        int capacity = sc.nextInt();

        int[] minDist = new int[m];
        int[] parent = new int[m];
        boolean[] visited = new boolean[m];

        Arrays.fill(minDist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        minDist[0] = 0;

        for (int count = 0; count < m; count++) {
            int u = -1;
            for (int i = 0; i < m; i++) {
                if (!visited[i] && (u == -1 || minDist[i] < minDist[u])) {
                    u = i;
                }
            }

            if (u == -1 || minDist[u] == Integer.MAX_VALUE) break;
            visited[u] = true;

            for (int v = 0; v < m; v++) {
                if (!visited[v] && distMatrix[u][v] > 0) {
                    if (minDist[u] + distMatrix[u][v] < minDist[v]) {
                        minDist[v] = minDist[u] + distMatrix[u][v];
                        parent[v] = u;
                    }
                }
            }
        }

        Integer[] nodes = new Integer[m - 1];
        for (int i = 0; i < m - 1; i++) {
            nodes[i] = i + 1;
        }
        Arrays.sort(nodes, (a, b) -> Integer.compare(minDist[b], minDist[a]));

        int totalBuses = 0;

        for (int startNode : nodes) {
            while (emp[startNode] > 0) {
                totalBuses++;
                int seatsLeft = capacity;
                int curr = startNode;

                while (curr != 0 && curr != -1 && seatsLeft > 0) {
                    int picked = Math.min(emp[curr], seatsLeft);
                    emp[curr] -= picked;
                    seatsLeft -= picked;
                    curr = parent[curr];
                }
            }
        }

        System.out.println(totalBuses);
        sc.close();
    }
}
