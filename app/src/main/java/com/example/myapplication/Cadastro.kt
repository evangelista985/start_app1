package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Cadastro : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnCadastrando = findViewById<Button>(R.id.btnCadastro)
        val nameText = findViewById<EditText>(R.id.textName)
        val emailText = findViewById<EditText>(R.id.textEmail)
        val passText = findViewById<EditText>(R.id.textSenha)
        val confPassText = findViewById<EditText>(R.id.textConfirmarSenha)

        val emailTxt = emailText.text.toString()

        btnCadastrando.setOnClickListener {
            val emailTxt = emailText.text.toString()

            if (nameText.text.isEmpty() || emailText.text.isEmpty() || passText.text.isEmpty() || confPassText.text.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_LONG).show()
            } else if(passText.text.toString() != confPassText.text.toString()) {
                Toast.makeText(this, "Coloque senhas iguais", Toast.LENGTH_LONG).show()
            } else if(!emailTxt.contains('@') ){

                Toast.makeText(this, "Insira um e-mail válido", Toast.LENGTH_LONG).show()
            }

            else {
                val intent = Intent (this, MainActivity::class.java)
                startActivity(intent)

                Toast.makeText(this, "Cadastro realizado com sucesso", Toast.LENGTH_LONG).show()
            }

        }
    }
}