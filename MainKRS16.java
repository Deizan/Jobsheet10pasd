import java.util.Scanner;

public class MainKRS16 {

    public static void tampilkanMenu() {
        System.out.println("\n========================================");
        System.out.println("   SISTEM ANTRIAN PERSETUJUAN KRS DPA  ");
        System.out.println("========================================");
        System.out.println(" 1. Tambah Mahasiswa ke Antrian");
        System.out.println(" 2. Panggil Antrian untuk Proses KRS (2 mhs)");
        System.out.println(" 3. Tampilkan Semua Antrian");
        System.out.println(" 4. Tampilkan 2 Antrian Terdepan");
        System.out.println(" 5. Tampilkan Antrian Paling Akhir");
        System.out.println(" 6. Cek Antrian Kosong");
        System.out.println(" 7. Cek Antrian Penuh");
        System.out.println(" 8. Kosongkan Antrian");
        System.out.println(" 9. Cetak Jumlah Antrian");
        System.out.println("10. Cetak Jumlah yang Sudah KRS");
        System.out.println("11. Cetak Jumlah yang Belum KRS");
        System.out.println(" 0. Keluar");
        System.out.println("========================================");
        System.out.print("Pilih menu: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS16 antrian = new AntrianKRS16();
        int pilihan;

        System.out.println("Selamat datang di Sistem Antrian Persetujuan KRS");
        System.out.println("Kapasitas antrian: 10 | Kuota per DPA: 30 mahasiswa");

        do {
            tampilkanMenu();
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("NIM   : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas : ");
                    String kelas = sc.nextLine();
                    MahasiswaKRS16 mhs = new MahasiswaKRS16(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;
                case 2:
                    antrian.panggilAntrian();
                    break;
                case 3:
                    antrian.tampilkanSemua();
                    break;
                case 4:
                    antrian.tampilkan2Terdepan();
                    break;
                case 5:
                    antrian.tampilkanPalingAkhir();
                    break;
                case 6:
                    System.out.println("Antrian " + (antrian.cekKosong() ? "KOSONG." : "tidak kosong."));
                    break;
                case 7:
                    System.out.println("Antrian " + (antrian.cekPenuh() ? "PENUH." : "belum penuh."));
                    break;
                case 8:
                    antrian.kosongkanAntrian();
                    break;
                case 9:
                    antrian.cetakJumlahAntrian();
                    break;
                case 10:
                    antrian.cetakJumlahSudahKRS();
                    break;
                case 11:
                    antrian.cetakJumlahBelumKRS();
                    break;
                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}