public class Day99 {
    static boolean cekPrima(int n) {
        if (n <= 1) {
            return false;
        }
        for (int z = 2; z * z <= n; z++) {
            if (n % z == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int N = 20;
        System.out.print("Deretan Bilangan Prima 1-" + N + ": ");
        for (int w = 1; w <= N; w++) {
            if (cekPrima(w)) {
                System.out.print(w + " ");
            }
        }
    }
}
