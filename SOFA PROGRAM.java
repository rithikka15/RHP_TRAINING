import java.util.*;

public class SofaProblemBasic {

    static int M, N;
    static char[][] grid;

    static boolean isFree(int r, int c) {
        return r >= 0 && r < M && c >= 0 && c < N && grid[r][c] != 'H';
    }

    static int[] makeState(int r1, int c1, int r2, int c2, int steps) {
        if (r1 < r2 || (r1 == r2 && c1 <= c2)) {
            return new int[]{r1, c1, r2, c2, steps};
        } else {
            return new int[]{r2, c2, r1, c1, steps};
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        M = sc.nextInt();
        N = sc.nextInt();

        grid = new char[M][N];
        int sr1 = -1, sc1 = -1, sr2 = -1, sc2 = -1;
        int tr1 = -1, tc1 = -1, tr2 = -1, tc2 = -1;

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                char ch = sc.next().charAt(0);
                grid[i][j] = ch;

                if (ch == 's') {
                    if (sr1 == -1) {
                        sr1 = i;
                        sc1 = j;
                    } else {
                        sr2 = i;
                        sc2 = j;
                    }
                } else if (ch == 'S') {
                    if (tr1 == -1) {
                        tr1 = i;
                        tc1 = j;
                    } else {
                        tr2 = i;
                        tc2 = j;
                    }
                }
            }
        }

        if (sr2 == -1 || tr2 == -1) {
            System.out.println("Not Possible");
            return;
        }

        int[] start = makeState(sr1, sc1, sr2, sc2, 0);
        int[] goal = makeState(tr1, tc1, tr2, tc2, 0);

        boolean[][][][] visited = new boolean[M][N][M][N];
        Queue<int[]> queue = new LinkedList<>();

        queue.add(start);
        visited[start[0]][start[1]][start[2]][start[3]] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r1 = curr[0], c1 = curr[1];
            int r2 = curr[2], c2 = curr[3];
            int steps = curr[4];

            if (r1 == goal[0] && c1 == goal[1] && r2 == goal[2] && c2 == goal[3]) {
                System.out.println(steps);
                return;
            }

            for (int d = 0; d < 4; d++) {
                int nr1 = r1 + dr[d], nc1 = c1 + dc[d];
                int nr2 = r2 + dr[d], nc2 = c2 + dc[d];

                if (isFree(nr1, nc1) && isFree(nr2, nc2)) {
                    int[] next = makeState(nr1, nc1, nr2, nc2, steps + 1);
                    if (!visited[next[0]][next[1]][next[2]][next[3]]) {
                        visited[next[0]][next[1]][next[2]][next[3]] = true;
                        queue.add(next);
                    }
                }
            }

            if (r1 == r2) { 
                if (isFree(r1 + 1, c1) && isFree(r1 + 1, c2)) {
                    addIfUnvisited(queue, visited, makeState(r1, c1, r1 + 1, c1, steps + 1));
                    addIfUnvisited(queue, visited, makeState(r1, c2, r1 + 1, c2, steps + 1));
                }
                if (isFree(r1 - 1, c1) && isFree(r1 - 1, c2)) {
                    addIfUnvisited(queue, visited, makeState(r1 - 1, c1, r1, c1, steps + 1));
                    addIfUnvisited(queue, visited, makeState(r1 - 1, c2, r1, c2, steps + 1));
                }
            } else {  (c1 == c2)
                if (isFree(r1, c1 + 1) && isFree(r2, c1 + 1)) {
                    addIfUnvisited(queue, visited, makeState(r1, c1, r1, c1 + 1, steps + 1));
                    addIfUnvisited(queue, visited, makeState(r2, c1, r2, c1 + 1, steps + 1));
                }
                if (isFree(r1, c1 - 1) && isFree(r2, c1 - 1)) {
                    addIfUnvisited(queue, visited, makeState(r1, c1 - 1, r1, c1, steps + 1));
                    addIfUnvisited(queue, visited, makeState(r2, c1 - 1, r2, c1, steps + 1));
                }
            }
        }

        System.out.println("Not Possible");
    }

    static void addIfUnvisited(Queue<int[]> queue, boolean[][][][] visited, int[] state) {
        if (!visited[state[0]][state[1]][state[2]][state[3]]) {
            visited[state[0]][state[1]][state[2]][state[3]] = true;
            queue.add(state);
        }
    }
}
