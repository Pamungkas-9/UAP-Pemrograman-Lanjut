# ⚡ PLN Digital - Sistem Manajemen Tagihan Listrik

Sistem manajemen data pelanggan dan tagihan listrik berbasis Java Desktop (Swing). Aplikasi ini dirancang untuk memudahkan petugas dalam mencatat pemakaian kWh, menghitung tagihan secara otomatis berdasarkan golongan, dan menghasilkan laporan keuangan.

## 📋 Fitur Utama
- **Dashboard Modern**: Antarmuka navigasi yang bersih dan responsif.
- **Manajemen Data (CRUD)**:
    - **Tambah**: Input data pelanggan dengan validasi nama dan ID.
    - **Lihat**: Menampilkan seluruh data dalam tabel yang rapi.
    - **Edit**: Mengubah data pemakaian atau profil pelanggan yang sudah ada.
    - **Hapus**: Menghapus data pelanggan dengan konfirmasi keamanan.
- **Fitur Pencarian**: Cari pelanggan berdasarkan nama secara real-time.
- **Laporan Otomatis**: Menampilkan rincian transaksi per pelanggan serta total pendapatan dan kWh terjual.
- **Penyimpanan Permanen**: Data otomatis tersimpan dalam file `database_listrik.txt`.

## 🚀 Cara Menjalankan Program
1. **Clone atau Download**: Pastikan folder proyek sudah ada di komputer Anda.
2. **Buka di IDE**:
    - Pilih `Open` pada IntelliJ IDEA dan arahkan ke folder proyek.
    - Tunggu hingga proses indexing selesai.
3. **Struktur Folder**:
    - Kode sumber berada di `src/main/java/org/example/`.
4. **Jalankan Aplikasi**:
    - Cari file `AppListrikGUI.java`.
    - Klik kanan pada file tersebut dan pilih **Run 'AppListrikGUI.main()'**.