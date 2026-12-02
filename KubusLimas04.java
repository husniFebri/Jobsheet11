import java.util.Scanner;

public class KubusLimas04 {
    static int luasPersegi(int s) {
        return s * s;
    }
    static int volumeKubus(int s) {
        return s * s * s;
    }
    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }
    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * (double) t / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;
        do {
            System.out.println("\nMENU PILIHAN PERHITUNGAN");
            System.out.println("1.Luas Persegi");
            System.out.println("2.Volume Kubus");
            System.out.println("3.Luas Permukaan Kubus");
            System.out.println("4.Volume Limas Persegi");
            System.out.println("0.Berhenti");
            System.out.print("Silahkan Pilih Menu : ");
            menu = sc.nextInt();

            int s,t;
            if (menu == 1) {
                System.out.print("Masukkan Sisi : ");
                s = sc.nextInt();
                System.out.println("Luas Persegi = " + luasPersegi(s));
            } else if (menu == 2) {
                System.out.print("Masukkan Sisi : ");
                s = sc.nextInt();
                System.out.println("Volume Kubus = " + volumeKubus(s));
            } else if (menu == 3) {
                System.out.print("Masukkan Sisi : ");
                s = sc.nextInt();
                System.out.println("Luas Permukaan Kubus = " + luasPermukaanKubus(s));
            } else if (menu == 4) {
                System.out.print("Masukkan Sisi Alas : ");
                s = sc.nextInt();
                System.out.print("Masukkan Tinggi : ");
                t = sc.nextInt();
                System.out.println("Volume Limas Persegi = " + volumeLimasPersegi(s, t));
            } else if (menu == 0) {
                System.out.println("===== Program Berhenti =====");
            } else {
                System.out.println("\nPilihan tidak tersedia. Silahkan Input ulang!");
            }
        } while (menu != 0);
        sc.close();
    }
}
