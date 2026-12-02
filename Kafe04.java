import java.util.Scanner;

public class Kafe04 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lanjut = 'y';
        int totalKeseluruhan = 0;
        Menu("Andi", true);

        while (lanjut == 'y' || lanjut == 'Y') {
            System.out.print("\nMasukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            int totalBayar = hitungTotalHarga04(pilihanMenu, banyakItem);
            totalKeseluruhan += totalBayar;

            System.out.print("Ada tambahan lagi? (y/n) : ");
            lanjut = sc.next().charAt(0);
        }

        System.out.print("Masukkan kode promo: ");
        String kode = sc.next();

        double diskon = hitungDiskon(totalKeseluruhan, kode, true);
        double totalAkhir = totalKeseluruhan - diskon;
        
        System.out.println("Total pesanan Anda  : Rp " + totalKeseluruhan);
        System.out.println("Besar diskon        : Rp " + diskon);
        System.out.println("Total setelah diskon: Rp " + totalAkhir);
        
        sc.close();
    }

    public static int hitungTotalHarga04(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    static double hitungDiskon(double total, String kodePromo, boolean isMember) {
        double diskon = 0;
        double diskonMember = 0;
        if (kodePromo == "DISKON50") {
            diskon = total * 0.5;
        } else if (kodePromo == "DISKON30") {
            diskon = total * 0.3;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskonMember = total * 0.1;
        }

        return diskon + diskonMember;
    }

}
