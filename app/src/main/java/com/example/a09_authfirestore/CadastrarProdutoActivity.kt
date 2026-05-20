package com.example.a09_authfirestore

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class CadastrarProdutoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val edtNome = findViewById<EditText>(R.id.edtNome)
        val edtPreco = findViewById<EditText>(R.id.edtPreco)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        btnSalvar.setOnClickListener {

            val produto = hashMapOf(
                "nome" to edtNome.text.toString(),
                "preco" to edtPreco.text.toString()
            )

            FirebaseFirestore.getInstance()
                .collection("produtos")
                .add(produto)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Produto salvo",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
        }
    }
}