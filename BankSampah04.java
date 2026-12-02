import java.util.Scanner;

public class BankSampah04 {
    static double[] inputSetoran(Scanner sc, int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int setoranMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[setoranMax]) {
                setoranMax = i;
            }
        }
        return setoranMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah : ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(sc, n);
        tampilSetoran(setoran);

        System.out.println("\n=== SALDO TIAP NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + " : Rp " + saldo);
        }

        double totalBerat = totalSetoran(setoran);
        int setoranMax = nasabahTerbanyak(setoran);

        System.out.println("\n=== REKAP AKHIR ===");
        System.out.println("Total berat setoran : " + totalBerat + " kg");
        System.out.println("Total saldo         : Rp " + hitungSaldo(totalBerat, hargaPerKg));
        System.out.println("Setoran terbanyak   : Nasabah ke-" + (setoranMax + 1) + " (" + setoran[setoranMax] + " kg)");

        sc.close();
    }
}