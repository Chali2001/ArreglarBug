package com.chali.examen3

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chali.examen3.api.RetrofitClient
import com.chali.examen3.models.LoginRequest
import com.chali.examen3.models.Usuari
import kotlinx.coroutines.launch

class LoginViewModel: ViewModel(){
    private val _user = MutableLiveData<Usuari>()
    val usuari: LiveData<Usuari> = _user

    fun login(loginRequest: LoginRequest) {
          viewModelScope.launch{
              try {
                  val response = RetrofitClient.getAPi().login(loginRequest)
                  Log.i("API", "SUUU")
                  if (response.isSuccessful){
                      Log.i("API","$response")
                      _user.postValue(response.body())
                  }
              } catch (e: Exception) {
                  Log.e("ada", "${e.message}")
              }
        }
    }
}