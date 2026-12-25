public class TraceLab {
    public static void main(String[] args) {
        // Block A
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i != j) {
                    System.out.print(i * 10 + j + " ");
                }
            }
            System.out.println();
        }
        System.out.println("---");
        // Block B
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                count++;
            }
        }
        System.out.println(count);
        System.out.println("---");
        // Block C
        int total = 0;
        for (int i = 1; i <= 3; i++) {
            int row = 1;
            for (int j = 1; j <= i; j++) {
                row *= 2;
                total += row;
            }
            System.out.println(row + " " + total);
        }
    }
}
