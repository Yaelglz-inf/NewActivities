package com.example.actividades

import android.os.Parcelable
import android.os.Parcel

@Parcelize

class Heroe(val nombre: String, val nivel: Int ): Parcelable {

    override fun  describeContents(): Int = 0
    override fun writeToParcel(dest: Parcel, flags:Int){

        dest.writeString(nombre)
        dest.writeInt(nivel)




    }
    companion object CREATOR : Parcelable.Creator<Heroe>{


        override fun createFromParcel(parcel: Parcel): Heroe = Heroe(

            parcel.readString() ?: "",
            parcel.readInt()


        )

        override fun newArray(size: Int): Array<Heroe?> = arrayOfNulls(size)




    }


}