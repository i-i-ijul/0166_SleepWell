package com.example.projectakhir.repositori

import android.app.Application
import android.content.Context
import com.example.projectakhir.apiservice.AuthAuthenticator
import com.example.projectakhir.apiservice.AuthInterceptor
import com.example.projectakhir.apiservice.UserApiService
import com.example.projectakhir.apiservice.SleepApiService
import com.example.projectakhir.apiservice.ProductApiService
import com.example.projectakhir.apiservice.RedemptionApiService
import com.example.projectakhir.apiservice.ReportApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

interface AppContainer {
    val tokenManager: TokenManager

    val repositoriDataUser: RepositoriDataUser
    val repositoriDataSleep: RepositoriDataSleep
    val repositoriDataProduct: RepositoriDataProduct
    val repositoriDataRedemption: RepositoriDataRedemption
    val repositoriDataReport: RepositoriDataReport
}

class ContainerSleepWell(
    context: Context
) : AppContainer {

    private val appContext = context.applicationContext

    // BASE URL
    private val baseUrlUser =
        "http://127.0.0.1:3000/api/v1/auth/"

    private val baseUrlSleepWell =
        "http://127.0.0.1:3000/api/v1/"

    // JSON CONFIGURATION
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        isLenient = true
    }

    // TOKEN MANAGER
    override val tokenManager = TokenManager(appContext)

    // LOGGING INTERCEPTOR
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
        redactHeader("Authorization")
    }

    // AUTH INTERCEPTOR
    private val authInterceptor = AuthInterceptor(tokenManager)

    // CLIENT KHUSUS REFRESH
    private val refreshOkHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    // RETROFIT KHUSUS REFRESH
    private val refreshRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrlUser)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json".toMediaType()
                )
            )
            .client(refreshOkHttpClient)
            .build()
    }

    // API KHUSUS REFRESH
    private val refreshApi: UserApiService by lazy {
        refreshRetrofit.create(UserApiService::class.java)
    }

    // AUTHENTICATOR
    private val authAuthenticator = AuthAuthenticator(
        tokenManager = tokenManager,
        refreshApi = refreshApi
    )

    // OKHTTP CLIENT UTAMA
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .authenticator(authAuthenticator)
        .build()

    // RETROFIT USER / AUTH
    private val retrofitUser: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrlUser)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json".toMediaType()
                )
            )
            .client(okHttpClient)
            .build()
    }

    // RETROFIT SLEEPWELL / FITUR
    private val retrofitSleepWell: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrlSleepWell)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json".toMediaType()
                )
            )
            .client(okHttpClient)
            .build()
    }

    // API SERVICES

    private val retrofitServiceUser: UserApiService by lazy {
        retrofitUser.create(UserApiService::class.java)
    }

    private val retrofitServiceSleep: SleepApiService by lazy {
        retrofitSleepWell.create(SleepApiService::class.java)
    }

    private val retrofitServiceProduct: ProductApiService by lazy {
        retrofitSleepWell.create(ProductApiService::class.java)
    }

    private val retrofitServiceRedemption: RedemptionApiService by lazy {
        retrofitSleepWell.create(RedemptionApiService::class.java)
    }

    private val retrofitServiceReport: ReportApiService by lazy {
        retrofitSleepWell.create(ReportApiService::class.java)
    }

    // REPOSITORY IMPLEMENTATIONS

    override val repositoriDataUser: RepositoriDataUser by lazy {
        JaringanRepositoriDataUser(retrofitServiceUser)
    }

    override val repositoriDataSleep: RepositoriDataSleep by lazy {
        JaringanRepositoriDataSleep(retrofitServiceSleep)
    }

    override val repositoriDataProduct: RepositoriDataProduct by lazy {
        JaringanRepositoriDataProduct(retrofitServiceProduct)
    }

    override val repositoriDataRedemption: RepositoriDataRedemption by lazy {
        JaringanRepositoriDataRedemption(retrofitServiceRedemption)
    }

    override val repositoriDataReport: RepositoriDataReport by lazy {
        JaringanRepositoriDataReport(retrofitServiceReport)
    }
}

class AplikasiSleepWell : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        container = ContainerSleepWell(this)
    }
}
