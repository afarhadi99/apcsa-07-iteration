public class TraceMarathon {
    public static void main(String[] args) {
        // Program 1
        {
            int x = 2;
            while (x < 50) {
                x = x * x;
            }
            System.out.println(x);
        }
        // Program 2
        {
            int n = 1;
            while (n < 3) {
                n += 4;
                System.out.print(n + " ");
            }
            System.out.println(n);
        }
        // Program 3
        {
            int c = 0, s = 0;
            for (int i = 1; i <= 20; i++) {
                if (i % 4 == 0 || i % 6 == 0) {
                    c++;
                    s += i;
                }
            }
            System.out.println(c + " " + s);
        }
        // Program 4
        {
            String w = "banana";
            int k = 0;
            for (int i = 0; i < w.length() - 1; i++) {
                if (w.substring(i, i + 1).equals("a")
                    && w.substring(i + 1, i + 2).equals("n")) {
                    k++;
                }
            }
            System.out.println(k);
        }
        // Program 5
        {
            for (int r = 1; r <= 3; r++) {
                for (int c = 3; c > r; c--) {
                    System.out.print("#");
                }
                System.out.println(r);
            }
        }
        // Program 6
        {
            int p = 0;
            for (int i = 1; i <= 4; i++) {
                for (int j = i; j <= 4; j += 2) {
                    p++;
                }
            }
            System.out.println(p);
        }
        // Program 7
        {
            int t = 0;
            for (int i = 10; i > 0; i -= 3) {
                t += i;
            }
            System.out.println(t);
        }
        // Program 8
        {
            int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
            for (int i = 1; i <= 5; i++) {
                int v = (i * 37) % 20;
                if (v < lo) lo = v;
                if (v > hi) hi = v;
            }
            System.out.println(lo + " " + hi);
        }
    }
}
