public class AntrianKRS16 {
    private MahasiswaKRS16[] data;
    private int front;
    private int rear;
    private int size;
    private final int MAX_ANTRIAN = 10;  // kapasitas antrian maksimal
    private final int MAX_PER_DPA = 30;  // batas maksimal yang ditangani per DPA
    private int sudahKRS;               // jumlah yang telah selesai proses KRS

    public AntrianKRS16() {
        data = new MahasiswaKRS16[MAX_ANTRIAN];
        front = 0;
        rear = -1;
        size = 0;
        sudahKRS = 0;
    }

    // Cek antrian kosong
    public boolean cekKosong() {
        return size == 0;
    }

    // Cek antrian penuh
    public boolean cekPenuh() {
        return size == MAX_ANTRIAN;
    }

    // Menambahkan antrian
    public void tambahAntrian(MahasiswaKRS16 mhs) {
        if (cekPenuh()) {
            System.out.println("[!] Antrian penuh (maks " + MAX_ANTRIAN + "). Tidak dapat menambah mahasiswa.");
            return;
        }
        rear = (rear + 1) % MAX_ANTRIAN;
        data[rear] = mhs;
        size++;
        System.out.println("[✓] " + mhs.nama + " berhasil masuk ke antrian. (Posisi: " + size + ")");
    }

    // Memanggil antrian untuk proses KRS — setiap 1x panggilan terdiri dari 2 mahasiswa
    public void panggilAntrian() {
        if (cekKosong()) {
            System.out.println("[!] Antrian kosong, tidak ada mahasiswa yang dapat dipanggil.");
            return;
        }
        System.out.println("--- Memanggil antrian untuk proses KRS ---");
        int dipanggil = 0;
        while (dipanggil < 2 && !cekKosong()) {
            if (sudahKRS >= MAX_PER_DPA) {
                System.out.println("[!] DPA sudah menangani " + MAX_PER_DPA + " mahasiswa. Sesi selesai.");
                return;
            }
            MahasiswaKRS16 mhs = data[front];
            front = (front + 1) % MAX_ANTRIAN;
            size--;
            sudahKRS++;
            dipanggil++;
            System.out.print("[" + sudahKRS + "] Melayani: ");
            mhs.tampilkanData();
        }
    }

    // Menampilkan semua antrian
    public void tampilkanSemua() {
        if (cekKosong()) {
            System.out.println("[!] Antrian kosong.");
            return;
        }
        System.out.println("=== Daftar Semua Antrian KRS ===");
        System.out.println("No. | NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % MAX_ANTRIAN;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }

    // Menampilkan 2 antrian terdepan
    public void tampilkan2Terdepan() {
        if (cekKosong()) {
            System.out.println("[!] Antrian kosong.");
            return;
        }
        System.out.println("=== 2 Antrian Terdepan ===");
        int tampil = Math.min(2, size);
        for (int i = 0; i < tampil; i++) {
            int index = (front + i) % MAX_ANTRIAN;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }

    // Menampilkan antrian paling akhir
    public void tampilkanPalingAkhir() {
        if (cekKosong()) {
            System.out.println("[!] Antrian kosong.");
        } else {
            System.out.print("Antrian paling akhir: ");
            data[rear].tampilkanData();
        }
    }

    // Mengosongkan antrian
    public void kosongkanAntrian() {
        if (cekKosong()) {
            System.out.println("[!] Antrian sudah kosong.");
        } else {
            front = 0;
            rear = -1;
            size = 0;
            System.out.println("[✓] Antrian berhasil dikosongkan.");
        }
    }

    // Cetak jumlah antrian
    public void cetakJumlahAntrian() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }

    // Cetak jumlah yang sudah melakukan proses KRS
    public void cetakJumlahSudahKRS() {
        System.out.println("Jumlah mahasiswa yang sudah KRS: " + sudahKRS + " / " + MAX_PER_DPA);
    }

    // Cetak jumlah yang belum melakukan proses KRS (antrian + sisa kuota DPA)
    public void cetakJumlahBelumKRS() {
        int belum = MAX_PER_DPA - sudahKRS;
        System.out.println("Jumlah mahasiswa yang belum KRS: " + belum + " (dari kuota DPA " + MAX_PER_DPA + ")");
        System.out.println("Mahasiswa dalam antrian saat ini: " + size);
    }
}