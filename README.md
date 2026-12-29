Progress Mingguan (Weekly Progress)

Berikut adalah linimasa pengembangan proyek SleepWell yang direkonstruksi berdasarkan tanggal dan riwayat Git commit pada branch master.

📅 Minggu 1 (19 Desember 2026 - 20 Desember 2026)
- Setup Package ApiService (kode hash commitnya ketimpa di repo sebelumnya yang udah rusak): Method CRUD/Post, Get, Put, Delete untuk setiap modeldata.
- AuthInterceptor di dalam apiservice: Untuk menyimpan bearer token di setiap akun.
- Setup package ModelData:
  - (`b0de984`, `5d57488`, `99564ec`, `5cd5796`): ModelData untuk DataProduct (DataProduct, ProductRequest, ProductResponse, ProductDetailResponse).
  - (`45742f1`, `ec203d6`, `07b7589`, `9edf500`, `647df5f`): ModelData untuk DataRedemption (DataRedemption, RedemptionRequest, UpdateRedemptionStatusRequest, RedemptionResponse, RedemptionDetailResponse).
  - (`c56da7b`, `936fdfa`, `1c2d5af`): ModelData untuk DataReport (CategorySummary, DataReport, ReportResponse).
  - (`9432fde`, `5884390`, `7bdf4e3`, `1615ca2`, `9f866d2`, `d47b6f6`, `f023424`): ModelData untuk DataSleep (DataSleep, SleepRequest, SleepResponse, SleepDetailResponse, UIStateSleep, DetailSleep, serta fungsi detailsleep yang merujuk pada SleepRequest).
  - (`68f9b53`, `78c6fc3`, `fd7ef46`, `2c1f671`, `e5002c6`): ModelData untuk autentikasi (DataUser, LoginRequest, LoginResponse, RegisterRequest, RegisterResponse).
- Setup package Repository (interface & implementasi override suspend fun):
  - (`3f0122a`, `eedd353`): Suspend function method CRUD untuk DataProduct.
  - (`2650759`, `d906bd3`): Suspend function method CRUD untuk DataRedemption.
  - (`b77235d`, `b512607`): Suspend function method GET untuk DataReport mingguan.
  - (`3342f43`, `92c29ee`): Suspend function method GET dan POST untuk DataSleep.
  - (`cb9a3f5`, `da45355`): Suspend function method POST untuk register dan login.
- Setup TokenManager:
  - (`e82e143`): Menambahkan class TokenManager untuk menyimpan jwt_token secara otomatis.

📅 Minggu 2 (25 Desember 2026 - 26 Desember 2026)
- Setup navigasi dan struktur aplikasi:
  - (`30d9814`, `6e1a712`, `826203a`, `72054a6`, `4133dbb`): Membuat SleepWellApp, HostNavigasi, NavHost, serta menetapkan halaman login sebagai halaman awal.
  - (`b8fc937`, `1a55266`, `0c461ee`, `9f95ab1`, `55b8f0b`, `3b6933a`, `6a656b2`, `c8476d5`, `1f488b7`, `e6cce1c`, `41acc5d`, `7753ebe`, `8442ac6`, `331c58f`, `55687bd`, `4bbabde`, `4bb4023`, `68cdd5a`): Menambahkan destinasi dan rute untuk halaman autentikasi, home user/admin, pencatatan dan detail tidur, laporan, katalog dan detail produk, redemption, riwayat, transaksi admin, serta form produk.
- Implementasi halaman dan komponen UI:
  - (`7749ee5`, `c56f6f2`, `64c3455`, `3b3512d`, `01213e0`, `17b9ea6`, `e4cd36e`, `706109e`, `b8edd4e`, `56f2f71`, `bfcd290`, `6f3d80f`): Membuat halaman Login dan Register beserta input nama, email, password, konfirmasi password, tombol submit, serta navigasi antarhalaman.
  - (`881fe9c`, `771dc90`, `5e6e717`, `b439ebd`, `5181d9d`, `6d0d451`): Membuat halaman Home User yang menampilkan informasi pengguna, total poin, ringkasan dan catatan tidur terbaru, serta menu utama.
  - (`c0e7d30`, `202c86a`, `36ad757`, `62551fc`, `1fe0361`): Membuat halaman Product Catalog dengan pencarian, daftar produk, kondisi loading/error/kosong, dan kartu produk.
  - (`cc9a9d8`, `6eac169`, `2c07880`, `ade1528`, `22473da`, `794005f`, `113864c`, `4cbb31d`): Membuat halaman detail produk, dashboard admin, manajemen produk, serta form tambah dan edit produk.
  - (`12b741f`, `c127599`, `d0d99de`, `401aef6`, `b6112f8`, `c4585c2`): Membuat halaman manajemen transaksi redemption admin, menampilkan data transaksi dan status, serta menyediakan proses penyelesaian transaksi.
  - (`62c41ca`, `ba647c9`, `352249a`, `1b02696`, `712b37a`, `f865b39`, `f333981`, `1eed124`, `435667b`): Membuat halaman Entry Sleep dan Detail Sleep, termasuk pemilihan tanggal, waktu tidur, waktu bangun, validasi tanggal, serta tampilan detail catatan tidur.
  - (`6a6c9e0`, `b8038a5`, `6e15af3`, `8e9fb09`, `5a96921`, `e9d663c`, `490b363`, `5fdf9b5`, `be15df1`, `ef3b878`, `28b4661`): Membuat halaman Weekly Report, pemilihan rentang tanggal, ringkasan laporan, dan fitur ekspor laporan tidur ke PDF.
  - (`5d16733`, `550bd47`, `5ecb93b`, `58417ac`): Membuat halaman Riwayat Penukaran beserta komponen kartu dan kondisi tampilan riwayat.
- Implementasi arsitektur MVVM dan pengelolaan state:
  - (`222138f`, `726ca12`, `6bd14e8`, `325f460`, `e3c4318`): Membuat LoginViewModel, LoginUiState, proses login, serta reset state login.
  - (`0822ca0`, `bf624dc`, `0cff739`, `d737d2d`): Membuat RegisterViewModel, RegisterUiState, proses register, dan reset state register.
  - (`1dcdc27`, `d36b67c`, `b619669`): Membuat HomeViewModel dan proses pemuatan data home.
  - (`794005f`, `f572227`, `8d29eba`, `efae99a`, `a807384`, `c33900d`, `015054a`, `230bfc3`, `eb0771a`, `3f7b533`): Membuat FormProdukViewModel, state form, perubahan input, penyimpanan produk, dan penanganan error.
  - (`5933fd8`, `3f22f35`, `b8bc7c9`, `7429c69`, `348ddf6`): Membuat AdminViewModel untuk mengambil dan mengelola data produk.
  - (`d0d99de`, `e38ecfd`, `401aef6`, `b6112f8`, `9b97739`): Membuat AdminTransaksiViewModel dan operasi perubahan status transaksi.
  - (`9e5cfa9`, `2172cf1`, `c627a8d`): Membuat ProdukViewModel untuk mengambil daftar produk.
  - (`2c60c67`, `0bc2d29`, `8388a8d`, `14d8642`, `fa9da9d`, `d0e0267`): Membuat RedemptionViewModel, pemuatan profil pengguna, proses penukaran produk, dan pembaruan profil.
  - (`8598558`, `b59b30d`, `3480925`, `06db933`, `ef500ad`): Membuat ReportViewModel untuk mengelola rentang tanggal dan mengambil laporan mingguan.
  - (`3b3292b`, `f14a07c`, `e436790`): Membuat RiwayatViewModel untuk mengambil riwayat penukaran.
  - (`29bf510`, `2e87bcc`, `20c702d`, `b6e0144`): Membuat SleepViewModel untuk validasi input, pembaruan UI state, dan penyimpanan catatan tidur.
  - (`cd2fc91`, `f154163`, `efdba2a`, `93394cd`, `ecf9a71`): Menambahkan state dan proses pengambilan detail catatan tidur serta detail produk.
  - (`c7ba69f`, `9077308`, `9d98d62`, `ceb26ce`, `44ea553`, `d3f8f26`, `6ff3d67`, `f1d1df3`, `c450c97`, `57ce150`, `ad74ce7`, `58d6971`, `a513f26`): Menambahkan PenyediaViewModel beserta initializer untuk dependency seluruh ViewModel.
- Integrasi jaringan dan penyimpanan:
  - (`0a293ea`, `a8865e8`, `401a9f7`, `321abc2`, `3073942`, `b625bdc`, `70a83e7`, `55f34f5`, `f137c98`): Membuat AppContainer dan ContainerSleepWell, konfigurasi JSON dan base URL, OkHttpClient, logging interceptor, AuthInterceptor JWT, serta Retrofit untuk autentikasi dan fitur SleepWell.
  - (`05c755a`, `a0ba95a`, `496b8d4`, `793a851`, `27ad78d`, `0b35324`, `2e3e390`, `b332ec0`): Menghubungkan repository, mengatur objek Application, serta menambahkan penyimpanan dan pengambilan data pengguna dan endpoint getMe.
- Validasi, notifikasi, dan penyesuaian tampilan:
  - (`918f2dd`): Menambahkan DialogNotifikasi untuk menampilkan popup keberhasilan dan kegagalan operasi.
  - (`0f8c41d`, `cbfeb0e`, `2780ff2`, `6eec48c`): Menambahkan validasi input saat submit, pesan validasi, kebutuhan string tambahan, dan perbaikan error kecil.
  - (`84d3e99`, `15b526f`, `61ef972`, `9fb7c60`, `72847d7`, `292ad85`, `b09216b`, `f0d4f5b`, `7452ecf`, `c5bbecf`): Menambahkan resource string untuk navigasi, autentikasi, dashboard, sleep tracking, katalog produk, redemption, laporan mingguan, validasi, dan pesan network/API.
  - (`57e9676`, `a8b966e`, `b830a0d`, `9bd9395`, `d39c256`, `987b22d`, `6a59103`, `920cac8`, `7a0f92b`, `a5cf16b`): Menambahkan top app bar dan formatter tanggal/waktu dengan locale Indonesia serta penyesuaian waktu lokal.


📅 Minggu 3 (27 Desember 2026)
- Penyesuaian struktur package dan konfigurasi aplikasi:
  - (`addc787`): Memperbaiki seluruh package yang sebelumnya belum sesuai.
  - (`0a293ea`, `a8865e8`): Setup interface AppContainer dan class ContainerSleepWell untuk menyediakan dependency repository dan TokenManager.
  - (`401a9f7`, `321abc2`, `05c755a`): Setup base URL, konfigurasi JSON, serta implementasi TokenManager pada container.
  - (`3073942`, `b625bdc`, `70a83e7`): Setup logging interceptor, OkHttpClient, dan AuthInterceptor untuk memantau komunikasi HTTP serta menyertakan JWT.
  - (`55f34f5`, `f137c98`): Setup Retrofit untuk autentikasi dan layanan utama SleepWell.
  - (`a0ba95a`): Menghubungkan seluruh repository ke dalam container aplikasi.
  - (`496b8d4`, `793a851`, `95e9855`): Setup class Application, deklarasi fungsi aplikasiSleepWell, dan pemanggilan SleepWellApp sebagai titik awal aplikasi.
- Implementasi arsitektur MVVM dan pengelolaan UI state:
  - (`6bd14e8`, `222138f`, `726ca12`, `e3c4318`): Membuat LoginUiState, LoginViewModel, proses login, dan fungsi resetLoginState.
  - (`bf624dc`, `0822ca0`, `0cff739`, `d737d2d`): Membuat RegisterUiState, RegisterViewModel, proses register, dan fungsi resetRegisterState.
  - (`d36b67c`, `1dcdc27`, `b619669`): Membuat HomeUiState, HomeViewModel, dan proses loadHome untuk menampilkan informasi pengguna.
  - (`f572227`, `794005f`, `8d29eba`, `efae99a`, `a807384`, `c33900d`, `015054a`, `230bfc3`, `eb0771a`, `3f7b533`): Membuat FormProdukUiState dan FormProdukViewModel, mengelola perubahan input produk, penyimpanan produk, serta penanganan error.
  - (`2172cf1`, `9e5cfa9`, `c627a8d`): Membuat ProdukUiState dan ProdukViewModel untuk mengambil data produk.
  - (`0bc2d29`, `2c60c67`, `8388a8d`, `14d8642`, `fa9da9d`, `d0e0267`): Membuat RedemptionUiState dan RedemptionViewModel, memuat profil pengguna, menjalankan penukaran produk, serta memperbarui profil.
  - (`b59b30d`, `8598558`, `3480925`, `06db933`, `ef500ad`): Membuat UIStateReport dan ReportViewModel untuk mengatur rentang tanggal serta mengambil laporan mingguan.
  - (`f14a07c`, `3b3292b`, `e436790`): Membuat RiwayatUiState dan RiwayatViewModel untuk mengambil riwayat redemption.
  - (`29bf510`, `b6e0144`, `20c702d`, `2e87bcc`): Membuat SleepViewModel, validasi input tidur, pembaruan UI state, dan operasi penyimpanan catatan tidur.
  - (`cd2fc91`, `f154163`): Menambahkan DetailSleepUiState dan fungsi getSatuSleep untuk mengambil detail catatan tidur.
- Setup dependency dan penyedia ViewModel:
  - (`c7ba69f`): Setup object PenyediaViewModel sebagai penyedia dependency ViewModel.
  - (`325f460`, `9077308`, `9d98d62`, `ceb26ce`, `44ea553`, `d3f8f26`, `6ff3d67`, `f1d1df3`, `c450c97`, `57ce150`, `ad74ce7`, `58d6971`, `a513f26`): Menambahkan initializer untuk LoginViewModel, RegisterViewModel, SleepViewModel, DetailSleepViewModel, AdminViewModel, ProdukViewModel, DetailProdukViewModel, FormProdukViewModel, AdminTransaksiViewModel, RedemptionViewModel, ReportViewModel, RiwayatViewModel, dan HomeViewModel.
- Integrasi data pengguna dan autentikasi:
  - (`2e3e390`): Menambahkan fungsi getMe untuk mengambil data pengguna dari endpoint autentikasi.
  - (`0b35324`, `27ad78d`, `b332ec0`): Menambahkan object user serta fungsi saveuser dan getuser untuk menyimpan dan mengambil data pengguna.
  - (`9fc26b8`): Menambahkan itemIdArg untuk mengambil produk berdasarkan ID.
- Validasi, notifikasi, dan penyempurnaan:
  - (`918f2dd`): Membuat DialogNotifikasi untuk menampilkan popup keberhasilan dan kegagalan operasi.
  - (`0f8c41d`, `cbfeb0e`): Menambahkan validasi input saat submit dan pesan validasi.
  - (`2780ff2`, `6eec48c`): Menambahkan resource string tambahan dan memperbaiki beberapa kesalahan kecil.
- Dokumentasi dan pembaruan progress:
  - (`941f9e5`, `6441f9e`): Memperbarui dokumentasi Weekly Progress, termasuk pembagian tanggal dan rincian aktivitas pengembangan.


### 📅 Pembaruan Progress (28 Desember 2026 - 29 Desember 2026)
- **Implementasi autentikasi Refresh Token pada aplikasi Android:**
  - (`294117b`): Menambahkan `AuthAuthenticator` untuk menangani respons 401 dan memperbarui Access Token secara otomatis menggunakan Refresh Token.
  - (`294117b`): Menambahkan model request/response Refresh Token, endpoint Retrofit `POST /refresh`, penyimpanan Access Token dan Refresh Token melalui `TokenManager`, serta client Retrofit khusus untuk proses refresh.
  - (`294117b`): Memperbarui `AuthInterceptor` agar endpoint refresh tidak ikut menerima bearer token lama.
- **Implementasi fitur logout:**
  - (`15e0c09`): Menambahkan endpoint Retrofit `POST /logout` dan method logout pada repository pengguna.
  - (`15e0c09`): Membuat `LogoutViewModel` untuk menjalankan proses logout serta membersihkan token dan data profil lokal.
  - (`15e0c09`): Mengintegrasikan konfirmasi dan proses logout pada halaman Home User dan Home Admin, termasuk navigasi kembali ke halaman Login.
  - (`15e0c09`): Menyesuaikan model `UserProfileResponse` dan pemetaan data profil pada HomeViewModel serta RedemptionViewModel.
- **Penyempurnaan ekspor laporan PDF:**
  - (`4f85393`): Mengubah proses penyimpanan laporan PDF menggunakan Android Storage Access Framework melalui `ActivityResultContracts.CreateDocument`, sehingga pengguna dapat menentukan nama file dan lokasi penyimpanan.

