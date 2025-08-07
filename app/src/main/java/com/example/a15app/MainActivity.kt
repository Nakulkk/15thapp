package com.example.a15app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ListView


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

        val listView = findViewById<ListView>(R.id.listview101)

        val list = arrayListOf<String>()
        list.add("Apple")
        list.add("Mango")
        list.add("Banana")
        list.add("Grapes")
        list.add("Orange")
        list.add("Watermelon")
        list.add("Pineapple")
        list.add("Strawberry")
        list.add("Kiwi")
        list.add("Pear")
        list.add("Peach")
        list.add("Plum")
        list.add("Apricot")
        list.add("Cherry")
        list.add("Pomegranate")
        list.add("Guava")
        list.add("Papaya")
        list.add("Coconut")


        val adapter101 = ArrayAdapter(this, android.R.layout.simple_list_item_1, list)
        listView.adapter = adapter101

        listView.setOnItemClickListener { adapterView, view, i, l ->
            Toast.makeText(this, "Item Selected " + list[i], Toast.LENGTH_SHORT).show()
        }


    }
}



