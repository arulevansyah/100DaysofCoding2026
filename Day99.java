import java.util.Scanner;
public class Day99 {
    public static boolean isPrima(int angka) {

        if (angka < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(angka); i++) {
            if (angka % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int n = s.nextInt();

        System.out.println("Bilangan prima dari 1 sampai " + n + ":");

        for (int i = 1; i <= n; i++) {
            if (isPrima(i)) {
                System.out.print(i + " ");
            }
        }

        s.close();
    }
}
