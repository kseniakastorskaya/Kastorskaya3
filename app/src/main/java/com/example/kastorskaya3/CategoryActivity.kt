package com.example.kastorskaya3

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CategoryActivity : AppCompatActivity() {

    private lateinit var adapter: ArrayAdapter<String>
    private val items = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_category)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.category)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val listView = findViewById<ListView>(R.id.listView2)
        val editText = findViewById<EditText>(R.id.editText)
        val addButton = findViewById<Button>(R.id.addButton)

        val category = intent.getStringExtra("category")

        when (category) {
            "Яблоки" -> items.addAll(listOf("Гренни Смит", "Гала", "Фуджи"))
            "Бананы" -> items.addAll(listOf("Мини", "Красные"))
            "Овощи" -> items.addAll(listOf("Морковь", "Картофель"))
        }

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        listView.adapter = adapter

        addButton.setOnClickListener {
            val text = editText.text.toString()
            if (text.isNotEmpty()) {
                items.add(text)
                adapter.notifyDataSetChanged()
            }
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            items.removeAt(position)
            adapter.notifyDataSetChanged()
            true
        }
    }
}