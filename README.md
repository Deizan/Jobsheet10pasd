2.1.3. Pertanyaan
1. Nilai -1 pada front dan rear digunakan sebagai penanda bahwa queue masih kosong dan belum ada elemen yang dimasukkan. Indeks -1 tidak valid pada array sehingga menjadi sentinel value yang mudah dideteksi. Sementara size diinisialisasi 0 karena size merepresentasikan jumlah elemen, bukan posisi indeks, sehingga wajar dimulai dari 0 (tidak ada elemen).
2. Kode ini merupakan implementasi circular queue. Ketika posisi rear sudah berada di indeks terakhir array (max-1), maka rear dikembalikan ke indeks 0 agar dapat menggunakan ruang kosong di awal array yang mungkin sudah dikosongkan oleh operasi Dequeue. Ini mencegah pemborosan memori.
3. Sama seperti pada Enqueue, kode ini adalah bagian dari mekanisme circular queue pada sisi front. Ketika front berada di indeks terakhir dan ada elemen berikutnya, front dikembalikan ke indeks 0 untuk mengambil elemen yang ada di awal array.
4. Karena pada implementasi circular queue, elemen pertama tidak selalu berada di indeks 0. Posisi elemen terdepan ditentukan oleh nilai front yang bisa berada di indeks mana saja dalam array. Jika dimulai dari i=0, maka elemen yang ditampilkan bisa salah urutan atau bukan elemen yang seharusnya ada dalam queue.
5. Ini adalah rumus circular traversal. Ketika i bertambah dan mencapai max-1 (batas array), operasi modulo (%) akan mengembalikan nilai ke 0, sehingga perulangan dapat berbalik ke awal array. Ini memungkinkan traversal queue secara melingkar sesuai dengan sifat circular queue.
6. if (IsFull()) {
    System.out.println("Queue sudah penuh");
}

7. Program dimodifikasi pada QueueMain.java dengan menambahkan pengecekan sebelum memanggil Enqueue dan Dequeue. Jika terdeteksi overflow atau underflow, program menampilkan pesan dan memanggil System.exit(0) untuk menghentikan eksekusi.
case 1:
    if (Q.IsFull()) {
        System.out.println("Queue penuh! Program dihentikan.");
        System.exit(0);  // Hentikan program
    }
    // ... input data
case 2:
    if (Q.IsEmpty()) {
        System.out.println("Queue kosong! Program dihentikan.");
        System.exit(0);  // Hentikan program
    }

