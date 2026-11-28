package Core.data

import com.example.mainView.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import java.util.Locale

class ApiKeyInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val lang = Locale.getDefault().language

        val newUrl = originalRequest.url.newBuilder()
            .addQueryParameter("lang", lang)
            .addQueryParameter("key", BuildConfig.WEATHER_API_KEY)
            .build()

        val newRequest = originalRequest.newBuilder()
            .url(newUrl)
            .build()

        return chain.proceed(newRequest)
    }

}