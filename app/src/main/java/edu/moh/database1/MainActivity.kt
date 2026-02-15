package edu.moh.database1

import MyDatabase
import Product
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
lateinit var product: Product
    lateinit var mydatabase:MyDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        mydatabase =MyDatabase(this)
        button3.setOnClickListener {
            val intent=Intent(this,MainActivity2::class.java)
            startActivity(intent)
        }
    }
    fun add(view: View){
        var nameproduct=editTextTextPersonName2.text.toString()
        var quantiy=editTextTextPersonName3.text.toString()
       var s = Product(nameproduct,quantiy.toInt())
        mydatabase.addProduct(s)
        if (nameproduct.isEmpty() || quantiy.isEmpty()) {
            Toast.makeText(this, "من فضلك ادخل جميع القيم", Toast.LENGTH_SHORT).show()
            return
        }else{
            Toast.makeText(this,"تمت الاضافة",Toast.LENGTH_SHORT).show()
        }
        editTextTextPersonName2.text.clear()
        editTextTextPersonName3.text.clear()
    }

    fun delete(view: View) {
        var nameproduct = editTextTextPersonName2.text.toString()

        if (nameproduct.isEmpty()) {
            Toast.makeText(this, "الرجاء ادخال اسم المنتج", Toast.LENGTH_SHORT).show()
            return
        }

  var s=Product(nameproduct,null)
            var res=mydatabase.deleteProduct(s)
        if (res > 0) {
            Toast.makeText(this, "تم الحذف بنجاح", Toast.LENGTH_SHORT).show()
            editTextTextPersonName2.text.clear()
        } else {
            Toast.makeText(this, "عذراً، هذا المنتج غير موجود في القائمة", Toast.LENGTH_LONG).show()
        }
    }
}