package com.example.keybord

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.inputmethodservice.InputMethodService
import android.util.TypedValue
import android.view.Gravity
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout

class keynum: InputMethodService() {


     var inputConnection: InputConnection? = null
     var isShifted = false
     var isNumberMode = false

    fun createKeyboard(): View {
        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(25, 25, 25))
            setPadding(dp(6), dp(6), dp(6), dp(6))
        }

        if (isNumberMode) {
            main.addView(symbolRow("1234567890"))
            main.addView(symbolRow("@#$-^&_()/"))
            main.addView(symbolbackspace("*\"':;!?"))
            main.addView(symbolLastRow())
        } else {
            main.addView(letterRow("QWERTYUIOP"))
            main.addView(letterRow("ASDFGHJKL"))
            main.addView(thirdRow())
            main.addView(bottomRow())
        }

        return main
    }
     fun bottomRow(): LinearLayout =
        row().apply {
            addView(specialKey("?123", 1.2f) {
                isNumberMode = true
                setInputView(createKeyboard())
            })
            addView(specialKey(",", 1f) { commit(",") })
            addView(specialKey("😊", 1f) {commit("😊") })
            addView(specialKey("SPACE", 4f) { commit(" ") })
            addView(specialKey(".", 1f) { commit(".") })
            addView(specialKey("ENTER", 2f, Color.rgb(0,122,255)) { enter() })
        }


    fun symbolRow(chars: String): LinearLayout =
        row().apply {
            chars.forEach { addView(key(it.toString())) }

        }
     fun symbolbackspace(chars: String): LinearLayout =
        row().apply {
            addView(specialKey("=/<", 1.5f) { backspace() })
            chars.forEach { addView(key(it.toString())) }
            addView(specialKey("⌫", 1.5f) { backspace() })
        }
    fun enter() {
        inputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
        inputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))
    }
    fun symbolLastRow(): LinearLayout =
        row().apply {
            addView(specialKey("ABC", 2f) {
                isNumberMode = false
                setInputView(createKeyboard())
            })
            ",".forEach { addView(key(it.toString())) }
            addView(specialKey("1234", 1.2f) { commit("1234") })
            addView(specialKey("SPACE", 4f) { commit(" ") })
            ".".forEach { addView(key(it.toString())) }
            addView(specialKey("ENTER", 2.5f, Color.rgb(0,122,255)) { enter() })
        }
    fun row(): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(3), 0, dp(3))
        }

    // buttons
     fun key(text: String): Button =
        Buttonkeynum(text, 1f, Color.WHITE) { commit(text) }

    fun letterRow(chars: String): LinearLayout =
        row().apply {
            chars.forEach {
                addView(key(if (isShifted) it.toString() else it.lowercase()))
            }
        }
     fun specialKey(
        text: String,
        weight: Float,
        color: Int = Color.rgb(52, 52, 52),

        action: () -> Unit
    ): Button =
        Buttonkeynum(text, weight, color, action)
     fun thirdRow(): LinearLayout =
        row().apply {
            addView(specialKey("⇧", 1.5f) {
                isShifted = !isShifted
                setInputView(createKeyboard())
            })

            "ZXCVBNM".forEach {
                addView(key(if (isShifted) it.toString() else it.lowercase()))
            }

            addView(specialKey("⌫", 1.5f) { backspace() })
        }

     fun numberRow(): LinearLayout =
        row().apply {
            "1234567890".forEach { addView(key(it.toString())) }
        }
     fun commit(text: String) {
        val out = if (isShifted) text.uppercase() else text
        inputConnection?.commitText(out, 1)
        if (isShifted) {
            isShifted = false
            setInputView(createKeyboard())
        }
    }
     fun Buttonkeynum(
        text: String,
        weight: Float,
        bg: Int,
        action: () -> Unit
    ): Button =
        Button(this).apply {
            this.text = text
            textSize = 15f
            isAllCaps = false
            gravity = Gravity.CENTER
            setPadding(dp(6), dp(6), dp(6), dp(6))
            setTextColor(if (bg == Color.WHITE) Color.BLACK else Color.WHITE)

            layoutParams = LinearLayout.LayoutParams(0, dp(50), weight).apply {
                setMargins(dp(2), dp(2), dp(2), dp(2))
            }

            background = rounded(bg)
            elevation = 6f
            stateListAnimator = null

            setOnClickListener { action() }

            setOnTouchListener { v, e ->
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> v.scaleX = 0.95f
                    MotionEvent.ACTION_UP,
                    MotionEvent.ACTION_CANCEL -> v.scaleX = 1f
                }
                false
            }
        }
    fun backspace() {
        inputConnection?.deleteSurroundingText(1, 0)
    }
     fun rounded(color: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(14).toFloat()
        }
     fun dp(value: Int): Int =
        TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics
        ).toInt()
}