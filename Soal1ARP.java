// Mengimpor DecimalFormat untuk membentuk tampilan angka menjadi format mata uang Rupiah yang rapi
import java.text.DecimalFormat;
// Mengimpor DecimalFormatSymbols agar pemisah ribuan dapat diatur menggunakan titik sesuai standar Indonesia
import java.text.DecimalFormatSymbols;
// Mengimpor Scanner untuk membaca masukan jumlah kopi dan teh dari pengguna melalui keyboard
import java.util.Scanner;

// Mendefinisikan kelas utama Soal1ARP sebagai wadah program kasir sederhana Warung Kopi Bu Sari
public class Soal1ARP {

    // Menyimpan harga satu gelas kopi sebagai konstanta agar konsisten di seluruh perhitungan
    private static final int HARGA_KOPI = 5000;
    // Menyimpan harga satu gelas teh sebagai konstanta agar mudah diperbarui jika tarif berubah
    private static final int HARGA_TEH = 3000;
    // Menetapkan batas minimal total belanja agar pembeli berhak mendapatkan potongan harga
    private static final int BATAS_DISKON = 50000;
    // Menyimpan persentase diskon sebesar 10% dalam bilangan bulat untuk menghindari galat pembulatan desimal
    private static final int PERSEN_DISKON = 10;

    // Memformat nominal bilangan bulat menjadi teks Rupiah bertitik agar struk mudah dibaca pengguna
    private static String formatRupiah(int nominal) {
        // Membuat objek simbol format angka agar pengaturan pemisah tidak bergantung pada bahasa sistem
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        // Menetapkan titik sebagai pemisah ribuan mengikuti konvensi penulisan mata uang Indonesia
        simbol.setGroupingSeparator('.');
        // Membuat pemformat angka dengan pola ribuan dan digit nol eksplisit agar nilai nol tetap tampil Rp0
        DecimalFormat formatter = new DecimalFormat("#,##0", simbol);
        // Mengembalikan awalan Rp yang digabungkan dengan nominal terformat sebagai hasil akhir
        return "Rp" + formatter.format(nominal);
    }

    // Membaca dan memvalidasi jumlah gelas agar program menolak huruf maupun angka negatif
    private static int bacaJumlahGelas(Scanner scanner, String labelInput) {
        // Mengulang permintaan input hingga pengguna memasukkan bilangan bulat non-negatif yang valid
        while (true) {
            // Menampilkan label permintaan input agar pengguna mengetahui menu yang harus diisi
            System.out.print(labelInput);
            // Memeriksa apakah masukan berikutnya berupa bilangan bulat sebelum dibaca untuk mencegah error
            if (scanner.hasNextInt()) {
                // Menyimpan bilangan bulat yang dimasukkan pengguna untuk diperiksa batas nilainya
                int jumlah = scanner.nextInt();
                // Memastikan jumlah gelas tidak negatif karena pembelian tidak mungkin bernilai minus
                if (jumlah >= 0) {
                    // Mengembalikan jumlah gelas yang valid ke pemanggil agar dapat diproses lebih lanjut
                    return jumlah;
                // Menangani kondisi ketika pengguna memasukkan bilangan negatif
                } else {
                    // Memberi tahu pengguna bahwa jumlah gelas minimal nol agar segera memasukkan ulang
                    System.out.println("Input tidak valid! Jumlah gelas tidak boleh negatif.");
                }
            // Menangani kondisi ketika masukan bukan berupa bilangan bulat
            } else {
                // Menghentikan pembacaan secara aman apabila aliran input sudah berakhir
                if (!scanner.hasNext()) {
                    // Mengembalikan nilai nol agar program tidak berhenti paksa saat input habis
                    return 0;
                }
                // Membuang token yang salah dari buffer agar perulangan tidak terjebak pada input yang sama
                scanner.next();
                // Memberi tahu pengguna untuk memasukkan angka bulat yang benar pada percobaan berikutnya
                System.out.println("Input tidak valid! Harap masukkan angka bulat.");
            }
        }
    }

    // Menjadi titik awal eksekusi program kasir Warung Kopi Bu Sari
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima masukan pengguna dari konsol standar
        Scanner scanner = new Scanner(System.in);
        // Menampilkan judul program agar pengguna mengetahui aplikasi kasir yang sedang dijalankan
        System.out.println("=== Warung Kopi Bu Sari ===");
        // Menampilkan daftar harga satuan agar pembeli mengetahui tarif kopi dan teh sebelum memesan
        System.out.println("Menu : Kopi " + formatRupiah(HARGA_KOPI) + " | Teh " + formatRupiah(HARGA_TEH));
        // Menginformasikan syarat promo diskon agar pembeli mengetahui batas minimal potongan harga
        System.out.println("Promo: Diskon " + PERSEN_DISKON + "% untuk minimal belanja " + formatRupiah(BATAS_DISKON));
        // Mencetak garis pemisah agar bagian informasi menu terpisah rapi dari area input transaksi
        System.out.println("----------------------------------------------");

        // Menyiapkan penanda perulangan agar kasir dapat melayani transaksi berulang tanpa menjalankan ulang program
        boolean lanjutTransaksi = true;
        // Menjalankan proses kasir berulang selama pengguna masih ingin menghitung transaksi baru
        while (lanjutTransaksi) {
            // Meminta dan memvalidasi jumlah gelas kopi yang dibeli oleh pelanggan
            int jumlahKopi = bacaJumlahGelas(scanner, "Jumlah kopi  : ");
            // Meminta dan memvalidasi jumlah gelas teh yang dibeli oleh pelanggan
            int jumlahTeh = bacaJumlahGelas(scanner, "Jumlah teh   : ");

            // Menghitung subtotal kopi dari harga satuan kopi dikali jumlah gelas yang dibeli
            int subtotalKopi = HARGA_KOPI * jumlahKopi;
            // Menghitung subtotal teh dari harga satuan teh dikali jumlah gelas yang dibeli
            int subtotalTeh = HARGA_TEH * jumlahTeh;
            // Menjumlahkan subtotal kopi dan teh untuk memperoleh total harga sebelum diskon
            int totalHarga = subtotalKopi + subtotalTeh;

            // Menyiapkan variabel diskon dengan nilai awal nol sebelum pengecekan syarat promo
            int diskon = 0;
            // Memeriksa apakah total harga mencapai minimal Rp50.000 agar pembeli mendapat potongan 10%
            if (totalHarga >= BATAS_DISKON) {
                // Menghitung besaran diskon 10% dari total harga menggunakan aritmatika bilangan bulat
                diskon = (totalHarga * PERSEN_DISKON) / 100;
            // Menangani kondisi ketika total harga belum memenuhi batas minimum promo
            } else {
                // Menetapkan diskon tetap nol karena total belanja masih di bawah syarat diskon
                diskon = 0;
            }

            // Mengurangi total harga dengan diskon untuk menentukan nominal akhir yang harus dibayar
            int totalBayar = totalHarga - diskon;

            // Mencetak garis pemisah sebelum struk agar ringkasan pembayaran mudah dibaca
            System.out.println("----------------------------------------------");
            // Menampilkan rincian perhitungan kopi agar pembeli dapat memeriksa kembali pesanannya
            System.out.println("Rincian kopi : " + jumlahKopi + " x " + formatRupiah(HARGA_KOPI) + " = " + formatRupiah(subtotalKopi));
            // Menampilkan rincian perhitungan teh agar pembeli dapat memeriksa kembali pesanannya
            System.out.println("Rincian teh  : " + jumlahTeh + " x " + formatRupiah(HARGA_TEH) + " = " + formatRupiah(subtotalTeh));
            // Menampilkan total harga kotor sebelum potongan diskon diterapkan
            System.out.println("Total harga  : " + formatRupiah(totalHarga));
            // Menampilkan nominal diskon yang diperoleh pembeli pada transaksi ini
            System.out.println("Diskon       : " + formatRupiah(diskon));
            // Menampilkan total akhir yang harus dibayarkan oleh pembeli kepada kasir
            System.out.println("Total bayar  : " + formatRupiah(totalBayar));

            // Memberikan informasi tambahan mengenai status promo berdasarkan apakah pembeli mendapat diskon
            if (diskon > 0) {
                // Menyampaikan konfirmasi bahwa pembeli berhasil memperoleh potongan harga 10%
                System.out.println("Keterangan   : Selamat! Anda mendapat diskon " + PERSEN_DISKON + "%.");
            // Menangani tampilan keterangan ketika pembeli belum mencapai batas minimal diskon
            } else {
                // Menghitung kekurangan belanja agar pembeli tahu berapa tambahan untuk mendapat diskon
                int kurangBelanja = BATAS_DISKON - totalHarga;
                // Menampilkan selisih belanja yang dibutuhkan untuk menikmati promo pada pembelian berikutnya
                System.out.println("Keterangan   : Tambah " + formatRupiah(kurangBelanja) + " lagi untuk diskon " + PERSEN_DISKON + "%.");
            }

            // Mencetak garis penutup struk untuk memisahkan akhir transaksi dari pertanyaan selanjutnya
            System.out.println("----------------------------------------------");
            // Menanyakan apakah kasir ingin memproses transaksi lain tanpa harus menjalankan ulang program
            System.out.print("Hitung transaksi lagi? (y/n): ");
            // Memeriksa ketersediaan input berikutnya agar program tidak error saat aliran input berakhir
            if (scanner.hasNext()) {
                // Membaca pilihan pengguna untuk menentukan apakah perulangan transaksi dilanjutkan
                String pilihan = scanner.next();
                // Memperbarui penanda perulangan menjadi true hanya jika pengguna mengetik huruf y
                lanjutTransaksi = pilihan.equalsIgnoreCase("y");
            // Menangani kondisi ketika tidak ada lagi input yang tersedia pada aliran standar
            } else {
                // Menghentikan perulangan secara bersih agar program berakhir tanpa exception
                lanjutTransaksi = false;
            }
        }

        // Menampilkan salam penutup sebagai tanda bahwa sesi kasir telah selesai digunakan
        System.out.println("Terima kasih telah berbelanja di Warung Kopi Bu Sari!");
        // Menutup objek Scanner untuk membebaskan sumber daya input sistem yang sudah tidak dipakai
        scanner.close();
    }
}
