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

class FeaturedAdapter(var context: Context,
                      private var featuredList: MutableList<Products>)
    : RecyclerView.Adapter<FeaturedAdapter.FeaturedViewHolder>(){

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeaturedViewHolder {

        val view: View = LayoutInflater.from(context)
            .inflate(R.layout.rv_featured_row_item,parent, false)
        return FeaturedViewHolder(view)
    }



    override fun onBindViewHolder(holder: FeaturedViewHolder, position: Int) {
        val featured = featuredList[position]
        val drawableRes=context.resources.getIdentifier(featured.prodDrawableName
            ,"drawable",context.packageName)
        holder.featuredImage.setImageResource(drawableRes)

        val strPrice = featured.prodPrice.toString()
        val priceWithSymbol = holder.itemView.context.getString(R.string.rupee_sign,strPrice)

        holder.featuredprodPrice.text=priceWithSymbol
        holder.featuredprodName.text=featured.prodName

        holder.flFeatured.setOnClickListener {
            UtilObject.screenNavigationWithDataPassing(context,
                ProductDetailActivity::class.java,
                "productDetails",featured)
        }
    }
    override fun getItemCount(): Int {
        return featuredList.size
    }
    class FeaturedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){

        val flFeatured : FrameLayout = itemView.findViewById(R.id.fl_featured_row_item)
        val featuredImage : ImageView = itemView.findViewById(R.id.iv_featured)
        val featuredprodPrice: TextView = itemView.findViewById(R.id.tv_featured_prod_price)
        val featuredprodName: TextView =itemView.findViewById(R.id.tv_featured_prod_name)

    }


}