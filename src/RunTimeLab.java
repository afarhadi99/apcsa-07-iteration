public class RunTimeLab {
    public static void main(String[] args) {
        int n = 1000;
        // Block A: single loop
        int stepsA = 0;
        for (int i = 0; i < n; i++) {
            stepsA++;
        }
        System.out.println("A: " + stepsA);

        // Block B: nested loop
        int m = 20;
        int stepsB = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                stepsB++;
            }
        }
        System.out.println("B: " + stepsB);

        // Block C: triangle
        int t = 10;
        int stepsC = 0;
        for (int i = 1; i <= t; i++) {
            for (int j = 1; j <= i; j++) {
                stepsC++;
            }
        }
        System.out.println("C: " + stepsC);

        // Block D: halving
        int h = 1000;
        int stepsD = 0;
        while (h > 1) {
            h = h / 2;
            stepsD++;
        }
        System.out.println("D: " + stepsD);
    }
}
