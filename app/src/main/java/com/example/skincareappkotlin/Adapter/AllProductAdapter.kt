package com.example.skincareappkotlin.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.skincareappkotlin.HomeActivity
import com.example.skincareappkotlin.ProductDetailActivity
import com.example.skincareappkotlin.R
import com.example.skincareappkotlin.databinding.RvProductSearchItemRowBinding
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.util.UtilObject

class AllProductAdapter(var context: Context,
                        var allProductsList: List<Products>)

    :RecyclerView.Adapter<AllProductAdapter.AllProductViewHolder>() {


    class AllProductViewHolder(var binding: RvProductSearchItemRowBinding) :
        RecyclerView.ViewHolder(binding.root) {

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AllProductViewHolder {

        val binding: RvProductSearchItemRowBinding = RvProductSearchItemRowBinding.inflate(
            LayoutInflater.from(context), parent, false
        )

        return AllProductViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return allProductsList.size
    }

    override fun onBindViewHolder(holder: AllProductViewHolder, position: Int) {
        val allProducts = allProductsList[position]

        holder.binding.tvProductName.text = allProducts.prodName

        val strPrice = allProducts.prodPrice.toString()

        val pricewithSymbol = holder.itemView.context.getString(R.string.rupee_sign, strPrice)

        holder.binding.tvProductPrice.text = pricewithSymbol

        if (context !is HomeActivity) {
            val drawableRes = context.resources.getIdentifier(
                allProducts.prodDrawableName,
                "drawable", context.packageName
            )

            holder.binding.ivProductImage.setImageResource(drawableRes)
        } else {
            holder.binding.ivProductImage.visibility = View.GONE
        }

        holder.binding.cvAllProductItemRow.setOnClickListener{
            UtilObject.screenNavigationWithDataPassing(context,
                ProductDetailActivity::class.java,
                "productDetails", allProducts)

        }
    }

}