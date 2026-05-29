import java.util.Scanner;

public class SequentialSearchString {
    public static void main(String[] args) {
        // Deklarasi data array nama siswa sesuai instruksi tugas
        String[] namaSiswa = {"Misbahul", "Andre", "Ivan", "Andika", "Riyan", "Afrizal"};
        
        Scanner input = new Scanner(System.in);
        
        // Input kata kunci pencarian dari user
        System.out.print("Masukkan nama siswa yang dicari: ");
        String key = input.nextLine(); // Menggunakan nextLine() untuk mendukung input string
        
        // Variabel pembantu untuk menandai status pencarian
        boolean ketemu = false;
        int posisi = -1;
        
        // Proses pencarian berurutan dari kiri ke kanan
        for (int i = 0; i < namaSiswa.length; i++) {
            // Menggunakan equalsIgnoreCase() agar pencarian fleksibel (contoh: "andre" atau "ANDRE" tetap ketemu)
            if (namaSiswa[i].equalsIgnoreCase(key)) {
                ketemu = true; // Status berubah menjadi true jika data cocok
                posisi = i;    // Catat indeks posisi data ditemukan
                break;         // Hentikan perulangan untuk efisiensi
            }
        }
        
        // Percabangan untuk mengecek hasil akhir pencarian
        System.out.println("\nHasil Pencarian:");
        if (ketemu) {
            System.out.println("Siswa bernama '" + namaSiswa[posisi] + "' BERHASIL ditemukan pada indeks ke-" + posisi);
        } else {
            System.out.println("Nama yang dicari tidak ditemukan di dalam data array siswa.");
        }
        
        input.close();
    }
}
