package com.example.calc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    lateinit var operation: TextView
    lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        operation = findViewById(R.id.operation)
        result = findViewById(R.id.result)

        val b_0: TextView = findViewById(R.id.b_0)
        val b_1: TextView = findViewById(R.id.b_1)
        val b_2: TextView = findViewById(R.id.b_2)
        val b_3: TextView = findViewById(R.id.b_3)
        val b_4: TextView = findViewById(R.id.b_4)
        val b_5: TextView = findViewById(R.id.b_5)
        val b_6: TextView = findViewById(R.id.b_6)
        val b_7: TextView = findViewById(R.id.b_7)
        val b_8: TextView = findViewById(R.id.b_8)
        val b_9: TextView = findViewById(R.id.b_9)

        val b_add: TextView = findViewById(R.id.b_add)
        val b_sub: TextView = findViewById(R.id.b_sub)
        val b_mul: TextView = findViewById(R.id.b_mul)
        val b_div: TextView = findViewById(R.id.b_div)
        val b_dot: TextView = findViewById(R.id.b_dot)

        val b_clear: TextView = findViewById(R.id.b_clear)
        val b_back: TextView = findViewById(R.id.b_back)
        val b_eq: TextView = findViewById(R.id.b_eq)

        fun append(str: String) {
            operation.append(str)
        }

        b_0.setOnClickListener { append("0") }
        b_1.setOnClickListener { append("1") }
        b_2.setOnClickListener { append("2") }
        b_3.setOnClickListener { append("3") }
        b_4.setOnClickListener { append("4") }
        b_5.setOnClickListener { append("5") }
        b_6.setOnClickListener { append("6") }
        b_7.setOnClickListener { append("7") }
        b_8.setOnClickListener { append("8") }
        b_9.setOnClickListener { append("9") }

        b_add.setOnClickListener { append("+") }
        b_sub.setOnClickListener { append("-") }
        b_mul.setOnClickListener { append("*") }
        b_div.setOnClickListener { append("/") }
        b_dot.setOnClickListener { append(".") }

        b_clear.setOnClickListener {
            operation.text = ""
            result.text = ""
        }

        b_back.setOnClickListener {
            val str = operation.text.toString()
            if (str.isNotEmpty()) {
                operation.text = str.substring(0, str.length - 1)
            }
        }

        b_eq.setOnClickListener {
            try {
                val expr = ExpressionBuilder(operation.text.toString()).build()
                val res = expr.evaluate()

                result.text = res.toString()

            } catch (e: Exception) {
                result.text = "Error"
            }
        }
    }
}