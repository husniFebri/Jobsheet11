import java.util.Scanner;

public class HitungBalok04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Balok ke-" + i + " ---");
            System.out.print("Masukkan panjang: ");
            int p = input.nextInt();
            System.out.print("Masukkan lebar  : ");
            int l = input.nextInt();
            System.out.print("Masukkan tinggi : ");
            int t = input.nextInt();

            int vol = p * l * t;
            int lp = 2 * ((p * l) + (p * t) + (l * t));

            System.out.println("Volume Balok         : " + vol);
            System.out.println("Luas Permukaan Balok : " + lp);
        }

        input.close();
    }
}