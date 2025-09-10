package com.example.intentapp

import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.MainActivity.Companion.EXTRA_EMAIL
import com.example.intentapp.MainActivity.Companion.EXTRA_NAME
import com.example.intentapp.MainActivity.Companion.EXTRA_PHONE
import com.example.intentapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME) ?: "Username"
        val email = intent.getStringExtra(EXTRA_EMAIL) ?: "email"
        val phone = intent.getStringExtra(EXTRA_PHONE) ?: "phone"

        val blueColor = Color.parseColor("#3D5AFE")

        binding.txtName.text = buildColoredText("Welcome $name", name, blueColor)
        binding.txtEmail.text = buildColoredText("Your $email has been activated",  email, blueColor)
        binding.txtPhone.text = buildColoredText("Your $phone has been registered", phone, blueColor)
    }

    private fun buildColoredText(fullText: String, targetWord: String, color: Int): SpannableString {
        val spannable = SpannableString(fullText)
        val start = fullText.indexOf(targetWord)
        val end = start + targetWord.length
        if (start >= 0) {
            spannable.setSpan(ForegroundColorSpan(color), start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        return spannable
    }
}
