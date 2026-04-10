package com.example.applogin

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.applogin.model.Usuario
import com.example.applogin.network.ApiClient
import com.example.applogin.service.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class Cadastro : AppCompatActivity() {

    val apiService = ApiClient.instance
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var nome = findViewById<EditText>(R.id.editTextNome)
        var CPF = findViewById<EditText>(R.id.editTextCPF)
        var email = findViewById<EditText>(R.id.editTextEmail)
        var telefone = findViewById<EditText>(R.id.editTextPhone)
        var senha1 = findViewById<EditText>(R.id.editTextSenha1)
        var senha2 = findViewById<EditText>(R.id.editTextSenha2)
        var btncadastro = findViewById<Button>(R.id.button)



        btncadastro.setOnClickListener {

            var usuario = Usuario(
                nome = nome.text.toString(),
                CPF = CPF.text.toString(),
                email = email.text.toString(),
                telefone = telefone.text.toString(),
                senha1 = senha1.text.toString(),
                senha2 = senha2.text.toString(),
            )

            cadastroUsuario(usuario)
        }

        }
    fun cadastroUsuario(usuario: Usuario) {
        apiService.cadastrarUsuario(usuario).enqueue(
            object : Callback<Usuario> {
                override fun onResponse(
                    call: Call<Usuario?>,
                    response: Response<Usuario?>
                ) {
                    if(response.isSuccessful){
                        println(Toast.makeText(this@Cadastro, "Cadastro realizado com sucesso", Toast.LENGTH_LONG))
                    }
                }

                override fun onFailure(
                    call: Call<Usuario?>,
                    t: Throwable
                ) {
                    println(Toast.makeText(this@Cadastro, t.message, Toast.LENGTH_LONG))
                }
            })

    }

    }





