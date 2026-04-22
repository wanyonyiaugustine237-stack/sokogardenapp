package com.example.paasokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signinbutton=findViewById<Button>(R.id.signin)
        val signupbutton=findViewById<Button>(R.id.signup)
        val about=findViewById<TextView>(R.id.about)

        about.setOnClickListener {
            val intent= Intent(this,About::class.java)
            startActivity(intent)
        }

        signinbutton.setOnClickListener {
            val intent= Intent(this, Signin::class.java)
            startActivity(intent)
        }
        signupbutton.setOnClickListener {
            val intent= Intent(this, Signup::class.java)
            startActivity(intent)
        }

        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)
        val progressBar=findViewById<ProgressBar>(R.id.progressbar)

        val api="http://paateresia.alwaysdata.net/api/get_product"

        val helper= ApiHelper(applicationContext)

        helper.loadProducts(api,recyclerView,progressBar)
    }
}