package com.example.skincareappkotlin

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.skincareappkotlin.databinding.ActivityLoginBinding
import com.example.skincareappkotlin.databinding.ActivitySignupBinding
import com.example.skincareappkotlin.util.UtilObject
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class SignupActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = Firebase.auth

        navigationOfViews()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main))
        { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun navigationOfViews() {


        binding.btnSignUp.setOnClickListener {
            signUpValidation()
        }

            binding.tvLogin.setOnClickListener {
                UtilObject.screenNavigation(
                    this@SignupActivity,LoginActivity::class.java
                )
            }

    }

    private fun signUpValidation() {

        val userName = binding.etNameSignUp.text.toString().trim()
        val userEmail = binding.etEmailSignUp.text.toString().trim()
        val userPassword = binding.etPasswordSignUp.text.toString().trim()

        if (userName.isEmpty() && userEmail.isEmpty() && userPassword.isEmpty()) {

            Toast.makeText( this, "Please fill all the details" , Toast.LENGTH_SHORT).show()

        } else  if(userName.isEmpty()) {
            Toast.makeText(
                baseContext,
                "Please enter the name",
                Toast.LENGTH_SHORT
            ).show()
        }
        else if(userEmail.isEmpty()) {
            Toast.makeText(
                baseContext,
                "Please enter the email",
                Toast.LENGTH_SHORT
            ).show()
        }
        else if(userPassword.isEmpty()) {
            Toast.makeText(
                baseContext,
                "Please enter the password",
                Toast.LENGTH_SHORT
            ).show()
        }
        else if(!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()){


            Toast.makeText( this, "Please enter valid email" , Toast.LENGTH_SHORT).show()
        }
        else if(userPassword.length<6){



            Toast.makeText( this, "Please enter at least 6 characters" ,
                Toast.LENGTH_SHORT).show()
        }
        else{
            auth.createUserWithEmailAndPassword(userEmail,userPassword)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(
                            baseContext,
                            "Registered Successfully",
                            Toast.LENGTH_SHORT,
                        ).show()

                        UtilObject.screenNavigation(this@SignupActivity,
                            HomeActivity::class.java)


                    } else {

                        Toast.makeText(
                            baseContext,
                            "Authentication failed.",
                            Toast.LENGTH_SHORT,
                        ).show()

                    }
                }
        }

    }


}
