package com.example.myapplication

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.view.ViewGroup.LayoutParams

class MainActivity : Activity() {

    private var first = 0.0
    private var operator = ""
    private var newNumber = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Root layout
        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 20)
        }

        // Display TextView
        val display = TextView(this).apply {
            text = "0"
            textSize = 36f
            gravity = Gravity.END
            layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)
        }
        rootLayout.addView(display)

        // Buttons
        val buttons = arrayOf(
            arrayOf("7","8","9","/"),
            arrayOf("4","5","6","*"),
            arrayOf("1","2","3","-"),
            arrayOf("0","C","=","+")
        )

        for (row in buttons) {
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            for (text in row) {
                val btn = Button(this).apply {
                    this.text = text
                    textSize = 24f
                    layoutParams = LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f)
                    setOnClickListener {
                        when(text) {
                            "+","-","*","/" -> {
                                first = display.text.toString().toDoubleOrNull() ?: 0.0
                                operator = text
                                newNumber = true
                            }
                            "=" -> {
                                val second = display.text.toString().toDoubleOrNull() ?: 0.0
                                val result = when(operator) {
                                    "+" -> first + second
                                    "-" -> first - second
                                    "*" -> first * second
                                    "/" -> if (second != 0.0) first / second else 0.0
                                    else -> second
                                }
                                display.text = result.toString()
                                newNumber = true
                            }
                            "C" -> {
                                display.text = "0"
                                first = 0.0
                                operator = ""
                                newNumber = true
                            }
                            else -> { // number
                                if (newNumber) {
                                    display.text = text
                                    newNumber = false
                                } else {
                                    display.append(text)
                                }
                            }
                        }
                    }
                }
                rowLayout.addView(btn)
            }

            rootLayout.addView(rowLayout)
        }

        setContentView(rootLayout)
    }
}
