public class Day97 {
    static int faktorial(int n) {
        if (n <= 1) {
            return 1;
        } else {
            return n * faktorial(n - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("Faktorial dari 5: " + faktorial(5));
    }
}
