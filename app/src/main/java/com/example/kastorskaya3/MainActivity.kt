package com.example.kastorskaya3

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    private val categories = listOf("Яблоки", "Бананы", "Овощи")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnRecycler = findViewById<Button>(R.id.btnRecycler)
        val btnScroll = findViewById<Button>(R.id.btnScroll)
        val btnSpinner = findViewById<Button>(R.id.btnSpinner)

        btnRecycler.setOnClickListener {
            startActivity(Intent(this, RecyclerActivity::class.java))
        }

        btnScroll.setOnClickListener {
            startActivity(Intent(this, ScrollActivity::class.java))
        }

        btnSpinner.setOnClickListener {
            startActivity(Intent(this, SpinnerActivity::class.java))
        }

        // 👇 твой старый код остаётся
        val listView = findViewById<ListView>(R.id.listView)

        ViewCompat.setOnApplyWindowInsetsListener(listView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, categories)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, CategoryActivity::class.java)
            intent.putExtra("category", categories[position])
            startActivity(intent)
        }
    }
}