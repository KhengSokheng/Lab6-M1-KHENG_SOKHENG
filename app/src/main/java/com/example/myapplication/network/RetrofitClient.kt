package com.example.myapplication.network

import kotlinx.serialization.json.Json
import okhttp3.Dns
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.net.InetAddress
import java.net.UnknownHostException

object RetrofitClient {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
    }

    /**
     * Fallback DNS resolver: If system DNS fails to resolve expense-tracker-db.vercel.app,
     * resolves directly to Vercel edge IP addresses (216.198.79.195, 64.29.17.195).
     */
    private val fallbackDns = object : Dns {
        override fun lookup(hostname: String): List<InetAddress> {
            return try {
                Dns.SYSTEM.lookup(hostname)
            } catch (e: UnknownHostException) {
                if (hostname.equals("expense-tracker-db.vercel.app", ignoreCase = true)) {
                    listOf(
                        InetAddress.getByAddress(
                            hostname,
                            byteArrayOf(216.toByte(), 198.toByte(), 79.toByte(), 195.toByte())
                        ),
                        InetAddress.getByAddress(
                            hostname,
                            byteArrayOf(64.toByte(), 29.toByte(), 17.toByte(), 195.toByte())
                        )
                    )
                } else {
                    throw e
                }
            }
        }
    }

    private fun createOkHttpClient(dbName: String): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .dns(fallbackDns)
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader(NetworkConstants.HEADER_X_DB_NAME, dbName)
                    .build()
                chain.proceed(request)
            }
            .addInterceptor(loggingInterceptor)
            .build()
    }

    fun createApiService(dbName: String = NetworkConstants.DEFAULT_DB_NAME): ExpenseApiService {
        val client = createOkHttpClient(dbName)
        val contentType = "application/json".toMediaType()

        return Retrofit.Builder()
            .baseUrl(NetworkConstants.BASE_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(ExpenseApiService::class.java)
    }

    val apiService: ExpenseApiService by lazy {
        createApiService()
    }
}
