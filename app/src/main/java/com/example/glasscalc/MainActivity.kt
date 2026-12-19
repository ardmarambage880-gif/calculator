package com.example.glasscalc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var tvExpression: TextView
    private lateinit var tvResult: TextView
    private var currentExpression = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvExpression = findViewById(R.id.tvExpression)
        tvResult = findViewById(R.id.tvResult)

        val numberButtons = listOf(
            R.id.btn0 to "0", R.id.btn1 to "1", R.id.btn2 to "2",
            R.id.btn3 to "3", R.id.btn4 to "4", R.id.btn5 to "5",
            R.id.btn6 to "6", R.id.btn7 to "7", R.id.btn8 to "8",
            R.id.btn9 to "9", R.id.btnDot to "."
        )

        numberButtons.forEach { (id, value) ->
            findViewById<Button>(id).setOnClickListener {
                currentExpression += value
                tvExpression.text = currentExpression
            }
        }

        val operatorButtons = listOf(
            R.id.btnAdd to "+", R.id.btnSub to "-",
            R.id.btnMul to "*", R.id.btnDiv to "/", R.id.btnPercent to "/100"
        )

        operatorButtons.forEach { (id, op) ->
            findViewById<Button>(id).setOnClickListener {
                if (currentExpression.isNotEmpty()) {
                    currentExpression += op
                    tvExpression.text = currentExpression
                }
            }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            currentExpression = ""
            tvExpression.text = ""
            tvResult.text = "0"
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            if (currentExpression.isNotEmpty()) {
                currentExpression = currentExpression.dropLast(1)
                tvExpression.text = currentExpression
            }
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            try {
                val result = ExpressionBuilder(currentExpression).build().evaluate()
                val longResult = result.toLong()
                tvResult.text = if (result == longResult.toDouble()) {
                    longResult.toString()
                } else {
                    String.format("%.4f", result).trimEnd('0').trimEnd('.')
                }
            } catch (e: Exception) {
                tvResult.text = "Error"
            }
        }
    }
}
