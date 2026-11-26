
package com.zenithsky.mobile.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiConfig {

    // Dirección para utilizar desde el emulador Android.
    const val BASE_URL = "http://10.0.2.2:5000/"
}

object RetrofitClient {

    val api: ZenithApi by lazy {
        Retrofit.Builder()
            .baseUrl(ApiConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ZenithApi::class.java)
    }
}
