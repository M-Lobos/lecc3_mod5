package com.lobosmanuel.lec3_mvvm

import android.util.Patterns


class User (private val email : String?, private val password: String?) {

    /**
    * getEmail controla el cómo se devuelve el email
    * @param   email como string
    * @return  retorna un String con el correo, o un string vacio si email es null
    * */
    fun getEmail(): String{
        return email ?: ""
    }

    /**
     * getPassword() controla el cómo se devuelve el email
     * @param   email como string
     * @return  retorna un String con el correo, o un string vacio si email es null
     * */
    fun getPassword(): String{
        return password ?: ""
    }

    /**
     * Validación para el formato del email
     * usa Patterns.EMAIL_ADDRESS.matcher().matches() [utilidad de Android]
     * @param email
     * @return true si el el formato es válido, false, si no
     * */
    val isEmailValid: Boolean
        get() = !email.isNullOrEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()

    /**
     * Validación para la contraseña, caracteres > 5
     * usa Patterns.EMAIL_ADDRESS.matcher().matches() [utilidad de Android]
     * @param getPassword con método lenght
     * @return true si tiene más de 5 caracteres, false, si no
     * */
    val isPasswordLengthGraterThanFive: Boolean
        get() = getPassword().length > 5


}