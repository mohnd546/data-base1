package edu.moh.database1

import MyDatabase
import Product
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main2.*

class MainActivity2 : AppCompatActivity() {
lateinit var product: Product
        lateinit var myDatabase: MyDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        myDatabase=MyDatabase(this)
        printData()
    }
    fun findProduct(view: View){
        val name =editTextTextPersonName4.text.toString()
        product=Product(name,null)
        val dbString=myDatabase.findProduct(product)
        if (dbString.isEmpty()){
            Toast.makeText(this,"القيمة مش موجودة ",Toast.LENGTH_SHORT).show()
        }else{
            Toast.makeText(this,"القيمة  موجودة ",Toast.LENGTH_SHORT).show()

        }
        val adapter=ArrayAdapter<String>(this,android.R.layout.simple_expandable_list_item_1,dbString)
        listview.adapter=adapter
    }
    fun printData(){

        val dbString=myDatabase.databaseToString()
        val adapter=ArrayAdapter<String>(this,android.R.layout.simple_expandable_list_item_1,dbString)
        listview.adapter=adapter
    }
}