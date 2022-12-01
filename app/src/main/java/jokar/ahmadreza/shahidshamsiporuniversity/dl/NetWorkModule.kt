package jokar.ahmadreza.shahidshamsiporuniversity.dl

import android.content.Context
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jokar.ahmadreza.shahidshamsiporuniversity.network.Api
import jokar.ahmadreza.shahidshamsiporuniversity.network.DataUrl
import jokar.ahmadreza.shahidshamsiporuniversity.utils.SharedPref
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetWorkModule {

    @Singleton
    @Provides
    fun provideApiService(@ApplicationContext context: Context): Api {
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

       val sharedPref = SharedPref(context)
        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        val builder = OkHttpClient.Builder()
        builder.addInterceptor(interceptor)
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .followRedirects(true)
            .followSslRedirects(true)
            .addInterceptor { chain ->
                val newRequest = chain.request().newBuilder()
                    .addHeader("Authorization", sharedPref.findHeader().toString().trim())
                    .build()
                chain.proceed(newRequest)
            }

//        val client = OkHttpClient.Builder()
//            .addInterceptor(logger)
//            .connectTimeout(5, TimeUnit.MINUTES)
//            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(DataUrl.BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(builder.build())
            .build()

        return retrofit.create(Api::class.java)
    }

}