package com.example.apptaypejhoseph.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.apptaypejhoseph.retrofit.ClienteRetrofit
import com.example.apptaypejhoseph.retrofit.model.Photo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FotosViewModel : ViewModel() {

    val listaFotos = MutableLiveData<List<Photo>>()
    val mensajeError = MutableLiveData<String>()

    fun cargarFotos() {
        ClienteRetrofit.photoServicio.obtenerFotos()
            .enqueue(object : Callback<List<Photo>> {
                override fun onResponse(
                    call: Call<List<Photo>>,
                    response: Response<List<Photo>>
                ) {
                    val todas = response.body() ?: emptyList()
                    // Filtrar id entre 120 y 370
                    listaFotos.value = todas.filter { it.id in 120..370 }
                }
                override fun onFailure(call: Call<List<Photo>>, t: Throwable) {
                    mensajeError.value = t.message
                }
            })
    }
}