package au.edu.vu.assignment2.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import au.edu.vu.assignment2.data.remote.ApiService

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = "https://nit3213api.onrender.com/"
    @Provides @Singleton fun provideGson(): Gson = GsonBuilder().setLenient().create()
    @Provides @Singleton fun provideOkHttp(): OkHttpClient =
        OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }).build()
    @Provides @Singleton fun provideRetrofit(gson: Gson, ok: OkHttpClient): Retrofit =
        Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create(gson)).client(ok).build()
    @Provides @Singleton fun provideApi(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)
}