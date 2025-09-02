package com.example.skincareappkotlin.util

import android.content.Context
import android.content.Intent
import android.os.Parcelable
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.skincareappkotlin.R
import java.io.Serializable

object UtilObject {
    fun screenNavigation(context: Context, destination: Class<*>?) {
        val intent = Intent(context, destination)
        context.startActivity(intent)
    }

    fun screenNavigationWithDataPassing(
        context: Context, destination: Class<*>?,
        key: String?, value: String?,
    ) {
        val intent = Intent(context, destination)
        intent.putExtra(key, value)
        context.startActivity(intent)
    }
    fun screenNavigationWithDataPassing(
        context: Context,
        destination: Class<*>?,
        key:String?,
        value:Parcelable?) {
        val intent=Intent(context,destination)

        intent.putExtra(key,value)
        context.startActivity(intent)


    }

    fun setUpCustomToolbar(activity: AppCompatActivity) {
        val toolbar = activity.findViewById<Toolbar>(R.id.toolbar_custom)
        activity.setSupportActionBar(toolbar)
        val actionBar = activity.supportActionBar

        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true)
            actionBar.title = " "
        }
        toolbar.setNavigationOnClickListener {
            activity.onBackPressedDispatcher.onBackPressed()
            activity.finish()
        }
    }

    fun screenNavigationWithDataPassingSerialize(
        context: Context,
        destination: Class<*>?,
        key: String?,
        value:Serializable?){
        val intent=Intent(context,destination)

        intent.putExtra(key,value)
        context.startActivity(intent)

    }

}