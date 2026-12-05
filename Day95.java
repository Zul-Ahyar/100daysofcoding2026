public class Day95 {
    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {
        System.out.println("Penjumlahan: " + tambah(10, 5));
        System.out.println("Pengurangan: " + kurang(10, 5));
        System.out.println("Perkalian: " + kali(10, 5));
        System.out.println("Pembagian: " + bagi(10, 5));
    }
}
