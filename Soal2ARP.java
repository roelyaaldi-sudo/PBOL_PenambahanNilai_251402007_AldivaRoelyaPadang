// Mendefinisikan kelas utama Soal2ARP sebagai program penghitung rekap nilai kuis praktikum Andi
public class Soal2ARP {

    // Menetapkan batas nilai minimal kelulusan agar standar evaluasi konsisten di seluruh program
    private static final int BATAS_LULUS = 70;

    // Menentukan predikat huruf berdasarkan rata-rata nilai agar hasil evaluasi lebih informatif
    private static String tentukanPredikat(double rataRata) {
        // Memberikan predikat A apabila rata-rata menunjukkan capaian sangat baik minimal 85
        if (rataRata >= 85.0) {
            // Mengembalikan huruf A sebagai tanda performa sangat memuaskan
            return "A";
        // Memberikan predikat B apabila rata-rata berada pada rentang baik mulai dari 75
        } else if (rataRata >= 75.0) {
            // Mengembalikan huruf B sebagai tanda performa baik
            return "B";
        // Memberikan predikat C apabila rata-rata masih memenuhi batas minimal kelulusan 70
        } else if (rataRata >= BATAS_LULUS) {
            // Mengembalikan huruf C sebagai tanda performa cukup untuk lulus
            return "C";
        // Memberikan predikat D apabila rata-rata di bawah KKM namun masih minimal 55
        } else if (rataRata >= 55.0) {
            // Mengembalikan huruf D sebagai tanda perlu perbaikan melalui remedial
            return "D";
        // Menangani nilai rata-rata yang berada di bawah 55
        } else {
            // Mengembalikan huruf E sebagai tanda penguasaan materi masih sangat kurang
            return "E";
        }
    }

    // Menjadi titik awal eksekusi program analisis nilai kuis Andi
    public static void main(String[] args) {
        // Menyimpan kelima nilai kuis praktikum Andi ke dalam satu array agar mudah diolah dengan perulangan
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Memastikan array berisi data sebelum mengakses elemen pertama agar terhindar dari ArrayIndexOutOfBoundsException
        if (nilaiKuis.length == 0) {
            // Memberi tahu pengguna bahwa perhitungan tidak dapat dilakukan karena belum ada nilai kuis
            System.out.println("Belum ada data nilai kuis untuk dihitung.");
            // Menghentikan eksekusi method main lebih awal karena tidak ada data yang bisa diproses
            return;
        }

        // Menyiapkan akumulator total nilai dari nol untuk menjumlahkan seluruh elemen array
        int totalNilai = 0;
        // Menginisialisasi nilai tertinggi dengan elemen pertama sebagai acuan pembanding awal
        int nilaiTertinggi = nilaiKuis[0];
        // Menginisialisasi nilai terendah dengan elemen pertama agar perbandingan selalu akurat terhadap isi array
        int nilaiTerendah = nilaiKuis[0];
        // Menyimpan nomor urut kuis dengan nilai tertinggi dimulai dari kuis pertama
        int kuisTertinggi = 1;
        // Menyimpan nomor urut kuis dengan nilai terendah dimulai dari kuis pertama
        int kuisTerendah = 1;
        // Menyiapkan penghitung jumlah kuis yang mencapai KKM untuk melengkapi laporan evaluasi
        int jumlahLulusKkm = 0;

        // Menampilkan judul laporan agar informasi nilai praktikum tersaji dengan rapi
        System.out.println("=== Rekap Nilai Kuis Praktikum Andi ===");
        // Menampilkan subjudul daftar nilai sebelum merinci capaian tiap kuis
        System.out.println("Daftar Nilai:");

        // Menelusuri setiap elemen array nilaiKuis untuk menghitung total, ekstremum, dan rincian tiap kuis
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Mengambil nilai kuis pada indeks saat ini ke variabel lokal agar kode di dalam loop mudah dibaca
            int nilaiSekarang = nilaiKuis[i];
            // Menambahkan nilai kuis saat ini ke akumulator totalNilai sebagai dasar perhitungan rata-rata
            totalNilai += nilaiSekarang;

            // Memperbarui nilai tertinggi apabila ditemukan nilai kuis yang lebih besar dari rekor sebelumnya
            if (nilaiSekarang > nilaiTertinggi) {
                // Menyimpan nilai yang lebih besar sebagai nilai tertinggi terbaru
                nilaiTertinggi = nilaiSekarang;
                // Mencatat nomor kuis (berbasis 1) yang menghasilkan nilai tertinggi tersebut
                kuisTertinggi = i + 1;
            }

            // Memperbarui nilai terendah apabila ditemukan nilai kuis yang lebih kecil dari rekor sebelumnya
            if (nilaiSekarang < nilaiTerendah) {
                // Menyimpan nilai yang lebih kecil sebagai nilai terendah terbaru
                nilaiTerendah = nilaiSekarang;
                // Mencatat nomor kuis (berbasis 1) yang menghasilkan nilai terendah tersebut
                kuisTerendah = i + 1;
            }

            // Menyiapkan teks keterangan per kuis untuk menunjukkan apakah nilai memenuhi KKM
            String keteranganKuis;
            // Memeriksa apakah nilai kuis saat ini mencapai batas minimal KKM 70
            if (nilaiSekarang >= BATAS_LULUS) {
                // Menambah jumlah kuis yang berhasil memenuhi standar kelulusan
                jumlahLulusKkm++;
                // Menandai kuis saat ini telah memenuhi KKM
                keteranganKuis = "Memenuhi KKM";
            // Menangani kondisi ketika nilai kuis saat ini belum mencapai KKM
            } else {
                // Menandai kuis saat ini berada di bawah KKM sehingga perlu perhatian
                keteranganKuis = "Di bawah KKM";
            }

            // Menampilkan rincian nilai dan status masing-masing kuis agar Andi dapat mengevaluasi tiap pertemuan
            System.out.println("- Kuis " + (i + 1) + " : " + nilaiSekarang + " (" + keteranganKuis + ")");
        }

        // Membagi total nilai dengan jumlah kuis memakai tipe double agar hasil rata-rata mempertahankan angka desimal
        double rataRata = (double) totalNilai / nilaiKuis.length;

        // Menyiapkan variabel status kelulusan berdasarkan perbandingan rata-rata terhadap batas lulus
        String status;
        // Memeriksa apakah rata-rata Andi minimal 70 sesuai syarat kelulusan pada soal
        if (rataRata >= BATAS_LULUS) {
            // Menetapkan status Lulus karena rata-rata telah memenuhi atau melampaui batas minimal
            status = "Lulus";
        // Menangani kondisi ketika rata-rata Andi berada di bawah batas minimal 70
        } else {
            // Menetapkan status Remedial karena rata-rata belum mencukupi syarat kelulusan
            status = "Remedial";
        }

        // Menentukan predikat huruf dari rata-rata akhir sebagai informasi tambahan pada laporan
        String predikat = tentukanPredikat(rataRata);

        // Mencetak garis pemisah agar ringkasan hasil akhir tampak jelas dari daftar nilai kuis
        System.out.println("---------------------------------------");
        // Menampilkan nilai rata-rata keseluruhan kuis Andi
        System.out.println("Rata-rata      : " + rataRata);
        // Menampilkan nilai tertinggi beserta nomor kuis pencapainya
        System.out.println("Nilai tertinggi: " + nilaiTertinggi + " (Kuis " + kuisTertinggi + ")");
        // Menampilkan nilai terendah beserta nomor kuis pencapainya
        System.out.println("Nilai terendah : " + nilaiTerendah + " (Kuis " + kuisTerendah + ")");
        // Menampilkan predikat huruf untuk menggambarkan kategori capaian Andi
        System.out.println("Predikat       : " + predikat);
        // Menampilkan proporsi kuis yang memenuhi KKM dibandingkan total kuis yang diikuti
        System.out.println("Kuis lulus KKM : " + jumlahLulusKkm + " dari " + nilaiKuis.length + " kuis");
        // Menampilkan status akhir kelulusan Andi apakah Lulus atau Remedial
        System.out.println("Status         : " + status);
    }
}
