package com.o7.apiintergration_10_12.api_integration

import com.google.gson.annotations.SerializedName

data class PutDataModel(
    val `data`: Data,
    val id: String,
    val name: String,
    val updatedAt: String
)

data class Data(
    @SerializedName("CPU model") val cpuModel: String,
    @SerializedName("Hard disk size") val hardDiskSize: String,
    val color: String,
    val price: Double,
    val year: Int
)