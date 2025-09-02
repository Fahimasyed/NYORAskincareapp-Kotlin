package com.example.skincareappkotlin

import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.skincareappkotlin.databinding.ActivityProductDetailBinding
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.util.UtilObject
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class ProductDetailActivity : AppCompatActivity() {

    var product : Products? = null

    lateinit var firestore: FirebaseFirestore
    lateinit var firebaseAuth: FirebaseAuth

    lateinit var binding : ActivityProductDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firestore= Firebase.firestore
        firebaseAuth=Firebase.auth

        getProductQty()
        getDataFromIntent()
        UtilObject.setUpCustomToolbar(this@ProductDetailActivity)

        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun getDataFromIntent(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            product=intent.getParcelableExtra("productDetails",Products::class.java)
        } else {
            product=intent.getParcelableExtra("productDetails")
        }

        product?.let{

            getDataFromProduct(it)
            checkRatingAndSetDescription(it)
            navigationOfViews(it)
        }

    }
    private fun  checkRatingAndSetDescription(product: Products){

        val rating = product.prodRating

        val ratingDescription = when{

            rating!!>= 4.5 -> "excellent"
            rating>= 4.0 -> "good"
            else -> {"average"}
        }
        binding.tvRatingDescription.text=ratingDescription

    }
    private fun getDataFromProduct(product: Products){
        val drawableResId = resources.getIdentifier(product.prodDrawableName,
            "drawable",packageName)

        if (drawableResId != 0){
            binding.ivProductItem.setImageResource(drawableResId)
        }

        val priceWithSymbol = getString(R.string.rupee_sign,product.prodPrice.toString())
        binding.tvProductPrice.text=priceWithSymbol

        binding.tvProductName.text=product.prodName
        binding.tvProductDescription.text=product.prodDescription
        binding.btnProductRating.text=product.prodRating.toString()
    }
    private fun getProductQty(){
        binding.btnIncreaseProductQty.setOnClickListener{

            val currentValue = binding.btnProductQty.text.toString()
            var qtyValue =currentValue.toInt()

            qtyValue++

            binding.btnProductQty.text=String.format(qtyValue.toString())
        }

        binding.btnDecreaseProductQty.setOnClickListener{
            val currentValue = binding.btnProductQty.text.toString()
            var qtyValue =currentValue.toInt()

            if (qtyValue>1){
                qtyValue--

                binding.btnProductQty.text=String.format(qtyValue.toString())
            }
        }

    }
    private fun navigationOfViews(product: Products){
        binding.btnAddToCart.setOnClickListener{
            val productQty = binding.btnProductQty.text.toString().toInt()

            val cartItem = Products(
                prodName = product.prodName,
                prodDescription = product.prodDescription,
                prodPrice = product.prodPrice,
                categoryType = product.categoryType,
                prodDrawableName = product.prodDrawableName,
                prodRating = product.prodRating,
                prodQuantity = productQty
            )
            UtilObject.screenNavigation(this@ProductDetailActivity,CartActivity::class.java)
            addProductToCart(cartItem)
        }
    }
    private fun  addProductToCart(cartItem : Products){
        var userId = firebaseAuth.currentUser?.uid

        if(userId!=null){
            firestore.collection("Users")
                .document(userId)
                .collection("Cart")
                .add(cartItem)
                .addOnSuccessListener {
                    Toast.makeText( this@ProductDetailActivity,"Item Added To Cart",
                        Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener {
                    Toast.makeText( this@ProductDetailActivity,"Failed To Add The Item",
                        Toast.LENGTH_SHORT).show()

                }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(R.menu.cart_menu,menu)

        return  super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        if(item.itemId==R.id.cart){
            UtilObject.screenNavigation(this@ProductDetailActivity,CartActivity::class.java)
        }
        return super.onOptionsItemSelected(item)
    }



}