import java.util.Scanner;
public class KingTreasury {
    int findSum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + findSum(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        KingTreasury kt = new KingTreasury();
        int total = kt.findSum(n);

        System.out.println(total);

        sc.close();
    }
}

