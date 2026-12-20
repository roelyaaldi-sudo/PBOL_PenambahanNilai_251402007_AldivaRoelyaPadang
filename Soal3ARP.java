// Mengimpor DecimalFormat untuk mengubah nominal biaya parkir menjadi format mata uang Rupiah bertitik
import java.text.DecimalFormat;
// Mengimpor DecimalFormatSymbols agar tanda pemisah ribuan dapat ditetapkan secara konsisten memakai titik
import java.text.DecimalFormatSymbols;

// Mendefinisikan kelas utama Soal3ARP sebagai program penghitung tarif parkir kampus Pak Joko
public class Soal3ARP {

    // Menyimpan tarif jam pertama sebagai konstanta agar aturan biaya awal terdokumentasi jelas
    private static final int TARIF_JAM_PERTAMA = 3000;
    // Menyimpan tarif tambahan untuk setiap jam berikutnya setelah jam pertama
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Menetapkan batas biaya maksimal per hari agar biaya parkir tidak melebihi ketentuan kampus
    private static final int BIAYA_MAKSIMAL = 15000;

    // Memformat nominal biaya menjadi string Rupiah dengan pemisah ribuan agar keluaran mudah dibaca
    private static String formatRupiah(int nominal) {
        // Membuat objek simbol pemformatan angka agar tidak terpengaruh pengaturan lokal komputer
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        // Menetapkan karakter titik sebagai pemisah ribuan mengikuti format Rupiah di Indonesia
        simbol.setGroupingSeparator('.');
        // Membuat pemformat angka dengan pola ribuan dan digit nol eksplisit untuk nominal nol
        DecimalFormat formatter = new DecimalFormat("#,##0", simbol);
        // Mengembalikan awalan Rp yang digabungkan dengan angka berformat titik ribuan
        return "Rp" + formatter.format(nominal);
    }

    // Menghitung biaya parkir motor berdasarkan lama jam parkir sesuai ketentuan tarif kampus
    public static int hitungBiaya(int jam) {
        // Memvalidasi durasi parkir agar nilai nol atau negatif tidak menghasilkan biaya yang keliru
        if (jam <= 0) {
            // Mengembalikan nol rupiah karena tidak ada durasi parkir sah yang harus ditagihkan
            return 0;
        }

        // Menyiapkan variabel penampung hasil perhitungan biaya parkir sebelum pengecekan batas maksimal
        int biaya;
        // Memeriksa apakah motor hanya parkir selama satu jam sehingga cukup dikenai tarif jam pertama
        if (jam == 1) {
            // Menetapkan biaya sebesar tarif jam pertama yaitu Rp3.000
            biaya = TARIF_JAM_PERTAMA;
        // Menangani durasi parkir lebih dari satu jam yang dikenai tarif progresif per jam tambahan
        } else {
            // Menghitung jumlah jam tambahan di luar jam pertama yang telah dikenai tarif dasar
            int jamTambahan = jam - 1;
            // Menjumlahkan tarif jam pertama dengan perkalian jam tambahan terhadap tarif per jam berikutnya
            biaya = TARIF_JAM_PERTAMA + (jamTambahan * TARIF_JAM_BERIKUTNYA);
        }

        // Memeriksa apakah biaya hasil hitungan melampaui batas maksimal harian sebesar Rp15.000
        if (biaya > BIAYA_MAKSIMAL) {
            // Membatasi biaya menjadi tarif maksimal harian agar tidak melebihi aturan parkir kampus
            biaya = BIAYA_MAKSIMAL;
        }

        // Mengembalikan biaya parkir final kepada pemanggil method untuk ditampilkan dan dijumlahkan
        return biaya;
    }

    // Menjadi titik awal eksekusi program untuk menghitung biaya parkir tiga motor dan total pendapatan
    public static void main(String[] args) {
        // Menyimpan durasi parkir ketiga motor (1 jam, 4 jam, dan 10 jam) dalam array agar method dipanggil berulang tanpa duplikasi
        int[] durasiParkir = {1, 4, 10};
        // Menyiapkan akumulator total pendapatan dari nol untuk menjumlahkan biaya seluruh motor
        int totalPendapatan = 0;

        // Menampilkan judul program agar laporan parkir kampus terlihat terstruktur
        System.out.println("=== Sistem Parkir Kampus Pak Joko ===");
        // Menampilkan ringkasan aturan tarif agar pengguna langsung memahami dasar perhitungan biaya
        System.out.println("Tarif: Jam pertama " + formatRupiah(TARIF_JAM_PERTAMA) + " | Jam berikutnya " + formatRupiah(TARIF_JAM_BERIKUTNYA) + " | Maksimal " + formatRupiah(BIAYA_MAKSIMAL) + "/hari");
        // Mencetak garis pemisah sebelum rincian biaya masing-masing motor ditampilkan
        System.out.println("---------------------------------------------------------------------------");

        // Menjalankan perulangan untuk memanggil method hitungBiaya berulang kali dengan jam berbeda bagi tiap motor
        for (int i = 0; i < durasiParkir.length; i++) {
            // Mengambil durasi jam parkir motor pada indeks saat ini untuk dikirim sebagai argumen method
            int jam = durasiParkir[i];
            // Memanggil method hitungBiaya secara terpusat untuk memperoleh tarif motor saat ini
            int biayaMotor = hitungBiaya(jam);
            // Menambahkan biaya motor saat ini ke total pendapatan keseluruhan
            totalPendapatan += biayaMotor;

            // Menyiapkan keterangan tambahan apabila motor terkena pembatasan tarif maksimal harian
            String catatanTarif = "";
            // Memeriksa apakah biaya motor menyentuh tarif maksimal untuk memberi penjelasan pada keluaran
            if (biayaMotor == BIAYA_MAKSIMAL) {
                // Menambahkan label keterangan agar petugas mengetahui tarif maksimal harian telah diterapkan
                catatanTarif = " (Tarif maksimal harian)";
            }

            // Membentuk label motor dan durasi agar lebar kolom konsisten untuk durasi satu maupun dua digit
            String labelMotor = String.format("%-17s", "Motor " + (i + 1) + " (" + jam + " jam)");
            // Menampilkan label motor yang sejajar beserta biaya parkir terformat dan catatan tarif bila ada
            System.out.println(labelMotor + ": " + formatRupiah(biayaMotor) + catatanTarif);
        }

        // Menghitung rata-rata biaya per motor untuk memberi ringkasan tambahan bagi petugas parkir
        int rataRataBiaya = totalPendapatan / durasiParkir.length;

        // Mencetak garis pemisah antara rincian per motor dan total pendapatan akhir
        System.out.println("---------------------------------------------------------------------------");
        // Menampilkan total pendapatan yang terkumpul dari seluruh motor yang parkir
        System.out.println("Total pendapatan : " + formatRupiah(totalPendapatan));
        // Menampilkan rata-rata pendapatan per motor sebagai informasi evaluasi harian
        System.out.println("Rata-rata biaya  : " + formatRupiah(rataRataBiaya) + "/motor");
    }
}
