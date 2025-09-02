package com.example.skincareappkotlin

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skincareappkotlin.Adapter.AllProductAdapter
import com.example.skincareappkotlin.Adapter.BestSellerAdapter
import com.example.skincareappkotlin.Adapter.CategoryAdapter
import com.example.skincareappkotlin.Adapter.FeaturedAdapter
import com.example.skincareappkotlin.databinding.FragmentHomeBinding
import com.example.skincareappkotlin.model.Category
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.util.UtilObject
import com.google.firebase.firestore.FirebaseFirestore


class HomeFragment : Fragment() {

    //category
    private lateinit var categoryAdapter: CategoryAdapter
    var categoryList = mutableListOf<Category>()

    //featured
    private lateinit var featuredAdapter: FeaturedAdapter
    var featuredList = mutableListOf<Products>()
    //bs
    private lateinit var bestSellerAdapter: BestSellerAdapter
    var bestsellerList = mutableListOf<Products>()



    private lateinit var firebaseFirestore: FirebaseFirestore

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {


        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = binding.root

        firebaseFirestore = FirebaseFirestore.getInstance()

        initRecyclerView()
        navigationOfViews()

        getCategoryDataFromFireStore()
        getFeaturedDataFromFireStore()
        getBestSellerDataFromFireStore()


        return view


    }

    private fun navigationOfViews() {

        binding.tvSeeAllCategories.setOnClickListener {
            UtilObject.screenNavigation(requireContext(),
                AllProductActivity::class.java)
        }
        binding.tvSeeAllFeatured.setOnClickListener {
            UtilObject.screenNavigation(requireContext(),
                AllProductActivity::class.java)
        }
        binding.tvSeeAllBestSeller.setOnClickListener {
            UtilObject.screenNavigation(requireContext(),
                AllProductActivity::class.java)
        }

    }


    private fun initRecyclerView() {
        //Category
        categoryAdapter = CategoryAdapter(requireContext(), categoryList)
        binding.rvCategories.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        binding.rvCategories.adapter = categoryAdapter

        //featured
        featuredAdapter = FeaturedAdapter(requireContext(), featuredList)
        binding.rvFeatured.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        binding.rvFeatured.adapter = featuredAdapter


        //bestseller
        bestSellerAdapter = BestSellerAdapter(requireContext(), bestsellerList)
        binding.rvBestSeller.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        binding.rvBestSeller.adapter = bestSellerAdapter

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    //cat
    private fun getCategoryDataFromFireStore() {

        firebaseFirestore.collection("Category").get().addOnCompleteListener { task ->
            if (task.isSuccessful) {

                for (document in task.result) {
                    val category = document.toObject(Category::class.java)
                    categoryList.add(category)
                    categoryAdapter.notifyItemInserted(document.data.size)
                }

            } else {

                Toast.makeText(
                    requireContext(),
                    "Error Getting Documents", Toast.LENGTH_SHORT
                ).show()
            }
        }

    }
    //fea
    private fun getFeaturedDataFromFireStore() {

        firebaseFirestore.collection("Featured").get().addOnCompleteListener { task ->
            if (task.isSuccessful) {

                for (document in task.result) {
                    val Products = document.toObject(Products::class.java)
                    featuredList.add(Products)
                    featuredAdapter.notifyItemInserted(document.data.size)
                }

            } else {

                Toast.makeText(
                    requireContext(),
                    "Error Getting Documents", Toast.LENGTH_SHORT
                ).show()
            }
        }

    }
    //bs
    private fun getBestSellerDataFromFireStore() {

        firebaseFirestore.collection("BestSeller").get().addOnCompleteListener { task ->
            if (task.isSuccessful) {

                for (document in task.result) {
                    val Products = document.toObject(Products::class.java)
                    bestsellerList.add(Products)
                    bestSellerAdapter.notifyItemInserted(document.data.size)
                }

            } else {

                Toast.makeText(
                    requireContext(),
                    "Error Getting Documents", Toast.LENGTH_SHORT
                ).show()
            }
        }

    }

}

