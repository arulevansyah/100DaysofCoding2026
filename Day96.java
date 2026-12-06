import java.util.Scanner;
public class Day96 {
    static int hitungluaspersegi(int sisi) {
        return sisi * sisi;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan sisi: ");
        int sisi = s.nextInt();

        System.out.println("Luas persegi: " + hitungluaspersegi(sisi));

        s.close();
    }
}
