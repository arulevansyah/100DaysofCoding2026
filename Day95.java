import java.util.Scanner;
public class Day95 {
    static double penjumlahan(double a, double b) {
        return a + b;
    }
    static double pengurangan(double a, double b) {
        return a - b;
    }
    static double perkalian(double a, double b) {
        return a * b;
    }
    static double pemabgian(double a, double b) {
        return a / b;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan angka pertama\t: ");
        double a = s.nextDouble();
        System.out.print("Masukkan angka kedua\t: ");
        double b = s.nextDouble();

        System.out.println("\n  ==== HASIL ====");
        System.out.println("Penjumlahan\t: " + penjumlahan(a, b));
        System.out.println("Pengurangan\t: " + pengurangan(a, b));
        System.out.println("Perkalian\t: " + perkalian(a, b));

        if (b != 0) {
            System.out.println("Pembagian\t: " + pemabgian(a, b));
        } else {
            System.out.println("Tidak bisa dibagi dengan nol!");
        }

        s.close();
    }
}
