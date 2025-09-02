package com.example.skincareappkotlin

import android.os.Bundle
import android.view.Menu
import android.widget.GridLayout
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.room.util.query
import com.example.skincareappkotlin.Adapter.AllProductAdapter
import com.example.skincareappkotlin.databinding.ActivityAllProductBinding
import com.example.skincareappkotlin.databinding.ActivityHomeBinding
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.util.UtilObject
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject

class AllProductActivity : AppCompatActivity() {

    private lateinit var allProductAdapter: AllProductAdapter
    var allProductsList = mutableListOf<Products>()
    private lateinit var firestore: FirebaseFirestore

    lateinit var binding: ActivityAllProductBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding=ActivityAllProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val categoryType = intent.getStringExtra("categoryType")

        firestore = Firebase.firestore

        UtilObject.setUpCustomToolbar(this@AllProductActivity)

        initRecyclerView()
        getDataFromAllProducts(categoryType)


        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun getDataFromAllProducts(categoryType: String?) {
        if (categoryType.isNullOrEmpty()) {

            firestore.collection("AllProduct").get().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    for (document in task.result) {
                        val allProducts: Products = document.toObject(Products::class.java)
                        allProductsList.add(allProducts)
                        allProductAdapter.notifyItemInserted(document.data.size)
                    }
                } else {
                    Toast.makeText(
                        this@AllProductActivity, "Error Something Wrong",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            }
        } else if (categoryType == "The Ordinary") {
            firestore.collection("AllProduct")
                .whereEqualTo("categoryType", "The Ordinary")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts: Products = document.toObject(Products::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }


                }
        } else if (categoryType == "CeraVe") {
            firestore.collection("AllProduct")
                .whereEqualTo("categoryType", "CeraVe")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts: Products = document.toObject(Products::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }


                }
        } else if (categoryType == "Simple") {
            firestore.collection("AllProduct")
                .whereEqualTo("categoryType", "Simple")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts: Products = document.toObject(Products::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }


                }
        } else if (categoryType == "Neutrogena") {
            firestore.collection("AllProduct")
                .whereEqualTo("categoryType", "Neutrogena")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts: Products = document.toObject(Products::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }


                }
        }
    }
    private fun initRecyclerView()
    {
        allProductAdapter= AllProductAdapter(this@AllProductActivity,allProductsList)
        binding.rvAllProduct.layoutManager=GridLayoutManager(this@AllProductActivity,2)
        binding.rvAllProduct.adapter= allProductAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.search_menu, menu)
        val menuItem = menu.findItem(R.id.action_search)
        val searchView = menuItem.actionView as SearchView

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {

                searchProduct(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return false
            }
        })

        return super.onCreateOptionsMenu(menu)
    }

    private fun searchProduct(query : String?) {
        if (query!=null){
            val uniqueProducts = mutableListOf<Products>()
            firestore.collection("AllProduct")
                .whereGreaterThanOrEqualTo("prodName",query)
                .get()
                .addOnCompleteListener {
                    if(it.isSuccessful){
                        for (document in it.result){
                            var allProducts : Products= document.toObject(Products::class.java)
                            allProductsList.clear()
                            uniqueProducts.add(allProducts)
                            allProductsList.addAll(uniqueProducts)
                            allProductAdapter.notifyDataSetChanged()
                        }
                    }
                    else
                    {
                        Toast.makeText( this,"Error Something Went Wrong!!",
                            Toast.LENGTH_SHORT).show()
                    }
                }

           }
    }
}