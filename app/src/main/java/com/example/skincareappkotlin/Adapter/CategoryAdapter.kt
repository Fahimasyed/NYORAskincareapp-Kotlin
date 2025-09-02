package com.example.skincareappkotlin.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.skincareappkotlin.AllProductActivity
import com.example.skincareappkotlin.R
import com.example.skincareappkotlin.model.Category
import com.example.skincareappkotlin.util.UtilObject

class CategoryAdapter (var context: Context,
                       private var categoryList: MutableList<Category>)
    : RecyclerView.Adapter <CategoryAdapter.CategoryViewHolder>()


{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {

        val view = LayoutInflater.from(parent.context).inflate(R.layout.rv_category_row_item,
            parent, false)
        return CategoryViewHolder(view)


    }


    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {

        val category= categoryList[position]

        val drawableRes = context.resources.getIdentifier(category.drawableName,
            "drawable", context.packageName)

        holder.categoryImage.setImageResource(drawableRes)

        holder.categoryImage.setOnClickListener{

            UtilObject.screenNavigationWithDataPassing(context,
                AllProductActivity::class.java,
                "categoryType",category.categoryType)
        }


}
    override fun getItemCount(): Int {

        return categoryList.size
    }
    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val categoryImage: ImageView = itemView.findViewById(R.id.iv_category)

    }

}
