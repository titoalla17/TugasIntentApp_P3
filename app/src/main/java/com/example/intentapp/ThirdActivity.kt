package com.example.intentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.MainActivity.Companion.EXTRA_NAME
import com.example.intentapp.databinding.ActivityThirdBinding

class ThirdActivity : AppCompatActivity() {
    private lateinit var binding: ActivityThirdBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            btnToSecondActivity.setOnClickListener {
                val intentToSecondActivity = Intent(this@ThirdActivity, SecondActivity::class.java)
                intentToSecondActivity.putExtra(EXTRA_NAME, editUsername.text.toString())
                startActivity(intentToSecondActivity)

                val resultIntent = Intent().apply {
                    putExtra(EXTRA_NAME, editUsername.text.toString())
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }

            buttonAction.setOnClickListener {
                val intentToMainActivity = Intent(this@ThirdActivity, MainActivity::class.java)
                startActivity(intentToMainActivity)
            }
        }
    }
}
