package com.example.escouter

import android.graphics.Paint
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView
import com.example.loginescouter.R

class MainActivity : AppCompatActivity() {

    private lateinit var etEmail: TextInputEditText
    private lateinit var etSenha: TextInputEditText
    private lateinit var btnEntrar: MaterialButton
    private lateinit var tvEsqueceuSenha: TextView
    private lateinit var tvCriarConta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etEmail = findViewById(R.id.etEmail)
        etSenha = findViewById(R.id.etSenha)
        btnEntrar = findViewById(R.id.btnEntrar)
        tvEsqueceuSenha = findViewById(R.id.tvEsqueceuSenha)
        tvCriarConta = findViewById(R.id.tvCriarConta)

        tvEsqueceuSenha.paintFlags = tvEsqueceuSenha.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        tvCriarConta.paintFlags = tvCriarConta.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        btnEntrar.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val senha = etSenha.text.toString().trim()

            when {
                email.isEmpty() -> {
                    Toast.makeText(this, "Informe seu email", Toast.LENGTH_SHORT).show()
                }
                senha.isEmpty() -> {
                    Toast.makeText(this, "Informe sua senha", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this, "Entrando...", Toast.LENGTH_SHORT).show()
                }
            }
        }

        tvEsqueceuSenha.setOnClickListener {
            Toast.makeText(this, "Esqueceu sua senha", Toast.LENGTH_SHORT).show()
        }

        tvCriarConta.setOnClickListener {
            Toast.makeText(this, "Criar uma conta", Toast.LENGTH_SHORT).show()
        }
    }
}