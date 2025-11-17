package com.example.demo2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLinear = findViewById<android.widget.Button>(R.id.btn_linear)
        val btnTable = findViewById<android.widget.Button>(R.id.btn_table)
        val btnConstraint1 = findViewById<android.widget.Button>(R.id.btn_constraint1)
        val btnConstraint2 = findViewById<android.widget.Button>(R.id.btn_constraint2)

        btnLinear.setOnClickListener { startActivity(Intent(this, LinearActivity::class.java)) }
        btnTable.setOnClickListener { startActivity(Intent(this, TableActivity::class.java)) }
        btnConstraint1.setOnClickListener { startActivity(Intent(this, Constraint1Activity::class.java)) }
        btnConstraint2.setOnClickListener { startActivity(Intent(this, Constraint2Activity::class.java)) }
    }
}