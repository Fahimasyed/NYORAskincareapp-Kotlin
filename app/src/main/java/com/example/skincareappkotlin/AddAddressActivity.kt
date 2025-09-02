package com.example.skincareappkotlin

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.skincareappkotlin.databinding.ActivityAddAddressBinding
import com.example.skincareappkotlin.databinding.ActivitySelectAddressBinding
import com.example.skincareappkotlin.util.UtilObject
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import java.util.HashMap

class AddAddressActivity : AppCompatActivity() {

    lateinit var fireStore: FirebaseFirestore
    lateinit var firebaseAuth: FirebaseAuth

    lateinit var binding: ActivityAddAddressBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = Firebase.auth
        fireStore = Firebase.firestore

        UtilObject.setUpCustomToolbar(this)
        navigationOfViews()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun navigationOfViews() {

       binding.btnConfirmAddress.setOnClickListener{
           if(validateAndGetTheAddressFromUser().isNotEmpty()){
               val hashMapAddress : MutableMap<String, String> = HashMap()
               val finalAddress = validateAndGetTheAddressFromUser()

               hashMapAddress["address"]= finalAddress
               addressToFireStore(hashMapAddress)


           }
       }

    }

    private fun addressToFireStore(hashMapAddress: MutableMap<String, String>) {
        if (hashMapAddress.containsKey("address")){
            fireStore.collection("Users")
                .document(firebaseAuth.currentUser!!.uid)
                .collection("Address").add(hashMapAddress)
                .addOnCompleteListener{ task->
                    if(task.isSuccessful){
                        Toast.makeText( this,"Address Addedd", Toast.LENGTH_SHORT).show()
                        UtilObject.screenNavigation(this@AddAddressActivity,
                            CartActivity::class.java)
                        finish()
                    }

                }
        }

    }

    private fun validateAndGetTheAddressFromUser(): String {
        val name = binding.etAddName.text.toString()
        val address = binding.etAddFullAddress.text.toString()
        val city = binding.etAddCity.text.toString()
        val postalCode = binding.etAddPostalCode.text.toString()
        val phoneNumber = binding.etAddPhoneNumber.text.toString()
        var finalAddress = ""

        if (name.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (address.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (city.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()

        } else if (postalCode.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (phoneNumber.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else {
            finalAddress = "$name , $address, $city, $postalCode, $phoneNumber "
        }

        return finalAddress

    }

}



