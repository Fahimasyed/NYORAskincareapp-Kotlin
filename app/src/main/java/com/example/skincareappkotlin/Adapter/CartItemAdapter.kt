package com.example.skincareappkotlin.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.skincareappkotlin.R
import com.example.skincareappkotlin.databinding.RvCartItemRowBinding
import com.example.skincareappkotlin.model.Products
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class CartItemAdapter(
    var context: Context,
    private val cartItemList: MutableList<Products>,
    private val firebaseAuth: FirebaseAuth,
    private val fireStore: FirebaseFirestore,
    private val itemRemoved: CartItemViewHolder.ItemRemoved
) : RecyclerView.Adapter<CartItemAdapter.CartItemViewHolder>() {

    class CartItemViewHolder(val binding: RvCartItemRowBinding)
        : RecyclerView.ViewHolder(binding.root) {
        interface ItemRemoved {
            fun onItemRemoved(itemList: List<Products>)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartItemViewHolder {

        val binding = RvCartItemRowBinding.inflate(
            LayoutInflater.from(parent.context), parent,
            false)

        return CartItemViewHolder(binding)
    }

    override fun getItemCount(): Int {

        return cartItemList.size
    }

    override fun onBindViewHolder(holder: CartItemViewHolder, position: Int) {

        val cartItem = cartItemList[position]
        val drawableResId = context.resources.getIdentifier(cartItem.prodDrawableName,
            "drawable", context.packageName)

        holder.binding.ivCartItemProduct.setImageResource(drawableResId)

        holder.binding.tvCartProductQty.text = "Qty: ${cartItem.prodQuantity}"

        holder.binding.tvCartProductName.text = cartItem.prodName

        val priceWithSymbol = holder.itemView.context.getString(
            R.string.rupee_sign,
            cartItem.prodPrice.toString())

        holder.binding.tvCartProductPrice.text = priceWithSymbol

        val totalAmountOfProduct = cartItem.prodQuantity?.let { quantity ->
            cartItem.prodPrice?.let { price ->
                quantity.toDouble() * price
            }
        } ?: 0.0

        holder.binding.tvCartProductTotal.text = "Total $totalAmountOfProduct"

        holder.binding.tvCartProductItemRemove.setOnClickListener {

            val userId = firebaseAuth.currentUser!!.uid

            val productId = cartItem.documentId

            fireStore.collection("Users")
                .document(userId)
                .collection("Cart")
                .document(productId!!)
                .delete()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {

                        cartItemList.removeAt(holder.adapterPosition)
                        notifyItemRemoved(holder.adapterPosition)
                        itemRemoved.onItemRemoved(cartItemList)
                        Toast.makeText(context, "Product Removed!", Toast.LENGTH_SHORT).show()

                    } else {

                        Toast.makeText(context, "Failed to remove the product!", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
        }
    }
}