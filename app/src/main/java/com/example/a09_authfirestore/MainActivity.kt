package com.example.a09_authfirestore

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.firebase.ui.auth.AuthUI
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private val signInLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {

                startActivity(
                    Intent(this, HomeActivity::class.java)
                )

                finish()

            } else {

                finish()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val user = FirebaseAuth.getInstance().currentUser

        if (user != null) {

            startActivity(
                Intent(this, HomeActivity::class.java)
            )

            finish()

        } else {

            abrirLogin()
        }
    }

    private fun abrirLogin() {

        val providers = arrayListOf(

            AuthUI.IdpConfig.EmailBuilder().build()

        )

        val intent = AuthUI.getInstance()
            .createSignInIntentBuilder()
            .setAvailableProviders(providers)
            .setTheme(com.firebase.ui.auth.R.style.FirebaseUI)
            .setIsSmartLockEnabled(false)
            .build()

        signInLauncher.launch(intent)
    }
}