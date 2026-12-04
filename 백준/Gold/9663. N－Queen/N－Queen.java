import java.util.*;

public class Main {
    static int N;
    static int[] col;
    static int cnt = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        col = new int[N + 1];
        nQueens(0);
        System.out.println(cnt);
    }

    static void nQueens(int i) {
        if (!promising(i)) return;

        if (i == N) {
            cnt++;
            return;
        }
        for (int j = 1; j <= N; j++) {
            col[i + 1] = j;
            nQueens(i + 1);
        }
    }

    static boolean promising(int i) {
        for (int k = 1; k < i; k++) {
            if (col[i] == col[k] || Math.abs(col[i] - col[k]) == i - k) {
                return false;
            }
        }
        return true;
    }
}