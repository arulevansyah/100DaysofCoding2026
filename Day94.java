import java.util.Scanner;

public class Day94 {
    static void sapa(String nama) {
        System.out.println("Halo, " + nama);
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan nama: ");
        String nama = s.nextLine();
        sapa(nama);

        s.close();
    }
}
