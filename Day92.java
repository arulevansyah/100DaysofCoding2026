import java.util.Scanner;

public class Day92 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        double angka = s.nextDouble();
        
        // Math.ceil()
        System.out.println("Math.ceil()");
        System.out.println("Hasil: " + Math.ceil(angka));

        // Math.floor()
        System.out.println("\nMath.floor()");
        System.out.println("Hasil: " + Math.floor(angka));

        // Math.round()
        System.out.println("\nMath.round()");
        System.out.println("Hasil: " + Math.round(angka));

        s.close();
    }
}
