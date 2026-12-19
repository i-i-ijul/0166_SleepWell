Progress Mingguan (Weekly Progress)

Berikut adalah linimasa pengembangan proyek SleepWell yang direkonstruksi secara riil berdasarkan riwayat git commit:

📅 Minggu 1 (19 Desember 2026 - 20 Desember 2026)
- Setup Package ApiService (kode hash commitnya ketimpa di repo sebelumnya yang udah rusak): Method CRUD/Post, Get, Put, Delete untuk setiap modeldata.
- AuthInterceptor di dalam apiservice: Untuk menyimpan bearer token di setiap akun.
- Setup package ModelData:
  - (b0de984, 5d57488, 99564ec, 5cd5796): ModelData untuk DataProduct (DataProduct, ProductRequest, ProductResponse, ProductDetailResponse).
  - (45742f1, ec203d6, 07b7589, 9edf500, 647df5f): ModelData untuk DataRedemption (DataRedemption, RedemptionRequest, UpdateRedemptionStatusRequest, RedemptionResponse, RedemptionDetailResponse).
  - (c56da7b, 936fdfa, 1c2d5af): ModelData untuk DataReport (CategorySummary, DataReport, ReportResponse).
  - (9432fde, 5884390, 7bdf4e3, 1615ca2, 9f866d2, d47b6f6, f023424): ModelData untuk DataSleep (DataSleep, SleepRequest, SleepResponse, SleepDetailResponse, UIStateSleep, DetailSleep, serta fungsi detailsleep yang merujuk pada SleepRequest).
  - (68f9b53, 78c6fc3, fd7ef46, 2c1f671, e5002c6): ModelData untuk autentikasi (DataUser, LoginRequest, LoginResponse, RegisterRequest, RegisterResponse).
- Setup package Repository (interface & implementasi override suspend fun):
  - (3f0122a, eedd353): Suspend function method CRUD untuk DataProduct.
  - (2650759, d906bd3): Suspend function method CRUD untuk DataRedemption.
  - (b77235d, b512607): Suspend function method GET untuk DataReport mingguan.
  - (3342f43, 92c29ee): Suspend function method GET dan POST untuk DataSleep.
  - (cb9a3f5, da45355): Suspend function method POST untuk register dan login.
- Setup TokenManager:
  - (e82e143): Menambahkan class TokenManager untuk menyimpan jwt_token secara otomatis.
