package com.o7.apiintergration_10_12.api_integration

import android.bluetooth.BluetoothClass.Device
import com.o7.apiintergration_10_12.api_integration.Data
import com.o7.apiintergration_10_12.api_integration.PutDataModel
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiInterface {
    @Headers("x-rapidapi-key: bcf576e2ecmsh8d4af5b1d6f4110p1db621jsnb9ab811043b2",
        "x-rapidapi-host: quotes21.p.rapidapi.com")
    @GET("quote")
    fun listQuotes() : Call<QuotesDataClass>

    @DELETE("objects/{id}")
    suspend fun deleteObject(@Path("id") id: String): Response<Unit>

    @PUT("objects/{id}")
    suspend fun updateDevice(
        @Path("id") id: String,
        @Body device:PutDataModel):Response<PutDataModel>

}