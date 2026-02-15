package com.mohe.dialogmoqfa17

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.dialong.view.*
import kotlinx.android.synthetic.main.item.view.*

class Customadapter(context: Context, private val objects: ArrayList<out String>,private val agee: ArrayList<out Int>,private val va: ArrayList<out String>,private val aa: ArrayList<out String>,private val faseeel: ArrayList<out String>) :
    ArrayAdapter<String>(context, R.layout.item, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        var l:LayoutInflater=LayoutInflater.from(context)
        val costom:View=l.inflate(R.layout.item,parent,false)

        costom.Tname.text=objects[position]
        costom.Tage.text= agee[position].toString()
        costom.Tv.text= va[position]
        costom.Ta.text= aa[position]
        costom.textView5.text= faseeel[position]




        return costom
    }
}