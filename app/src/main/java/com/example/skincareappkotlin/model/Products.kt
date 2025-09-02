package com.example.skincareappkotlin.model

import android.os.Parcel
import android.os.Parcelable

data class Products(
    var documentId: String? = null,
    var prodName:  String?= null,
    var prodDescription: String? = null,
    var prodDrawableName: String?= null,
    var categoryType: String?= null,
    var prodPrice : Int? = null,
    var prodQuantity: Int?= null,
    var prodRating : Float?= null,

): Parcelable{

    constructor(parcel: Parcel): this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader)as? Int,
        parcel.readValue(Int::class.java.classLoader)as? Int,
        parcel.readValue(Int::class.java.classLoader)as? Float,
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(documentId)
        parcel.writeString(prodName)
        parcel.writeString(prodDescription)
        parcel.writeString(prodDrawableName)
        parcel.writeString(categoryType)
        parcel.writeValue(prodPrice)
        parcel.writeValue(prodQuantity)
        parcel.writeValue(prodRating)

    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Products> {

        override fun createFromParcel(parcel: Parcel): Products {
            return Products(parcel)
        }

        override fun newArray(size: Int): Array<Products?> {
            return arrayOfNulls(size)
        }
    }
}
