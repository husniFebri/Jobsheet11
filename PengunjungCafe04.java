public class PengunjungCafe04 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        int i = 1;
        daftarPengunjung(i,tamu);

        System.out.println("Uji fungsi 1 argumen : " + hitungTotalBelanja(2000));
        System.out.println("Uji fungsi 3 argumen : " + hitungTotalBelanja(2000, 3000, 4000));
        System.out.println("Uji fungsi 5 argumen : " + hitungTotalBelanja(2000,3000, 4000, 5000, 6000));
    }

    static int hitungTotalBelanja(int... harga){
        int total = 0;
        for (int i : harga) {
            total += i;
        }
        return total;
    }
}
