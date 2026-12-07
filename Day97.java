public class Day97 {

    public static int faktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * faktorial(n - 1);
    }

    public static void main(String[] args) {
        int hasil = faktorial(5);
        System.out.println("Hasil faktorial 5 = " + hasil);
    }
}
