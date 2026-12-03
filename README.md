PROJECT UTS ALGORITMA PEMROGRAMAN

Analisis Hukum Ohm dan Perancangan Resistor Pembatas LED Berbasis Menu

- Nama: Verlita Zepanya Rouli Nababan
- NIM: 2609076052
- Kelas: Genap
- Program Studi: Teknik Elektro
- Mata Kuliah: Algoritma Pemrograman
- Universitas Mulawarman


LATAR BELAKANG:

Dalam bidang Teknik Elektro, Hukum Ohm adalah dasar untuk menghitung hubungan antara tegangan, arus, dan hambatan pada sebuah rangkaian. Salah satu penerapannya yang paling sering ditemui adalah pemasangan LED. LED hanya mampu menerima arus kecil, sekitar 20 mA. Jika LED dihubungkan langsung ke sumber tegangan tanpa hambatan, arus yang mengalir akan terlalu besar sehingga LED cepat panas dan rusak. Karena itu, LED harus dipasang bersama resistor pembatas yang nilainya dihitung terlebih dahulu.

Perhitungan ini jika dilakukan secara manual berulang kali memakan waktu dan mudah terjadi salah hitung, terutama pada konversi satuan dari mA ke A. Oleh karena itu diperlukan program sederhana yang dapat menghitung besaran Hukum Ohm sekaligus menentukan nilai resistor pembatas LED beserta kondisi arusnya. Program dibuat berbasis menu agar mudah digunakan dan dapat dipakai berulang kali tanpa harus dijalankan ulang.

RUMUSAN MASALAH
1. Bagaimana menghitung tegangan, arus, dan hambatan menggunakan Hukum Ohm melalui program?
2. Bagaimana menentukan nilai resistor pembatas yang tepat untuk sebuah LED berdasarkan tegangan sumber, tegangan kerja LED, dan arus LED?
3. Bagaimana program menentukan kondisi arus (rendah, sedang, tinggi) dan kondisi LED (redup, normal, terlalu terang)?
4. Bagaimana program menangani input yang tidak valid, seperti angka negatif, pembagian dengan nol, dan pilihan menu di luar opsi?

TUJUAN
1. Membuat program console berbahasa Java yang dapat menghitung tegangan (V), arus (I), dan hambatan (R) berdasarkan Hukum Ohm.
2. Membuat program yang dapat menghitung nilai resistor pembatas LED dan daya yang diserap resistor.
3. Menerapkan klasifikasi kondisi arus dan kondisi LED menggunakan percabangan.
4. Menerapkan validasi input dan pesan kesalahan agar program tetap berjalan dengan benar.
5. Menerapkan konsep algoritma, percabangan, dan perulangan melalui program menu yang dapat kembali ke menu utama setelah satu proses selesai.

ANALISIS KEBUTUHAN
a. PROSES PERHITUNGAN
1. Tegangan: V = I × R
2. Arus: I = V / R
3. Hambatan: R = V / I
4. Konversi arus LED: I = Iled / 1000 (mA menjadi A)
5. Resistor pembatas LED: R = (Vs − Vled) / I
6. Daya resistor: P = I × I × R
7. Klasifikasi arus Hukum Ohm: RENDAH jika I < 0,5 A, SEDANG jika 0,5 A ≤ I ≤ 2 A, TINGGI jika I > 2 A
8. Klasifikasi LED: REDUP jika Iled < 10 mA, NORMAL jika 10 mA ≤ Iled ≤ 20 mA, TERLALU TERANG jika Iled > 20 mA

b. KELUARAN
1. Nilai tegangan (V), arus (A), atau hambatan (Ohm) hasil perhitungan beserta satuannya
2. Kondisi arus: RENDAH, SEDANG, atau TINGGI
3. Nilai resistor pembatas LED (Ohm) dan daya resistor (Watt)
4. Kondisi LED: REDUP, NORMAL, atau TERLALU TERANG
5. Informasi program dan pesan kesalahan jika input tidak sesuai

c. Kondisi khusus dan validasi
1. Pilihan menu di luar 1 sampai 4: ditolak, tampil pesan error, lalu kembali ke menu.
2. Pilihan submenu di luar 1 sampai 3: ditolak dan tampil pesan error.
3. Input berupa huruf atau simbol: ditolak dan diminta mengulang.
4. Tegangan, arus, dan hambatan bernilai negatif: ditolak dan diminta mengulang.
5. Hambatan atau arus bernilai 0 pada rumus pembagian (I = V / R dan R = V / I): ditolak untuk mencegah pembagian dengan nol.
6. Tegangan sumber ≤ 0: ditolak.
7. Tegangan LED ≤ 0 atau ≥ tegangan sumber: ditolak, karena resistor tidak dapat dihitung.
8. Arus LED di luar rentang 1 sampai 30 mA: ditolak.

ALGORITMA:
1. Mulai.
2. Tetapkan konstanta: V_NOMINAL = 220, BATAS_ATAS = 231, BATAS_BAWAH = 198, MAKS_DATA = 20.
3. Tampilkan menu utama (1. Analisis data, 2. Cek satu tegangan, 3. Informasi program, 4. Keluar).
4. Baca pilihan pengguna.
5. Jika pilihan = 1:
   a. Baca jumlah data n. Selama n < 1 atau n > 20, tampilkan pesan error dan baca ulang.
   b. Ulangi untuk i = 1 sampai n: baca tegangan. Selama tegangan < 0, tampilkan error dan baca ulang.
   c. Set min = data pertama, max = data pertama, total = 0, jumlahDiAtas = 0, jumlahDiBawah = 0.
   d. Ulangi untuk setiap data:
      - Jika data < min, maka min = data.
      - Jika data > max, maka max = data.
      - total = total + data.
      - Jika data > BATAS_ATAS, maka jumlahDiAtas = jumlahDiAtas + 1. Jika tidak, jika data < BATAS_BAWAH, maka jumlahDiBawah = jumlahDiBawah + 1.
   e. Hitung rata-rata = total / n.
   f. Tampilkan min, max, rata-rata, jumlahDiAtas, jumlahDiBawah.
   g. Jika jumlahDiAtas = 0 dan jumlahDiBawah = 0, tampilkan status NORMAL. Jika tidak, tampilkan PERLU DIPERIKSA.
6. Jika pilihan = 2:
   a. Baca tegangan v. Selama v < 0, tampilkan error dan baca ulang.
   b. Hitung selisih = v - 220.
   c. Jika v < 198, kategori RENDAH. Jika tidak, jika v <= 231, kategori NORMAL. Jika tidak, kategori TINGGI.
7. Jika pilihan = 3, tampilkan informasi program dan batas tegangan.
8. Jika pilihan = 4, tampilkan pesan selesai.
9. Jika pilihan bukan 1 sampai 4, tampilkan pesan error.
10. Jika pilihan bukan 4, tekan Enter lalu kembali ke langkah 3.
11. Selesai.

FLOWCHART
<img width="1093" height="1376" alt="image" src="https://github.com/user-attachments/assets/16b6eefe-0fb0-4908-ba79-da2a12474577" />




















