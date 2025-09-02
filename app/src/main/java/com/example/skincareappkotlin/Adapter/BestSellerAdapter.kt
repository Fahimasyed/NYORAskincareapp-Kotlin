package com.example.skincareappkotlin.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.skincareappkotlin.ProductDetailActivity
import com.example.skincareappkotlin.R
import com.example.skincareappkotlin.model.Products
import com.example.skincareappkotlin.util.UtilObject

class BestSellerAdapter(var context: Context,
                        private var bestsellerList: MutableList<Products>)
    : RecyclerView.Adapter<BestSellerAdapter.BestSellerViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BestSellerViewHolder {

        val view: View = LayoutInflater.from(context)
            .inflate(R.layout.rv_bestseller_row_item,parent, false)
        return BestSellerViewHolder(view)
    }




    override fun onBindViewHolder(holder: BestSellerViewHolder, position: Int) {
        val bestseller = bestsellerList[position]
        val drawableRes=context.resources.getIdentifier(bestseller.prodDrawableName
            ,"drawable",context.packageName)
        holder.bestsellerImage.setImageResource(drawableRes)

        val strPrice = bestseller.prodPrice.toString()
        val priceWithSymbol = holder.itemView.context.getString(R.string.rupee_sign,strPrice)

        holder.bestsellerprodPrice.text=priceWithSymbol
        holder.bestsellerprodName.text=bestseller.prodName

        holder.flBestSeller.setOnClickListener {
            UtilObject.screenNavigationWithDataPassing(context,ProductDetailActivity::class.java
            ,"productDetails",bestseller)
        }
    }
    override fun getItemCount(): Int {
        return bestsellerList.size
    }
    class BestSellerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){

        val flBestSeller : FrameLayout = itemView.findViewById(R.id.fl_bestseller_row_item)
        val bestsellerImage : ImageView = itemView.findViewById(R.id.iv_bestseller)
        val bestsellerprodPrice: TextView = itemView.findViewById(R.id.tv_bestseller_prod_price)
        val bestsellerprodName: TextView =itemView.findViewById(R.id.tv_bestseller_prod_name)


    }
}