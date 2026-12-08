import java.util.*;

public class RabbitCarrotShortestPath {
    public static int findShortestPath(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        
        int startR = -1, startC = -1;
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 'R') {
                    startR = r;
                    startC = c;
                    break;
                }
            }
        }
        
        if (startR == -1) return -1;

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];
        
        queue.offer(new int[]{startR, startC, 0});
        visited[startR][startC] = true;
        
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            int dist = curr[2];
            
            if (grid[r][c] == 'C') {
                return dist;
            }
            
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols 
                        && !visited[nr][nc] && grid[nr][nc] != '#') {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc, dist + 1});
                }
            }
        }
        
        return -1; 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();
        
        char[][] grid = new char[rows][cols];
        
        for (int r = 0; r < rows; r++) {
            String rowStr = scanner.next();
            grid[r] = rowStr.toCharArray();
        }
        
        int steps = findShortestPath(grid);
        System.out.println(steps);
        
        scanner.close();
    }
}
