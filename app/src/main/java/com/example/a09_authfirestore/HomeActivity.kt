package com.example.a09_authfirestore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {

    private lateinit var txtProdutos: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)
        txtProdutos = findViewById(R.id.txtProdutos)

        btnCadastrar.setOnClickListener {

            startActivity(
                Intent(this, CadastrarProdutoActivity::class.java)
            )
        }
    }

    override fun onResume() {
        super.onResume()
        listarProdutos()
    }

    private fun listarProdutos() {

        FirebaseFirestore.getInstance()
            .collection("produtos")
            .get()
            .addOnSuccessListener { result ->

                var texto = ""

                for (document in result) {

                    val nome = document.getString("nome")
                    val preco = document.getString("preco")

                    texto += "Nome: $nome\n"
                    texto += "Preço: $preco\n\n"
                }

                txtProdutos.text = texto
            }
    }
}