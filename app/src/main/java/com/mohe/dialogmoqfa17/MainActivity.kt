package com.mohe.dialogmoqfa17

import android.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.dialong.view.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var name = ArrayList<String>()
        var age = ArrayList<Int>()
        var vayros = ArrayList<String>()
        var alag = ArrayList<String>()
        var fase = ArrayList<String>()

        Bshow.setOnClickListener {
            val inflater=LayoutInflater.from(this)
            val view = inflater.inflate(R.layout.dialong,null)

            val builder= AlertDialog.Builder(this)
            builder.setView(view)

            val dialog= builder.create()
            dialog.show()

            view.add.setOnClickListener {
                val textn=view.textname.text.toString()
                val textag=view.textage.text.toString()
                val textvv=view.textv.text.toString()
                val textaa=view.texta.text.toString()
                val textff=view.textfasela.text.toString()


                name.add(textn)
                age.add(textag.toInt())
                vayros.add(textvv)
                alag.add(textaa)
                fase.add(textff)


                view.textname.text.clear()
                view.textage.text.clear()
                view.texta.text.clear()
                view.textv.text.clear()
                view.textfasela.text.clear()
dialog.cancel()

                val myadapter=Customadapter(this,name,age,vayros,alag,fase)
                list.adapter=myadapter

            }
            view.Bfinish.setOnClickListener {
                dialog.cancel()
            }
        }

        list.setOnItemClickListener { adapterView, view, i, l ->
            var n=adapterView.getItemAtPosition(i)
            val builder =AlertDialog.Builder(this)
            builder.setTitle("معلومات المريض")
            builder.setMessage("الاسم$")
        }


    }
}