package com.example.skincareappkotlin

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skincareappkotlin.Adapter.AllProductAdapter
import com.example.skincareappkotlin.databinding.ActivityHomeBinding
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.util.UtilObject
import com.example.skincareappkotlin.util.UtilObject.screenNavigation
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject

class HomeActivity : AppCompatActivity() {

    var isFargmentVisibile : Boolean=false
    private lateinit var allProductAdapter: AllProductAdapter
    var allProductList= mutableListOf<Products>()
     lateinit var homeFragment: HomeFragment
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        UtilObject.setUpCustomToolbar(this@HomeActivity)
        auth = Firebase.auth
        firestore = Firebase.firestore

        homeFragment = HomeFragment()
        loadFragment(homeFragment)

        initRecyclerView()
        searchFilter()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initRecyclerView() {

         allProductAdapter = AllProductAdapter(this@HomeActivity,allProductList)
        binding.rvProductSearch.layoutManager=LinearLayoutManager(this)
        binding.rvProductSearch.adapter=allProductAdapter

        setVisibilityVisibleToFragmentHomeContainer()
        setVisibilityGoneToActivityRvProduct()
    }



    private fun setVisibilityVisibleToFragmentHomeContainer() {
        binding.containerHome.visibility=View.VISIBLE
        isFargmentVisibile=true
    }

    private fun setVisibilityGoneToActivityRvProduct() {
        binding.rvProductSearch.visibility=View.GONE
        isFargmentVisibile=false
    }
    private fun setVisibilityGoneToFragmentHomeContainer() {
        binding.containerHome.visibility=View.GONE
        isFargmentVisibile=true
    }

    private fun setVisibilityVisibleToActivityRvProduct() {
        binding.rvProductSearch.visibility=View.VISIBLE
        isFargmentVisibile=false
    }



    private fun searchFilter()
     {
         binding.ivSearchIcon.setOnClickListener{
             val searchQuery=binding.etProductSearchBox.text.toString()
             searchProduct(searchQuery)

         }
     }

    private fun searchProduct(searchedText: String) {
        if(searchedText.isNotEmpty()){
            allProductList.clear()

             firestore.collection("AllProduct")
                 .whereGreaterThanOrEqualTo("prodName",searchedText).get()
                 .addOnCompleteListener{task->

                     if(task.isSuccessful){
                         for (document in task.result){
                             val allProducts : Products=document.toObject(Products::class.java)
                             allProductList.add(allProducts)
                             setVisibilityVisibleToActivityRvProduct()
                             setVisibilityGoneToFragmentHomeContainer()

                             allProductAdapter.notifyDataSetChanged()


                         }
                     } else{
                         Toast.makeText( this@HomeActivity,
                             "product could not be found", Toast.LENGTH_SHORT).show()
                     }

                 }
        }

    }




    private fun loadFragment(fragment: Fragment) {

        val transaction: FragmentTransaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.container_home, fragment)
        transaction.commit()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(R.menu.main_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_log_out) {

            auth.signOut()
            Toast.makeText( this@HomeActivity,"Logged Out", Toast.LENGTH_SHORT).show()
            screenNavigation(this@HomeActivity,
                WelcomeActivity::class.java)
            finish()

        } else if(item.itemId==R.id.action_go_to_cart){
            screenNavigation(this,CartActivity::class.java)
        }
        return super.onOptionsItemSelected(item)
    }


}


