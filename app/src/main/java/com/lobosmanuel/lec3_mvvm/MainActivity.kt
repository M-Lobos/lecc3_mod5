package com.lobosmanuel.lec3_mvvm


import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.lobosmanuel.lec3_mvvm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), ToastCallBack {

    private var binding : ActivityMainBinding? = null
    private var viewModel: LoginViewModel? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        viewModel = ViewModelProvider(this).get(LoginViewModel::class.java)

        binding?.viewModel = viewModel
        binding?.lifecycleOwner = this

        viewModel?.callBack = this
    }

    override fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}