package com.lobosmanuel.lec3_mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/*
* ToastCallBack es una interfaz que muestra mensajes Toast desde el ViewModel
* La vista (Acitivy o Fragment) implementará esta interfaz
* */

interface ToastCallBack {
    fun showToast(message: String)
}

// la clase LoginViewModel hereda de ViewModel(), y la interfaz TOastCallBAck
class LoginViewModel: ViewModel(), ToastCallBack{

    /*
    * LiveData que almacenan email y password
    * MutableLiveData pueden cambiar su valor
    * Noticifica automáticamente a la vista cuando cambien.
    * */

    var email = MutableLiveData<String?>()
    var password = MutableLiveData<String?>()

    /*
    * LiveData que muestar menesajes de error en la vista
    * Ademas comunican errores al usuario en cuanto al mail y al password
    * Un liveData que guarda el usaurio válido
    * */

    var emailError = MutableLiveData<String?>()
    var passwordError = MutableLiveData<String?>()

    private var userMutableLiveData: MutableLiveData<User>?

    init {
        userMutableLiveData = MutableLiveData()
    }

    var callBack : ToastCallBack? = null

    /** onSingInClicked() crea Objeto User con los valores actuales que posee
     * se controlan errores haciendo null los values
     * se controla que los valores sean válidos y no vacios
     * @param email         se extrae valor con métopdo .value
     * @param password      se extrae valor con métopdo .value
     * si todo es válido, guarda el usuario en el LiveData
     * */
    fun onSingInClicked(){

        emailError.value = null
        passwordError.value = null

        val user = User(email.value, password.value)

        if(email.value == null || email.value!!.isEmpty()){
            emailError.value = "Ingrese dirección de email"
        }

        if(!user.isEmailValid){
            emailError.value = "Ingrese un correo válido "
        }

        if(password.value == null || password.value!!.isEmpty()){
            passwordError.value = "Ingrese contarsena "
        }

        if(!user.isPasswordLengthGraterThanFive){
            passwordError.value ="Su contraseña debe tener más de 5 caracteres"
            return
        }

        userMutableLiveData!!.value = user
        showToast("Datos válidos")

        //limpia variables
        email.value = null
        password.value = null
    }

    val user: LiveData<User>
        get(){
            if(userMutableLiveData == null){
                userMutableLiveData = MutableLiveData()
            }
            return userMutableLiveData!!
        }

    override fun showToast(message: String) {
        TODO("Not yet implemented")
    }
}