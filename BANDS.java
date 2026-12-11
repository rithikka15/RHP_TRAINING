import java.util.Scanner;

public class Bands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int s = sc.nextInt();
        char[][] grid = new char[s][s];
        
        for (int i = 0; i < s; i++) {
            grid[i] = sc.next().toCharArray();
        }
        
        int band1OnTop = 0;
        int band2OnTop = 0;
        
        for (int r = 1; r < s - 1; r++) {
            for (int c = 1; c < s - 1; c++) {
                char curr = grid[r][c];
                if (curr == '.') continue;
                
                char other = (curr == '1') ? '2' : '1';
                
                boolean verticalCross = (grid[r - 1][c] == other && grid[r + 1][c] == other);
                boolean horizontalCross = (grid[r][c - 1] == other && grid[r][c + 1] == other);
                
                if (verticalCross || horizontalCross) {
                    if (curr == '1') {
                        band1OnTop++;
                    } else {
                        band2OnTop++;
                    }
                }
            }
        }
        
        if (band1OnTop > 0 && band2OnTop > 0) {
            System.out.print("Impossible");
        } else {
            System.out.print(band1OnTop + band2OnTop);
        }
        
        sc.close();
    }
}
