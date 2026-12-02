import java.util.Scanner;

public class HitungBalok04 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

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

            int vol = hitungVolume(t, p, l);
            int lp = hitungLuasPermukaanBalok(p, l, t);

            System.out.println("Volume Balok         : " + vol);
            System.out.println("Luas Permukaan Balok : " + lp);
        }

        input.close();
    }
}