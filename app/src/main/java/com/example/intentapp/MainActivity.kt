package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivityLifeCycle"
    private lateinit var binding: ActivityMainBinding

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_PHONE = "extra_phone"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            btnToSecondActivity.setOnClickListener {
                val intentToSecondActivity = Intent(this@MainActivity, SecondActivity::class.java)
                intentToSecondActivity.putExtra(EXTRA_NAME, editUsername.text.toString())
                intentToSecondActivity.putExtra(EXTRA_EMAIL, editEmail.text.toString())
                intentToSecondActivity.putExtra(EXTRA_PHONE, editPhone.text.toString())
                startActivity(intentToSecondActivity)
            }

            buttonLogin.setOnClickListener {
                val intentToThirdActivity = Intent(this@MainActivity, ThirdActivity::class.java)
                startActivity(intentToThirdActivity)
            }
        }

        Log.d(TAG, "onCreate: dipanggil")
    }
}
