## Progress Mingguan (Weekly Progress)

Berikut adalah linimasa pengembangan aplikasi mobile SleepWell berdasarkan riwayat git commit:

### 📅 Minggu 1 (29 Nov 2026)

- **Inisialisasi & Setup Proyek** (`a7eae6d`, `69161cd`): Initial commit dan konfigurasi Gradle (minSdk 26, plugin Compose dan Kotlin Serialization).
- **Repository Autentikasi** (`618c008`, `c506d50`, `0bc44a3`, `e070426`, `bc5e231`): `AuthRepository` dengan fungsi login, register, ambil profil (`me`), dan logout.
- **Repository Pelacakan Tidur** (`e5f6ef9`, `f9e4963`, `71b38ce`, `8e71b4a`, `29678ec`): `SleepRepository` dengan fungsi ambil data (parameter pencarian `q`), simpan, hapus, dan laporan mingguan.
- **Repository Katalog & Penukaran Poin** (`7429f8b`, `fa60824`, `188dd1d`, `d008e6f`): `ShopRepository` dengan fungsi daftar produk (pencarian), tukar poin, dan riwayat penukaran.
- **File Storage Laporan** (`53f3f7b`, `579f58f`, `49a5c87`, `5ed0e87`): `ReportFileStore` untuk menyimpan dan membaca laporan mingguan di penyimpanan lokal.
- **ViewModel Autentikasi** (`d9860b7`, `367620c`, `97c56b4`, `c605571`, `fd82456`, `452d5fc`, `6c91a50`): `AuthViewModel` dengan state loading, error, dan info, serta fungsi login dan register.
- **BaseViewModel** (`df64de5`, `7e1b926`, `87ed123`): Kelas abstrak berisi state pesan (`msg`) dan helper `exec` untuk memanggil repository di coroutine.
- **ViewModel Riwayat** (`ea5c270`, `0dda9dc`, `6ec8f9b`): `HistoryViewModel` dengan state riwayat dan fungsi `loadHistory`.
- **Factory PenyediaViewModel** (`301ba6c`, `bc010b2`, `6fd3db5`, `51fee9f`, `5a202b9`, `a726772`, `09ef33c`, `5c69162`): Factory ViewModel dengan dependency injection repository lewat konstruktor.
- **ViewModel Laporan** (`958f123`, `4b57891`, `e87d3b1`, `f5d4fe0`, `9606e55`, `3eee286`, `aaa1470`): `ReportViewModel` dengan state laporan dan awal minggu, pemuatan laporan, pindah minggu, serta simpan dan baca file laporan.
- **ViewModel Katalog** (`8484672`, `a1fdd85`, `23c7d14`, `82397c3`, `1757283`, `f8b06d7`, `0a4f5dd`, `fa2f6c3`): `ShopViewModel` dengan state produk, pencarian, dan penukaran poin.
- **ViewModel Tidur** (`173f518`, `4065e3c`, `c9f3362`, `592fc4b`, `f8ce098`, `488978a`, `2c15e5a`, `f43951d`, `c7ffcab`, `526c68b`, `c747576`): `SleepViewModel` dengan state catatan, kata kunci pencarian, dan warning, serta fungsi muat, cari, simpan, hapus, dan logout.
