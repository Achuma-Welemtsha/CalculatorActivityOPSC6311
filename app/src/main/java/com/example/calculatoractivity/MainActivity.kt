//Ice task 1
//St10447955
package com.example.calculatoractivity

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val number1 = findViewById<EditText>(R.id.number1)
        val number2 = findViewById<EditText>(R.id.number2)
        val resultView = findViewById<TextView>(R.id.resultView)

        //Buttons
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)

        fun getNumbers(): Pair<Double, Double>? {
            val num1 = number1.text.toString()
            val num2 = number2.text.toString()

            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show()
                return null
            }

            return Pair(num1.toDouble(), num2.toDouble())
        }

        //listeners
        btnAdd.setOnClickListener {
            getNumbers()?.let {
                resultView.text = "Result: ${it.first + it.second}"
            }
        }

        btnSubtract.setOnClickListener {
            getNumbers()?.let {
                resultView.text = "Result: ${it.first - it.second}"
            }
        }

        btnMultiply.setOnClickListener {
            getNumbers()?.let {
                resultView.text = "Result: ${it.first * it.second}"
            }
        }

        btnDivide.setOnClickListener {
            getNumbers()?.let {
                if (it.second == 0.0) {
                    resultView.text = "Cannot divide by zero"
                } else {
                    resultView.text = "Result: ${it.first / it.second}"
                }
            }
        }
    }
}