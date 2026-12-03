package com.example.mototaller.data.remote

import com.example.mototaller.model.ReporteModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ReporteApi {
    @GET("posts")
    suspend fun consultar(): List<ReporteModel>

    @POST("posts")
    suspend fun enviar(@Body reporte: ReporteModel): ReporteModel

    companion object {
        val instancia: ReporteApi by lazy {
            Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ReporteApi::class.java)
        }
    }
}
