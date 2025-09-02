package com.example.skincareappkotlin

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skincareappkotlin.Adapter.SelectAddressAdapter
import com.example.skincareappkotlin.databinding.ActivitySelectAddressBinding
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.model.SelectedAddress
import com.example.skincareappkotlin.util.UtilObject
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject
import java.io.Serializable

class SelectAddressActivity : AppCompatActivity() {

    private var firebaseAuth: FirebaseAuth? = null
    private var firestore: FirebaseFirestore? = null
    private var selectAddressAdapter: SelectAddressAdapter? = null
    private var addressList: MutableList<SelectedAddress>? = null

    var fireStoreProductList: MutableList<Products>? = null
    lateinit var binding: ActivitySelectAddressBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firestore = Firebase.firestore
        firebaseAuth = Firebase.auth

        getProductListFromCartActivity()

        initRecyclerView()
        navigationOfViews()
        getAddressFromFireStore()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun getAddressFromFireStore() {
        firestore?.collection("Users")
            ?.document(firebaseAuth?.currentUser!!.uid)?.collection("Address")?.get()!!
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val newAddressList = mutableListOf<SelectedAddress>()
                    for (documentSnapshot in task.result) {
                        val showAddress = documentSnapshot.toObject(SelectedAddress::class.java)
                        newAddressList.add(showAddress)
                    }
                    if (newAddressList.isNotEmpty()) {
                        newAddressList.last().isSelected = true
                    }
                    addressList?.clear()
                    addressList?.addAll(newAddressList)
                    selectAddressAdapter?.notifyDataSetChanged()
                }

            }
    }

    private fun navigationOfViews() {
        binding.btnAddAddress.setOnClickListener {
            UtilObject.screenNavigation(
                this@SelectAddressActivity,
                AddAddressActivity::class.java
            )
            finish()
        }

        binding.btnContinuePayment.setOnClickListener {

            if (fireStoreProductList != null && fireStoreProductList!!.isNotEmpty()) {
                val selectedAddress = selectAddressAdapter?.getSelectedAddress()

                if (selectedAddress != null) {
                    val intent = Intent(this, PaymentActivity::class.java)
                    intent.putExtra("selectedAddress", selectedAddress)
                    intent.putExtra("fireStoreProductList", fireStoreProductList as Serializable)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Please Select An Address", Toast.LENGTH_SHORT).show()
                }


            }
        }

    }

    private fun initRecyclerView() {
        addressList = ArrayList()
        binding.rvAddress.layoutManager = LinearLayoutManager(this)
        selectAddressAdapter = SelectAddressAdapter(
            this@SelectAddressActivity,
            addressList as ArrayList<SelectedAddress>
        )
        binding.rvAddress.adapter = selectAddressAdapter
    }

    private fun getProductListFromCartActivity() {
        fireStoreProductList = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("fireStoreProductList", ArrayList::class.java)?.let { it ->
                (it as? ArrayList<*>)?.filterIsInstance<Products>()?.let {
                    ArrayList(it)
                }
            }

        } else {
            intent.getSerializableExtra("fireStoreProductList")?.let { it ->
                (it as? ArrayList<*>)?.filterIsInstance<Products>()?.let {
                    ArrayList(it)
                }
            }
        }
    }


}


