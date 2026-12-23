# pbo2-2410010128
Repository ini berisi tugas Praktikum Pemrograman Berbasis Objek 2.
# Praktikum 1 - PBO 2
## Hasil Eksekusi Program

### 1. Program HaloPBO2
![Hasil HaloPBO2](Screenshot-p01/HaloPBO2.jpeg)

### 2. Program KartuMahasiswa
![Hasil KartuMahasiswa](Screenshot-p01/KartuMahasiswa.jpeg)

## Riwayat Commit Git
![Git Log](Screenshot-p01/git%20log%20--oneline.jpeg)


# Praktikum 2 - PBO 2
### 1. Hasil Run Program Skripsi
![Hasil Skripsi](Screenshot-p02/Screenshot-p02.jpeg)

### 2. Jawaban Singkat Eksperimen
Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan kode seperti semula.

## 1.Tambahkan baris Koleksi x = new Koleksi("X01", "Uji", 2026); di method main. Apa pesan error dari kompiler dan mengapa?
(Terdapat juga peringatan/warning tambahan: Variable x is never read karena variabel x tersebut belum digunakan di mana pun). Kenapa itu bisa terjadi karena di baris kode 71, Anda mencoba membuat objek langsung dari kelas Koleksi menggunakan kata kunci new:

## 2.Pada kelas Buku, ubah nama method hitungDenda menjadi hitungdenda. Apa yang terjadi jika anotasi @Override ada, dan jika dihapus?
Jika ada @Override: Akan error. Java bingung karena di kelas induk namanya pakai 'D' besar (hitungDenda), jadi tidak ada method yang cocok untuk ditimpa.
Jika @Override dihapus: Tetap error. Kelas Buku itu wajib mewarisi dan membuat ulang method hitungDenda (D besar). Kalau pakai 'd' kecil, Java menganggap Anda membuat method baru dan mengabaikan tugas wajibnya.

## 3.Tambahkan new Buku("B009", "", 2020, "Anonim"). Apa yang terjadi saat program dijalankan?
Yang terjadi: Program kemungkinan besar akan error atau berhenti mendadak (crash) saat dijalankan.
Alasannya: Ada aturan di dalam kode yang melarang judul buku dikosongkan. Karena datanya tidak valid, program menolak membuat buku tersebut.

## 4.Ubah private StatusKoleksi status menjadi public, lalu ubah status B002 langsung dari main menjadi TERSEDIA saat masih dipinjam. Aturan apa yang dilanggar?
Aturan yang dilanggar: Enkapsulasi (aturan pelindungan data agar tidak bisa diubah sembarangan dari luar).
Alasannya: Bikin data kacau. Kalau diubah paksa, sistem akan mengira buku itu "Tersedia" dan bisa dipinjam orang lain lagi, padahal fisiknya masih dibawa oleh si peminjam pertama. Perubahan status harus lewat jalur resmi (method pinjam atau kembalikan).


# Praktikum 3 - PBO 2
### 1. Form Tiket Travel Tema Terang
![Hasil Tema Terang](Screenshot-p03/Tema_Terang.png)

### 2. Form Tiket Travel Tema Gelap
![Hasil Tema Gelap](Screenshot-p03/Tema_Gelap.png)

### 3. Tab Design Tiket Travel
![Hasil Design](Screenshot-p03/Tab_Design.png)

### 4. Jawaban Refleksi
## 1.Apa perbedaan top-level container, intermediate container, dan atomic component? Berikan masing-masing satu contoh.
Top-level container adalah jendela utama yang menjadi tempat menampilkan aplikasi. Contohnya JFrame.
Intermediate container adalah wadah yang digunakan untuk mengelompokkan komponen lain. Contohnya JPanel.
Atomic component adalah komponen yang langsung digunakan untuk berinteraksi dengan pengguna. Contohnya JButton.
## 2.Mengapa kedua JRadioButton perlu diberi properti buttonGroup yang sama?
Karena JRadioButton digunakan untuk memilih satu pilihan saja dari beberapa pilihan. Dengan memberikan buttonGroup yang sama, ketika satu pilihan dipilih, pilihan lainnya otomatis tidak terpilih. 
## 3.Kapan Anda memilih JComboBox dibandingkan JRadioButton?
Saya akan memilih JComboBox ketika pilihan yang tersedia cukup banyak, sehingga lebih menghemat tempat pada form. Sedangkan JRadioButton lebih cocok jika pilihannya sedikit dan ingin semua pilihan langsung terlihat.
## 4.Mengapa kode di dalam initComponents() tidak boleh diedit langsung, dan di mana kode tambahan seharusnya ditulis?
Karena initComponents() dibuat secara otomatis oleh NetBeans dari pengaturan pada tab Design. Kode tersebut dapat dibuat ulang atau berubah ketika form diedit, sehingga tidak boleh diubah langsung. Kode tambahan seharusnya ditulis di luar blok initComponents(), misalnya di konstruktor setelah initComponents(), pada event handler, atau pada method bantu.
## 5.Mengapa FlatLightLaf.setup() harus dipanggil sebelum form dibuat? 
Karena FlatLightLaf.setup() digunakan untuk mengaktifkan tema tampilan FlatLaf. Perintah ini dipanggil terlebih dahulu sebelum membuat form, agar form yang dibuat langsung menggunakan tampilan FlatLaf. 

# Praktikum 4 - PBO 2
### Jawaban pertanyaan refleksi pada bagian G
### 1. Mengapa Null Layout dan Absolute Layout sebaiknya dihindari?

Karena posisi komponen diatur secara manual, sehingga tampilan bisa berantakan ketika ukuran jendela berubah atau dibuka di layar yang berbeda. Lebih baik menggunakan layout manager agar komponen tersusun lebih rapi dan mudah menyesuaikan ukuran jendela.

### 2. Jelaskan perbedaan perilaku FlowLayout dan GridLayout saat jendela dilebarkan.

FlowLayout menyusun komponen secara berurutan dari kiri ke kanan. Kalau jendela diperkecil, komponen bisa pindah ke baris berikutnya. Sedangkan GridLayout membagi komponen ke dalam baris dan kolom dengan ukuran sel yang sama. Saat jendela dilebarkan, ukuran sel ikut menyesuaikan.

### 3. Apa fungsi Weight X dan Fill pada constraint GridBagLayout?

Weight X mengatur pembagian ruang tambahan secara horizontal untuk komponen. Kalau nilainya lebih besar, komponen mendapat bagian ruang yang lebih banyak. Fill mengatur apakah komponen akan memenuhi ruang yang tersedia. Contohnya, Fill Horizontal membuat komponen melebar mengikuti ruang yang ada.

### 4. Mengapa formPanel dibungkus isiPanel dan diletakkan di North?

Agar susunan form lebih teratur dan mudah diatur. Dengan isiPanel sebagai pembungkus, formPanel bisa ditempatkan di bagian atas menggunakan BorderLayout.NORTH, sehingga bagian form tidak memenuhi seluruh area dan masih ada ruang untuk bagian lain.

### 5. Sebutkan dua prinsip desain yang Anda terapkan pada Form Anggota Perpustakaan dan tunjukkan buktinya.

**a. Pengelompokan komponen**

Komponen yang berhubungan diletakkan berdekatan. Contohnya, NPM, nama lengkap, dan program studi dikelompokkan pada bagian Data Anggota, sedangkan email, nomor HP, dan alamat berada pada bagian Kontak.
# Bukti a
![Hasil Bukti](Screenshot-p04/Bukti_a.png)


**b. Konsistensi dan kerapian**

Komponen disusun menggunakan layout manager agar lebih teratur. Contohnya, pilihan Mahasiswa, Dosen, dan Umum disusun berdekatan, sedangkan tombol Batal dan Daftar ditempatkan di bagian bawah sebelah kanan.
# Bukti b
![Hasil Bukti](Screenshot-p04/Bukti_b.png)

# 1. Foto Sketsa
![Hasil Sketsa](Screenshot-p04/Sketsa.png)

# 2. Tabel Rancangan
### Tahap 2: Tabel Rancangan

| Bagian | Panel | Layout |
|---|---|---|
| Jendela | JFrame | BorderLayout |
| Header | headerPanel | BoxLayout (Y_AXIS) |
| Isi form | isiPanel | BorderLayout |
| Data anggota | formPanel | GridBagLayout |
| Pilihan jenis anggota | jenisAnggotaPanel | FlowLayout (LEFT) |
| Tombol | tombolPanel | FlowLayout (RIGHT) |

# Hasil Form Anggota Perpustakaan
## 3. Form Ukuran Awal
![Hasil Awal](Screenshot-p04/Ukuran_awal.png)

## 4. Form Ukuran Lebar
![Hasil Lebar](Screenshot-p04/Ukuran_lebar.png)

## 5. Tab Design FormAnggotaPerpustakaan
![Hasil Design](Screenshot-p04/Tab_Design_Anggota.png)

## Jawaban Eksperimen Praktikum 2
### Eksperimen:
### 1.Pada flowPanel, ubah Alignment layout menjadi Center, lalu kecilkan jendela. Apa yang berubah? 
(Ketika diubah tombol yang ada di dalam flowPanel jadi rata tengah dan ketika jendelanya diperkecil tombol yang tidak muat akan berpindah ke baris berikutnya tetapi tetap di posisi rata tengah.)
### Baris mana di initComponents() yang ikut berubah? 
(Yang berubah dalam initComponents() itu pengaturan alignment pada flowPanel yang awalnya FlowLayout.LEFT menjadi FlowLayout.CENTER)
### 2.Pada gridPanel, ubah Rows menjadi 0 dan Columns menjadi 2. Berapa baris yang terbentuk dan mengapa?
(Terbentuk jadi 5 baris dan 2 kolom, itu terjadi karena rows nya diganti menjadi 0 dan coloums nya jadi 2, sehingga barisnya otomatis berdasarkan komponen atau tombol yang ada, di dalam gridpanel ada 9 tombol, sehingga terbentuk lah 2 kolom dan 5 baris.)
### 3.Pada boxPanel, isi properti maximumSize keempat tombol dengan lebar 32767 dan tinggi sama dengan tinggi tombol. Bagaimana lebar tombol berubah? Tambahkan juga Vertical Strut dari kategori Swing Fillers di antara tombol.
(Setelah properti Maximum Size keempat tombol diatur dengan lebar 32767 dan tinggi sesuai tinggi tombol, lebar tombol dapat menyesuaikan ruang horizontal yang tersedia. Akibatnya, tombol terlihat lebih lebar dan memenuhi area panel. Penambahan Vertical Strut berfungsi memberikan jarak vertikal di antara tombol agar tampilannya lebih rapi dan tidak terlalu berdekatan.)

## Jawaban Eksperimen Praktikum 4
### Eksperimen:
### 1.Ubah Weight X pada namaField menjadi 0.0, lalu lebarkan jendela. Apa yang terjadi pada isian?
(Jika Weight X pada namaField diubah menjadi 0.0, lalu jendela dilebarkan, isian nama tidak ikut melebar untuk mengambil ruang tambahan. Lebar isian cenderung tetap, sedangkan ruang kosong di sebelahnya bertambah.)
### 2.Ubah Direction formPanel di dalam isiPanel dari North menjadi Center, lalu tinggikan jendela. Apa perbedaannya?
(Jika Direction formPanel di dalam isiPanel diubah dari North menjadi Center, form berpindah dari bagian atas ke bagian tengah secara vertikal. Saat jendela ditinggikan, form tetap berada di tengah, bukan menempel di atas.)
### 3.Hapus baris setMinimumSize(getSize()) di konstruktor, lalu kecilkan jendela sekecil mungkin. Bagian mana yang rusak lebih dulu?
(Jika baris setMinimumSize(getSize()) dihapus, jendela bisa diperkecil lebih jauh dari ukuran awal. Bagian yang kemungkinan rusak lebih dulu adalah susunan form: label dan kolom isian menjadi terlalu sempit, lalu komponen bisa saling berdekatan atau terpotong.)

## Jawaban Tahap 4 Saling Menilai
## Dinilai oleh Naura Aulia Jahirah

### CHECKLIST PEMERIKSAAN FORM ANGGOTA PERPUSTAKAAN

| No | Pemeriksaan | Ya atau Belum |
| :---: | :--- | :---: |
| 1 | Label singkat, jelas, dan sejajar | Ya |
| 2 | Isian dikelompokkan dengan judul bagian | Ya |
| 3 | Placeholder dipakai untuk isian yang punya format | Ya |
| 4 | Komponen sesuai jenis data | Ya |
| 5 | Tombol utama menonjol dan berada di kanan bawah | Ya |
| 6 | Jarak antar komponen konsisten | Ya |
| 7 | Form tetap rapi saat jendela dilebarkan dan ditinggikan | Ya |
| 8 | Menggunakan JFrame Form dan layout manager, bukan Null atau Absolute Layout | Ya |

### Deklarasi penggunaan AI:Saya menggunakan ChatGpt untuk membantu saya merapikan dan mengatur tampilan form, juga membantu commit ke github.

# Praktikum 5 - PBO 2
## 1. Tabel Pengamatan Praktikum 2
| No. | Tindakan | Event yang Tercatat |
|---|---|---|
| 1 | Arahkan kursor ke tombol, lalu jauhkan. | MouseEvent kursor masuk ke tombol, MouseEvent kursor keluar dari tombol. |
| 2 | Klik tombol "Klik saya". | ActionEvent tombol diklik. |
| 3 | Centang lalu hapus centang "Aktifkan fitur". | ItemEvent kotak dicentang, ItemEvent centang dihapus. |
| 4 | Ganti pilihan dari Pagi menjadi Malam. | ItemEvent memilih Malam. |
| 5 | Klik isian, lalu ketik kata "abc". | FocusEvent isian mendapat fokus, KeyEvent mengetik huruf a, KeyEvent mengetik huruf b, KeyEvent mengetik huruf c. |
| 6 | Klik tombol setelah mengetik di isian. | FocusEvent isian kehilangan fokus. |

## Jawaban Eksperimen Praktikum 3
### Eksperimen:
### 1. Hapus pemeriksaan if (evt.getStateChange() == ItemEvent.SELECTED) dan tambahkan System.out.println("item berubah"); di dalam event handler. Berapa kali pesan tercetak setiap pilihan diganti?
(Pesan tercetak 2 kali setiap pilihan di combo box diganti. Ini karena itemStateChanged dipanggil dua kali: sekali untuk pilihan lama yang berubah jadi DESELECTED, dan sekali lagi untuk pilihan baru yang jadi SELECTED. Makanya di kode asli ada if (evt.getStateChange() == ItemEvent.SELECTED) supaya aksinya cuma jalan sekali.)

### 2. Di jendela Properties bagian Events, kosongkan event keyReleased pada celsiusField, lalu buat event keyPressed yang memanggil konversi(). Mengapa hasil yang tampil terlambat satu karakter?
(Hasilnya terlambat satu karakter karena keyPressed dipicu saat tombol baru ditekan, padahal saat itu karakternya belum masuk ke isian. Jadi getText() di konversi() masih membaca isi yang lama.)

### 3. Hapus blok try dan catch di method konversi, lalu ketik huruf pada isian. Apa yang muncul di jendela Output?
(Karena Double.parseDouble("abc") gagal, program melempar NumberFormatException dan pesan error (stack trace) muncul di jendela Output, misalnya: Exception in thread "AWT-EventQueue-0" java.lang.NumberFormatException: For input string: "abc"
Selain itu, label hasil nggak diperbarui dan nggak ada pesan “Masukkan angka yang valid” untuk pengguna. Aplikasinya biasanya tetap jalan, tapi tampilannya jadi nggak informatif. Ini menunjukkan fungsi try-catch buat validasi input dan memberi umpan balik yang jelas ke pengguna.)

## Jawaban Eksperimen Praktikum 4
### Eksperimen:
### 1. Buat event actionPerformed untuk kaliButton melalui Events tanpa menghapus lambda di konstruktor, lalu tambahkan System.out.println("kali"); di kedua tempat. Berapa kali pesan tercetak? Mengapa satu tombol sebaiknya hanya memakai satu cara?
(Pesan tercetak 2 kali setiap tombol diklik, karena ada dua listener yang terdaftar di tombol yang sama: satu dari initComponents() (hasil GUI Builder) dan satu dari lambda di konstruktor. Keduanya sama-sama dipanggil. Kalau nggak cuma println, perhitungannya juga ikut jalan dua kali. Itu sebabnya satu tombol sebaiknya cuma pakai satu cara: biar aksinya nggak dobel, kodenya nggak membingungkan, dan gampang dicari kalau ada bug.)

### 2. Tambahkan tombol % untuk sisa bagi (modulus). Apa saja yang diubah di tab Design dan di tab Source?
(Yang diubah di tab Design:
a. Ubah operatorPanel dari Grid 1 baris 4 kolom menjadi 5 kolom.
b. Tambah Button baru di operatorPanel (misalnya modButton) dengan teks %.
c. Buat event actionPerformed untuk tombol itu lewat Events.
Yang diubah di tab Source:
a. Di event handler modButtonActionPerformed, isi dengan hitung('%');.
b. Di method hitung, tambahkan case '%' -> a % b; di dalam switch.
c. Sebaiknya perluas pemeriksaan pembagian nol, jadi if ((operator == '/' || operator == '%') && b == 0), karena modulus dengan nol juga bermasalah.)

### 3. Tekan tombol Hapus. Mengapa kursor langsung berada di isian pertama?
(Karena di akhir method hapus ada baris angka1Field.requestFocusInWindow();. Baris ini meminta fokus keyboard dipindahkan ke angka1Field, jadi pengguna bisa langsung ngetik angka baru tanpa klik isian dulu. Tanpa baris itu, fokus tetap ada di tombol Hapus.)

## 2. Peta Event pada FormAnggotaPerpustakaan

| No. | Komponen | Menu Events | Aksi |
|---|---|---|---|
| 1 | Kotak centang setuju | Item: `itemStateChanged` | Tombol Daftar hanya aktif jika kotak centang dicentang. |
| 2 | Tombol Batal | Action: `actionPerformed` | Mengosongkan semua isian dan mengembalikan fokus ke NPM. |
| 3 | Tombol Daftar | Action: `actionPerformed` | Menampilkan ringkasan data menggunakan `JOptionPane`. |
| 4 | Isian NPM | Key: `keyReleased` | Label kecil menampilkan jumlah digit, misalnya "8 dari 10 digit". |
| 5 | Form (JFrame di Navigator) | Window: `windowClosing` | Meminta konfirmasi sebelum aplikasi ditutup. |

## 3. Event untuk tombol daftar
![Hasil Events](Events_daftar.png)

## 4. Layar Dialog Ringkasan
![Hasil Ringkasan](dialog_ringkasan.png)

## 5. Layar Dialog Konfirmasi Keluar
![Hasil Keluar](dialog_konfirmasi.png)

# Praktikum 6 - PBO 2
## 1. Lembar Peer Review
## Lembar Evaluasi Heuristik Form Anggota Perpustakaan

| No. | Heuristik | Temuan | Skor 0-4 | Saran |
|---|---|---|---|---|
| 1 | Visibilitas Status Sistem | Saat tombol "Daftar" diklik, muncul dialog "Pendaftaran berhasil" sehingga pengguna tahu data masuk. Namun, Email dan Nomor HP tidak tercetak di ringkasan data. | 1 | Tambahkan Email dan Nomor HP ke ringkasan sukses agar pengguna bisa mengecek ulang data. |
| 2 | Kesesuaian dengan Dunia Nyata | Judul di bagian atas jendela form masih kosong sehingga pengguna tidak langsung mengetahui aplikasi yang sedang dibuka. | 1 | Beri judul jendela yang jelas, misalnya "Pendaftaran Anggota Perpustakaan". |
| 3 | Kendali dan Kebebasan Pengguna | Setelah memilih "No" pada dialog konfirmasi Batal, fokus kursor tidak otomatis kembali ke kolom isian. | 2 | Kembalikan fokus kursor ke kolom terakhir menggunakan `requestFocusInWindow()`. |
| 4 | Konsistensi dan Standar | Ikon pada dialog konfirmasi berbeda meskipun judulnya sama. Penulisan label "Program Studi" juga berbeda antara form dan ringkasan sukses. | 1 | Samakan ikon dialog sejenis dan konsistenkan penulisan label. |
| 5 | Pencegahan Kesalahan | Terdapat pilihan kosong pada ComboBox Program Studi, tetapi form tetap bisa diproses meskipun program studi belum diisi. | 3 | Hapus pilihan kosong dan tambahkan validasi agar data tidak bisa diproses jika program studi belum dipilih. |
| 6 | Mengenali, Bukan Mengingat | Petunjuk format seperti "NPM harus berisi 10 digit angka" baru muncul setelah pengguna melakukan kesalahan. | 1 | Tambahkan petunjuk format sejak awal melalui placeholder atau teks di bawah kolom. |
| 7 | Fleksibilitas dan Efisiensi Penggunaan | Navigasi menggunakan Tab dan tombol Enter untuk mengirim data sudah berfungsi dengan baik. | 0 | Pertahankan fungsi navigasi keyboard yang sudah nyaman digunakan. |
| 8 | Desain Estetis dan Minimalis | Tampilan form sudah bersih, tetapi jarak label "Nama Lengkap" terlalu dekat dengan kotak input, teks subjudul terlalu pucat, dan terdapat sisa tanda petik di pojok kiri bawah. | 2 | Perbaiki jarak antarkomponen, gelapkan warna subjudul, dan hapus karakter yang tidak diperlukan. |
| 9 | Membantu Memperbaiki Kesalahan | Label penampung pesan error di pojok kiri bawah masih menampilkan tanda petik ganda sehingga terlihat seperti karakter sisa. | 1 | Kosongkan teks pada label tersebut atau hapus karakter yang tidak diperlukan. |
| 10 | Bantuan dan Dokumentasi | Form menyediakan checkbox "Setuju dengan tata tertib perpustakaan" sebagai panduan bagi pengguna sebelum mendaftar. | 0 | Pertahankan checkbox ketentuan tata tertib yang sudah berfungsi dengan baik. |

**Kesimpulan:** Beberapa aspek form sudah berjalan dengan baik, tetapi masih ada kekurangan yang perlu diperbaiki. Prioritas utama adalah pencegahan kesalahan dengan skor 3.

**Nama peninjau:** Novia Fitri

**Nama pemilik form:** Nuriatun Syalma

### Hasil Peer Review dan Perbaikan

| No. | Temuan | Perbaikan | Commit |
|---|---|---|---|
| 1 | Email dan nomor HP belum muncul pada ringkasan pendaftaran. | Menambahkan email dan nomor HP ke ringkasan pendaftaran. | Menyelesaikan P06-Validasi Input |
| 2 | Judul form belum ditampilkan. | Mengatur judul menjadi “Pendaftaran Anggota Perpustakaan”. | Menyelesaikan P06-Validasi Input |
| 3 | Fokus tidak kembali ke kolom sebelumnya ketika pembatalan tidak jadi. | Mengembalikan fokus ke kolom terakhir yang aktif. | Menyelesaikan P06-Validasi Input |
| 4 | Ikon dialog dan penulisan Program Studi belum konsisten. | Menyamakan tampilan dialog dan penulisan Program Studi. | Menyelesaikan P06-Validasi Input |
| 5 | Terdapat pilihan Program Studi kosong. | Menghapus pilihan kosong dan mempertahankan validasi. | Menyelesaikan P06-Validasi Input |
| 6 | Format NPM belum dijelaskan sejak awal. | Menambahkan petunjuk bahwa NPM terdiri dari 10 digit. | Menyelesaikan P06-Validasi Input |
| 7 | Jarak label, warna subtitle, dan karakter tambahan perlu diperbaiki. | Merapikan jarak komponen, memperjelas subtitle, dan menghapus karakter tambahan. | Menyelesaikan P06-Validasi Input |
| 8 | Label pesan kesalahan menampilkan karakter yang tidak diperlukan. | Menghapus teks awal yang tidak diperlukan pada label pesan kesalahan. | Menyelesaikan P06-Validasi Input|

### Kesimpulan

Berdasarkan hasil peer review, beberapa bagian form perlu diperbaiki agar tampilan lebih rapi, informasi lebih lengkap, dan penggunaan form lebih mudah. Fitur yang sudah berjalan dengan baik tetap dipertahankan.

## 2. Tampilan Layar dengan Pesan Kesalahan
![Hasil_Pesan_Kesalahan l](Screenshot-p06/Form_Kesalahan.png)

## 3. Tampilan Jendela Navigator
![Hasil Navigator](Screenshot-p06/Menu_Navigator.png)

### Eksperimen: 
### 1. Ketik huruf pada isian NPM. Apa yang terjadi dan baris mana di npmFieldKeyTyped yang menyebabkannya?
(Saat mengetik huruf pada isian NPM, huruf tidak muncul dan isian tetap kosong. Penyebabnya adalah baris if (!Character.isDigit(evt.getKeyChar()) || penuh) { evt.consume(); } pada npmFieldKeyTyped. Huruf bukan digit, sehingga kondisinya benar dan evt.consume() membatalkan karakter sebelum masuk ke isian. Ini penerapan heuristik pencegahan kesalahan.)
### 2. Isi email dengan siti@, lalu tekan Tab. Kapan pesan kesalahan muncul? 
(Pesan kesalahan muncul saat tombol Tab ditekan, yaitu ketika fokus meninggalkan isian email, bukan saat mengetik. Hal ini karena pemeriksaan dilakukan oleh event emailFieldFocusLost yang memanggil periksaEmail(). Isian diberi garis merah dan muncul pesan “Format email belum benar, contoh: nama@contoh.com” di bawahnya.)
### 3. Klik isian Nama tanpa mengetik, lalu tekan Tab. Mengapa tidak ada pesan kesalahan?
(Tidak ada pesan kesalahan karena namaFieldFocusLost hanya memanggil periksaNama() jika isian tidak kosong (!namaField.getText().isBlank()). Isian yang hanya dilewati tidak langsung dianggap salah agar pengguna tidak merasa ditegur sebelum sempat mengisi. Isian kosong baru diperiksa saat tombol Daftar diklik.)
### 4. Centang persetujuan, lalu klik Daftar dengan form kosong. Isian mana yang mendapat fokus?
(Fokus pindah ke isian NPM. Method daftar() memeriksa semua isian sekaligus dan menyimpan yang salah ke daftar salah berurutan (NPM, Nama, Program studi, Email, Nomor HP). Baris salah.get(0).requestFocusInWindow() memindahkan fokus ke kesalahan pertama, yaitu NPM. Semua isian bertanda merah dan muncul ringkasan “5 isian perlu diperbaiki” di bagian bawah form.)
### 5. Tekan tombol Alt bersama huruf N. Isian mana yang mendapat fokus, dan properti apa yang mengaturnya?
(Fokus pindah ke isian Nama lengkap (namaField). Yang mengaturnya adalah properti displayedMnemonic bernilai N pada namaLabel (menentukan huruf pintasan yang bergaris bawah) dan properti labelFor yang menunjuk ke namaField (menentukan komponen yang menerima fokus).)
### 6. Isi beberapa isian, lalu klik Batal dan pilih No. Apakah data tetap ada?
(Data tetap ada. Method batal() menampilkan dialog konfirmasi “Data yang sudah diisi akan dihapus. Lanjutkan?” karena adaIsian() bernilai benar. Saat memilih No, jawab bukan YES_OPTION sehingga method berhenti lewat return dan kosongkan() tidak dijalankan. Ini penerapan heuristik kendali dan kebebasan pengguna.)

### Deklarasi penggunaan AI:Saya menggunakan Claude AI untuk membantu mengerjakan langkah praktikum yang kurang saya pahami,dan juga ChtGpt membantu saya menjelaskan jawaban ekperimen dan perbaikan dari hasil temuan teman saya terhadap proyek yang saya buat.


# Praktikum 7 - PBO 2
## Jawaban Eksperimen praktikum 5 pada p07-tabel-dan-menu

## 1. Di KontakTableModel, jadikan baris fireTableRowsInserted(baris, baris); sebagai komentar, lalu tambah kontak baru. Apakah tabel langsung berubah?
(Setelah baris fireTableRowsInserted(baris, baris); dijadikan komentar, kontak baru yang disimpan lewat dialog tidak langsung muncul di tabel. Data sebenarnya sudah masuk ke List daftar, tetapi tabel tidak diberi tahu bahwa ada baris baru sehingga tidak menggambar ulang. Tabel baru menampilkan data tersebut setelah tampilannya dipicu ulang, misalnya saat kata di kolom cari diubah, judul kolom diklik untuk mengurutkan, atau jendela diubah ukurannya. Label status juga bisa menunjukkan jumlah yang tidak sama dengan isi tabel. Ini membuktikan bahwa JTable tidak menyimpan data dan hanya menggambar ulang ketika model memanggil method fireTable....)

## 2. Di method barisTerpilih, ganti isinya menjadi return kontakTable.getSelectedRow();. Cari kata "ah", pilih Ahmad Fauzi, lalu klik Hapus dan pilih No. Nama siapa yang muncul di dialog konfirmasi?
(Setelah barisTerpilih() diganti menjadi return kontakTable.getSelectedRow();, pencarian “ah” menampilkan tiga baris: Siti Rahmah (baris tampilan 0), Ahmad Fauzi (baris tampilan 1), dan Nur Aisyah (baris tampilan 2). Saat Ahmad Fauzi dipilih lalu tombol Hapus diklik, dialog konfirmasi menampilkan nama Budi Santoso, bukan Ahmad Fauzi. Penyebabnya, nomor baris tampilan 1 dipakai langsung sebagai nomor baris model, padahal baris model nomor 1 adalah Budi Santoso (urutan model: Siti Rahmah 0, Budi Santoso 1, Ahmad Fauzi 2, Nur Aisyah 3, Rizky Pratama 4). Karena dipilih No, tidak ada data yang terhapus, tetapi jika dipilih Yes, kontak yang salah akan terhapus. Karena itu nomor baris tampilan harus diubah dengan convertRowIndexToModel.)

## 3. Di konstruktor DialogKontak, ubah super(pemilik, judul, true) menjadi false. Saat dialog terbuka, coba klik jendela utama. Apa yang terjadi pada kontak yang ditambahkan?
(Setelah super(pemilik, judul, true) diubah menjadi false, dialog tidak lagi modal. Jendela utama tetap bisa diklik saat dialog terbuka. Selain itu, setVisible(true) tidak lagi menunggu dialog ditutup, sehingga tampilkan() langsung mengembalikan hasil yang masih null. Akibatnya kontak yang diisi di dialog tidak pernah ditambahkan ke tabel, karena kondisi baru != null bernilai salah. Dialog dibuat modal agar hasil isian dapat langsung dibaca pada baris berikutnya setelah dialog ditutup.)

## 4. Tekan Ctrl+N, Ctrl+E, dan Ctrl+D. Mengapa Ctrl+E dan Ctrl+D tidak bekerja saat tidak ada baris yang dipilih?
(Ctrl+N (Tambah) selalu bekerja dan membuka dialog Tambah Kontak. Ctrl+E (Ubah) dan Ctrl+D (Hapus) tidak bekerja saat tidak ada baris yang dipilih, karena method perbaruiTombol() menonaktifkan ubahItem dan hapusItem (setEnabled(false)) ketika getSelectedRow() bernilai kurang dari 0. Item menu yang nonaktif tidak merespons pintasan keyboard-nya. Setelah satu baris dipilih, kedua item menjadi aktif dan Ctrl+E serta Ctrl+D berfungsi.)

## 5. Di tab Design, ubah accelerator hapusItem menjadi tombol Delete tanpa Ctrl. Baris apa yang berubah di initComponents()?
(Setelah accelerator hapusItem diubah menjadi tombol Delete tanpa Ctrl, baris hapusItem.setAccelerator(...) di initComponents() berubah. Sebelumnya berisi javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK). Sesudahnya menjadi javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0). Jadi VK_D berganti menjadi VK_DELETE, dan CTRL_DOWN_MASK berganti menjadi 0 karena tidak ada tombol pengubah.)

## 6. Ubah deklarasi atribut menjadi private KontakTableModel model; lalu isi model = new KontakTableModel(); setelah initComponents(). Jalankan. Pesan error apa yang muncul dan mengapa?
(Setelah deklarasi diubah menjadi private KontakTableModel model; dan model = new KontakTableModel(); ditulis setelah initComponents(), program gagal dijalankan dengan NullPointerException. Penyebabnya, initComponents() dipanggil lebih dulu dan menjalankan kontakTable.setModel(model); saat model masih null. Pembuatan sorter (new TableRowSorter<>(model)) yang memakai model sebelum diisi juga bermasalah. Karena itu atribut model harus sudah dibuat saat dideklarasikan, sebelum initComponents() dipanggil.)

## Tautan Vidio demo mini proyek
https://drive.google.com/file/d/1nv9l0QB5uoGixfrOkUG1Z7o2_eKIDt1Z/view?usp=sharing

## Deklarasi Penggunaan AI : saya menggunakan Claude untuk membantu mengerjakan mini proyek, dan chtpgt untuk membantu mengerjakan eksperimen.

# Praktikum 10 - PBO 2
# Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan kode seperti semula.
1. Di AplikasiBuku, ganti BukuDaoMemori.denganContoh() menjadi new BukuDaoMemori(). Apa yang
tampil saat aplikasi dibuka, dan kelas mana saja yang perlu diubah?
Jawaban: (Tampilan saat aplikasi dibuka: Tabel buku tampil kosong (0 baris) dengan tulisan "Menampilkan 0 buku" di bagian status bawah, serta tombol Ubah dan Hapus dalam keadaan nonaktif. Kelas yang perlu diubah: Hanya AplikasiBuku.)

2. Tambahkan buku berkode PBO-001. Perhatikan isi dialog yang muncul kembali setelah pesan kesalahan.
Jawaban: (Isi dialog yang muncul kembali: Setelah pesan kesalahan "Kode PBO-001 sudah dipakai buku lain." ditutup, DialogBuku terbuka kembali dengan seluruh isian sebelumnya masih terisi (tidak kosong), sehingga pengguna tidak perlu mengetik ulang.)

3. Coba pindahkan pemanggilan dao.hapus ke dalam PanelBuku. Kelas apa yang sekarang harus diimpor oleh
PanelBuku, dan mengapa hal ini melanggar pola MVC?
Jawaban: (Kelas yang harus diimpor: id.ac.uniska.pbo2.siperpus.dao.BukuDao. Alasan melanggar pola MVC: Dalam pola MVC, View (PanelBuku) hanya bertugas mengatur tampilan dan meneruskan interaksi pengguna, bukan mengakses atau memodifikasi data ke lapisan DAO secara langsung agar lapisan tampilan tetap terpisah dari logika penyimpanan data.)

4. Tambahkan method List<Buku> stokHabis(); pada interface BukuDao. Kelas mana yang langsung gagal
dikompilasi, dan mengapa?
Jawaban: (Kelas yang langsung gagal dikompilasi: BukuDaoMemori. Alasan: BukuDaoMemori mengimplementasikan interface BukuDao, sehingga wajib meng-override seluruh method kontrak yang dideklarasikan pada BukuDao.)

5. Di tab Design PanelBuku, tambahkan tombol Cetak ke tombolPanel tanpa membuat event. Kelas mana yang
perlu diubah agar tombol itu melakukan sesuatu, dan mengapa bukan PanelBuku?
Jawaban: (Kelas yang perlu diubah: PanelBuku (hanya untuk menambahkan getter tombol Cetak) dan BukuController (untuk mendaftarkan ActionListener serta logika aksinya). Alasan bukan PanelBuku: Agar PanelBuku tetap menjadi komponen tampilan pasif yang tidak mengandung logika proses maupun akses data.)

## Deklarasi Penggunaan AI : Saya menggunakan Gemini AI untuk membantu memahami langkah-langkah praktikum yang ada di dalam modul, dan juga membantu dalam penyusunan kalimat untuk jawaban eksperimen.

# Praktikum 11 - PBO 2
## Hasil keluaran CrudAnggotaKonsol
![Hasil Keluaran](Screenshot-p11/Keluaran_CrudAnggotaKonsol.png)

### Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan seperti semula.
1. Klik Stop di Laragon, lalu jalankan UjiKoneksi. Pesan apa yang muncul?
2. Ganti nama config.properties menjadi config.txt, lalu jalankan UjiKoneksi. Exception apa yang terjadi
dan dari method mana?
3. Di CrudBukuKonsol, ubah kode PBO-101 menjadi PBO-001. Mengapa INSERT ditolak? Constraint apa yang
bekerja?
4. Di method cariJudul, apa yang terjadi jika baris ps.setString(1, "%" + kata + "%") dihapus?

### Jawaban:
1. Program menampilkan pesan Koneksi gagal: Communications link failure, disertai keterangan bahwa paket terakhir berhasil dikirim ke server tetapi driver tidak menerima paket balasan dari server. Penyebabnya, server MySQL sedang tidak aktif sehingga aplikasi tidak dapat tersambung ke port 3306. Kesalahan ini berupa SQLException (CommunicationsException), sehingga ditangkap oleh blok catch (SQLException e) di UjiKoneksi. Program berhenti dengan pesan yang rapi, tanpa stack trace, dan Maven tetap melaporkan BUILD SUCCESS karena exception sudah ditangani di dalam kode.
2. Terjadi java.lang.IllegalStateException dengan pesan "File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties." Exception ini dilempar dari method bacaKonfigurasi() di class KoneksiDatabase (baris 39), yang dipanggil oleh KoneksiDatabase.buka() (baris 30) dan berasal dari UjiKoneksi.main() (baris 17). Karena IllegalStateException adalah unchecked exception (bukan SQLException), ia tidak tertangkap oleh catch (SQLException e) di UjiKoneksi. Akibatnya program berhenti dengan stack trace dan Maven melaporkan BUILD FAILURE (exit value 1), berbeda dengan eksperimen 1 yang berakhir BUILD SUCCESS karena kesalahannya ditangani di dalam kode.
3. Daftar 8 buku tampil lebih dulu, lalu program berhenti dengan java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'. Exception ini dilempar saat executeUpdate() di method tambah() (baris 44), yang dipanggil dari main() (baris 21). INSERT ditolak karena kolom kode pada tabel buku memiliki constraint UNIQUE, sedangkan kode PBO-001 sudah dipakai buku "Core Java Fundamentals". Constraint inilah yang menjaga agar tidak ada dua buku dengan kode yang sama. Karena tambah() gagal, langkah berikutnya (ubahStok, cariJudul, hapus) tidak pernah dijalankan, dan Maven melaporkan BUILD FAILURE.
4. Program berjalan normal sampai tahap ubah stok, lalu berhenti dengan java.sql.SQLException: No value specified for parameter 1. Exception dilempar saat executeQuery() dipanggil di method cariJudul() (baris 73), yang dipanggil dari main() (baris 25). Query SELECT kode, judul FROM buku WHERE judul LIKE ? memiliki satu tanda tanya, tetapi nilainya tidak pernah diisi karena setString dihapus. JDBC mewajibkan semua parameter ? diberi nilai sebelum query dieksekusi. Karena program berhenti di tengah jalan, method hapus() tidak sempat dijalankan.

## Deklarasi Penggunaan AI
Saya menggunakan Claude (Anthropic) untuk membantu menyusun kode CrudAnggotaKonsol, memecahkan masalah konfigurasi NetBeans/Git, dan memahami penyebab error. Seluruh kode saya jalankan dan uji sendiri.

# Praktikum 12 - PBO 2
### Eksperimen: lakukan satu per satu, amati hasilnya, lalu kembalikan seperti semula.
1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.
2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?
3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.
4. Di HeidiSQL, jalankan UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001',
lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?
5. Ganti kembali new BukuDaoJdbc() menjadi BukuDaoMemori.denganContoh(). Apakah aplikasi masih
berjalan saat MySQL mati?

### Jawaban
1. Data buku yang baru ditambahkan tetap tersimpan walaupun aplikasi sudah ditutup dan dibuka lagi, karena sekarang datanya masuk ke database MySQL. Beda dengan Pertemuan 10 kemarin yang masih pakai memori (List), jadi begitu aplikasi ditutup datanya langsung hilang.
2. Penghapusan ditolak karena buku PBO-001 masih terhubung dengan tabel peminjaman (terkena foreign key). Pesannya berasal dari method hapus() di BukuDaoJdbc yang menangkap SQLIntegrityConstraintViolationException, lalu melempar DataAksesException dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman.", yang kemudian ditampilkan ke layar lewat BukuController.
3. Muncul pesan error "Data buku gagal dibaca." beserta detail Communications link failure karena aplikasi tidak bisa terhubung ke MySQL. Meskipun begitu, aplikasinya tidak langsung force close karena error-nya sudah ditangani di method jalankan() pada BukuController.
4. Tabel langsung berubah menampilkan "Pro Git Edisi 2" karena saat tombol Cari diklik, controller memanggil muatData() yang menjalankan query SELECT baru ke MySQL lewat BukuDaoJdbc, jadi data yang tampil selalu mengikuti isi terbaru di database.
5. Ya, aplikasi tetap bisa jalan normal walaupun MySQL mati, karena BukuDaoMemori hanya memakai data sementara di memori (List) dan tidak butuh koneksi ke database.

## Deklarasi Penggunaan AI
Dalam praktikum ini saya memakai Gemini untuk membantu memahami alur setup proyek di NetBeans, mencari penyebab error config.properties yang tidak terbaca, dan membantu menyusun jawaban eksperimen.


# Praktikum 13 - PBO 2
### Tangkapan Layar Hasil Pengujian (33 Test Lulus)
![Hasil 33 Test Lulus](Screenshot-p13/Test_Result.png)

### Catatan Hasil Eksperimen Praktikum 6
| No | Eksperimen | Test yang Gagal | Pesan Error & Penyebab |
| :--- | :--- | :--- | :--- |
| 1 | Ubah `DENDA_PER_HARI` menjadi `2000` | `kembaliTerlambatDikenaiDenda`, `hitungDendaSesuaiHariTerlambat` (kasus 1 hari & 5 hari) | `expected: <3000> but was: <6000>`, `expected: <1000> but was: <2000>`, `expected: <5000> but was: <10000>`. Tarif denda berubah menjadi 2x lipat dari aturan bisnis (Rp1.000/hari). |
| 2 | Ganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI` | `hitungDendaSesuaiHariTerlambat` (kasus `-2` hari) | `expected: <0> but was: <-2000>`. Tanpa `Math.max(0, ...)`, pengembalian lebih awal menghasilkan selisih hari negatif sehingga denda ikut bernilai negatif. |
| 3 | Komentari pemeriksaan `if (peminjaman.sudahKembali())` di `kembalikan` | `kembalikanDuaKaliDitolak` | `Expected AturanPeminjamanException to be thrown, but nothing was thrown`. Sistem tidak menolak pengembalian ulang pada transaksi yang sudah selesai sehingga stok berisiko bertambah dua kali. |
| 4 | Hapus anotasi `@BeforeEach` pada `PeminjamanServiceTest` | Semua test di `PeminjamanServiceTest` kecuali `hitungDendaSesuaiHariTerlambat` | `NullPointerException` karena `this.service` atau `this.bukuDao` bernilai `null`. Method `siapkanData()` tidak dijalankan sebelum setiap test sehingga objek belum diinisialisasi. |

### Deklarasi Penggunaan AI
Dalam pengerjaan praktikum Pertemuan 13 ini, saya menggunakan **Gemini** sebagai alat bantu untuk memandu langkah-langkah praktikum secara bertahap, membantu memeriksa penempatan package/kode pada Apache NetBeans, membantu memahami logika implementasi method `perpanjang` pada latihan mandiri, serta membantu penyelesaian kendala perintah Git. Seluruh kode telah diketik, dijalankan, dan diuji sendiri hingga 33 unit test lulus.

# Praktikum 14 - PBO 2
## Jawaban Eksperimen Pertemuan 14

### Praktikum 6: Jendela Utama

1. **Mengganti `IS NULL` menjadi `= NULL` pada `LaporanDaoJdbc.peminjamanAktif()`**
   Saat `IS NULL` diganti sementara menjadi `= NULL` dan aplikasi dijalankan ulang, halaman **Peminjaman** tidak memunculkan error, tetapi tabel **Buku yang belum dikembalikan** menjadi kosong (`0 buku belum dikembalikan.`). Hal ini terjadi karena dalam SQL operator `= NULL` tidak pernah bernilai benar (`TRUE`); pengecekan kolom yang bernilai kosong wajib menggunakan `IS NULL`. Setelah pengamatan selesai, query sudah dikembalikan ke `IS NULL`.

2. **Meminjamkan buku kepada anggota yang sama sampai empat kali**
   Saat Siti Rahmah (yang sudah memiliki 3 peminjaman aktif: No 9, 10, dan 11) mencoba meminjam buku ke-4, transaksi ditolak dan muncul dialog **Peringatan** dengan pesan:
   `"Siti Rahmah sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu."`
   Pesan aturan batas maksimal pinjam tersebut dihasilkan oleh kelas **`PeminjamanService`** melalui exception **`AturanPeminjamanException`**, kemudian ditangkap oleh **`PeminjamanController`** dan ditampilkan sebagai popup peringatan (`view.tampilkanPeringatan`).

3. **Mengembalikan buku terlambat, lalu membuka tab `Buku`**
   Stok buku langsung bertambah 1 tanpa menekan tombol apa pun karena saat pengguna berpindah tab, method `halamanTabStateChanged` di **`JendelaUtama`** otomatis memanggil aksi `aksiSaatDibuka.get(indeks).run()`. Pada **`AplikasiSiPerpus`**, aksi yang didaftarkan untuk tab `Buku` adalah `bukuController::segarkan`, sehingga data terbaru dari MySQL (termasuk stok yang baru diperbarui saat pengembalian) langsung dimuat ulang setiap tab dibuka.

### Tugas 2: Halaman Laporan

1. **Filter `01/09/2026` sampai `30/09/2026` dengan status `Terlambat`**
   Hasilnya dapat berbeda jika dicoba pada hari lain karena **`LaporanController`** mengirim tanggal hari ini (`LocalDate.now()`) sebagai parameter acuan (`acuan`) ke query `LaporanDaoJdbc.peminjaman(...)`, yang menyaring kondisi `p.tanggal_kembali IS NULL AND p.jatuh_tempo < ?`. Pada contoh data September 2026, pada tanggal 15/09/2026 hanya transaksi No 3 (jatuh tempo `12/09/2026`) yang berstatus `Terlambat`, sedangkan pada 23/12/2026 keempat transaksi yang belum kembali (No 3, 4, 6, dan 8) sudah melewati jatuh tempo sehingga semuanya muncul sebagai `Terlambat`.

2. **Ekspor CSV dan menjumlahkan kolom `Denda` dengan rumus `SUM` di Excel**
   Ya, kolom `Denda` dapat langsung dijumlahkan menggunakan rumus `=SUM(...)` di Excel. Saat file `daftar_peminjaman.csv` (periode `01/09/2026` sampai `30/09/2026`) dibuka di Excel, seluruh 10 kolom otomatis terpisah ke kolom `A` sampai `J` berkat pemisah titik koma (`;`) dan penanda UTF-8 BOM dari `EksporCsv`. Nilai pada kolom `I` (`Denda`) terbaca sebagai angka murni tanpa simbol `Rp` maupun titik pemisah ribuan (karena `BarisLaporanTableModel` menyimpan denda bertipe `Long`, sedangkan format `Rp` hanya diterapkan pada tampilan tabel oleh `RupiahRenderer`), sehingga rumus `=SUM(I2:I9)` langsung menghasilkan `6000`, sesuai dengan total denda `Rp6.000` di aplikasi.

3. **Cetak melalui `Microsoft Print to PDF`**
   Pada file `daftar_peminjaman.pdf` yang dihasilkan, seluruh 10 kolom dan 8 baris data muat dalam 1 halaman berkat mode `JTable.PrintMode.FIT_WIDTH`. Bagian atas menampilkan header judul (`SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026`), namun pada orientasi *Portrait* bagian akhir tanggal sempat terpotong karena ukuran font header bawaan cukup besar (dapat tampil utuh dengan memilih orientasi *Landscape* di *Page Setup*). Bagian bawah halaman menampilkan footer nomor halaman `Halaman 1`.

## Hasil Test (Test Results)
![Test Results](Screenshot-p14/test-results.png)
*Catatan: 43 test lulus (39 test P14 + 4 test tambahan `PerpanjanganTest`).*

## Deklarasi Penggunaan AI
- **Alat yang digunakan:** Gemini
- **Keperluan:**
  - Membantu panduan pengerjaan Tugas 1 (`EksporCsv`) dan Tugas 2 (`PanelLaporan` serta `LaporanController`).
  - Membantu *debugging* kegagalan unit test pada `EksporCsvTest`, termasuk perbaikan penulisan karakter UTF-8 BOM (`"\uFEFF"`) di `EksporCsv.java` hingga seluruh test lulus.
  - Membantu menjelaskan penyebab hasil eksperimen Praktikum 6 (`IS NULL` vs `= NULL`, batas peminjaman 3 buku, dan pembaruan stok saat berpindah tab) serta Tugas 2 (filter tanggal, ekspor CSV, dan cetak PDF), sekaligus membantu merapikan catatan `README.md`.
- **Verifikasi mandiri:** Seluruh perubahan kode di NetBeans, pengujian aplikasi `SiPerpus` dengan MySQL (Laragon), percobaan eksperimen langsung di aplikasi, pengecekan file CSV di Excel (`=SUM`), cetak PDF melalui *Microsoft Print to PDF*, hingga menjalankan `Test` (43 test lulus) dilakukan dan diverifikasi sendiri.





