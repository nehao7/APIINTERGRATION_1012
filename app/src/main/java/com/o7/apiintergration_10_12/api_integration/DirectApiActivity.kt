package com.o7.apiintergration_10_12.api_integration

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import com.o7.apiintergration_10_12.R
import com.o7.apiintergration_10_12.databinding.ActivityDirectApiBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DirectApiActivity : AppCompatActivity() {
    lateinit var binding: ActivityDirectApiBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityDirectApiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        fetchQuotes()
        deleteItemById(id = "ff8081819782e69e0198646963eb533c")

        binding.btnUpdate.setOnClickListener {
            val updatedDevice = PutDataModel(
                id = "ff8081819782e69e0198734d10f21707",
                name = "Apple MacBook Pro 16(Updated)",
                updatedAt = "2025-08-04T04:24:10.494+00:00",
                data = Data(
                    year = 2019,
                    price = 2049.99,
                    cpuModel = "Intel Core i9",
                    hardDiskSize = "1 TB",
                    color = "silver"
                )
            )

            putData(updatedDevice.id,updatedDevice)
        }


    }



    fun fetchQuotes(){
        RetrofitClass.instance.listQuotes().enqueue(object : Callback<QuotesDataClass> {
            override fun onResponse(
                call: Call<QuotesDataClass>,
                response: Response<QuotesDataClass>
            ) {
                if (response.isSuccessful){
                    val list = response.body()
                    Log.d("Response","Response Body ${list}" )
                    if (list != null){
                        binding.tvName.setText(list.quote)
                        binding.tvAuthor.setText(list.author)
                    }
                    else{
                        Log.e("Api error ", "Response failed: ${response.errorBody().toString()}")
                    }
                }
                else {
                    Log.e("API Error", "Response failed: ${response.errorBody().toString()}")
                }
            }

            override fun onFailure(call: Call<QuotesDataClass>, t: Throwable) {
                Log.e("API Error ", "Request failed : ${t.message}")
            }
        })
    }

    fun deleteItemById(id: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
            var response = RetrofitClass.OpenApiinstance.deleteObject(id)
            if (response.isSuccessful) {
                val res = response.body()?.toString()
                val resbody = Gson().fromJson(res, DeleteApiModel::class.java)
                Log.d("Delete Api", "Success:${resbody.message} ")
                withContext(Dispatchers.Main){
                    Toast.makeText(this@DirectApiActivity, "${resbody?.message}", Toast.LENGTH_SHORT).show()
                }
            }else{

                val errorBody = response.errorBody()?.string()
                val errorbody = Gson().fromJson(errorBody, ErrorModel::class.java)
                Log.d("Delete Api", "Failed:${errorbody.error} ")
                withContext(Dispatchers.Main){
                    Toast.makeText(this@DirectApiActivity, "${errorbody?.error}", Toast.LENGTH_SHORT).show()

                }

            }
            }catch (e:Exception){
                Log.d("Delete Api", "Error:${e.message}")
                withContext(Dispatchers.Main){

                }
            }
        }
    }
    fun putData(id: String,updatedData:PutDataModel) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
            var response = RetrofitClass.OpenApiinstance.updateDevice(id,updatedData)
            if (response.isSuccessful) {
                val res = response.body()
                Log.d("Data Update:", "Success:${res?.data} ")
                withContext(Dispatchers.Main){
                    Toast.makeText(this@DirectApiActivity, "${res?.data}", Toast.LENGTH_SHORT).show()
                }
            }else{

                Log.d("Data Update:", "Failed:${response.errorBody()} ")
                withContext(Dispatchers.Main){
                    Toast.makeText(this@DirectApiActivity, "${response.errorBody()}", Toast.LENGTH_SHORT).show()

                }

            }
            }catch (e:Exception){
                Log.d("PUT API", "Error:${e.localizedMessage}")
                withContext(Dispatchers.Main){

                }
            }
        }
    }
}