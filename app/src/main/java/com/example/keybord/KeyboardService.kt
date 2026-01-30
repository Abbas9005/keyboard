package com.example.keybord

import android.inputmethodservice.InputMethodService
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.util.TypedValue

class KeyboardService : InputMethodService() {

    private var inputConnection: InputConnection? = null
    private var Shifted = false
    private var NumberMode = false
    private var specialKey = false
    private var emojistest=false
    override fun onCreateInputView(): View {
        return createKeyboard()
    }

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        inputConnection = currentInputConnection
        Shifted = false
        NumberMode = false
        specialKey = false
        emojistest=false
        setInputView(createKeyboard())
    }
    private fun emojiKeyboard(): View {
        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(25, 25, 25))
            setPadding(dp(6), dp(6), dp(6), dp(6))
        }


        if (emojistest) {
            main.addView(emojiRow(listOf("😀","😂","😍","😭","🔥","❤️")))
            main.addView(emojiRow(listOf("😀","😃","😄","😁","😆","😅")))
            main.addView(emojiRow(listOf("🙂","🙃","😉","😊","😇","😍")))
            main.addView(emojiRow(listOf("😎","🤓","😏","😒","😞","😔")))
            main.addView(emojiRow(listOf("😤","😠","😡","🤬","😱","😨")))
            main.addView(emojiRow(listOf("👋","🤚","✋","🖐️","✌️","🤞")))
            main.addView(emojiRow(listOf("👍","👎","👊","✊","🤛","🤜")))
            main.addView(emojiRow(listOf("🙌","👐","🤲","🙏","💪","✍️")))
            main.addView(emojiRow(listOf("🤟","🤘","🤙","👏","🤪","🤟")))
            main.addView(emojiRow(listOf("❗","❓","⚠️","🔥","✨","⭐")))
            main.addView(emojiRow(listOf("❤️","🧡","💛","💚","💙","💜")))
            main.addView(emojiRow(listOf("🤎","🖤","🤍","💔","❣️","💕")))
            main.addView(emojiRow(listOf("💞","💓","💗","💖","💘","💯")))
            main.addView(symbolLastRow())
        } else {
            main.addView(bottomRow())
        }

        return main
    }
    private fun createKeyboard(): View {
        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(25, 25, 25))
            setPadding(dp(6), dp(6), dp(6), dp(6))
        }

        if (NumberMode) {
            main.addView(symbolRow("1234567890"))
            main.addView(symbolRow("@#$*^&_()/"))
            main.addView(`symbol-backspace`("-\"':;!?"))
            main.addView(symbolLastRow())
        } else {
            main.addView(letterRow("QWERTYUIOP"))
            main.addView(letterRow("ASDFGHJKL"))
            main.addView(thirdRow())
            main.addView(bottomRow())
        }

        return main
    }
    private fun specialKeyfn(): View {
        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(25, 25, 25))
            setPadding(dp(6), dp(6), dp(6), dp(6))
        }

        if (specialKey) {
            main.addView(symbolRow("+123%"))
            main.addView(symbolRow("-245⌵"))
            main.addView(`symbol-backspace`("789"))
            main.addView(calculater())
        } else {
            main.addView(symbolRow("~`|•√π÷×§∆"))
            main.addView(symbolRow("£¢€¥^°={}\\"))
            main.addView(`symbol-backspace`("%©®™✓[]"))
            main.addView(symbolLastRow())
        }

        return main
    }

    private fun letterRow(chars: String): LinearLayout =
        row().apply {
            chars.forEach {
                addView(key(if (Shifted) it.toString() else it.lowercase()))
            }
        }

    private fun thirdRow(): LinearLayout =
        row().apply {
            addView(specialKey("⇧", 1.5f) {
                Shifted = !Shifted
                setInputView(createKeyboard())
            })

            "ZXCVBNM".forEach {
                addView(key(if (Shifted) it.toString() else it.lowercase()))
            }

            addView(specialKey("⌫", 1.5f) { backspace() })
        }

    private fun numberRow(): LinearLayout =
        row().apply {
            "1234567890".forEach { addView(key(it.toString())) }
        }

    private fun bottomRow(): LinearLayout =
        row().apply {
            addView(specialKey("?123", 1.5f) {
                NumberMode = true


                setInputView(createKeyboard())
            })
            addView(specialKey(",", 1f) { commit(",") })

            addView(specialKey("😊", 1f) {
                emojistest = true


                setInputView(emojiKeyboard())
            })
            addView(specialKey("SPACE", 4f) { commit(" ") })
            addView(specialKey(".", 1f) { commit(".") })
            addView(specialKey("ENTER", 2f, Color.rgb(0,122,255)) { enter() })
        }
    private fun styleButton(button: Button, isSpecial: Boolean) {
        val drawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 25f // Rounded corners
            setColor(if (isSpecial) Color.rgb(52, 52, 52) else Color.WHITE)
        }
        button.background = drawable
        button.setTextColor(if (isSpecial) Color.WHITE else Color.BLACK)
    }
    private fun emojiRow(emojis: List<String>): LinearLayout =
        row().apply {
            emojis.forEach { emoji ->
                val button = key(emoji)
                button.textSize = 22f
                addView(button)
            }
        }

    private fun symbolRow(chars: String): LinearLayout =
        row().apply {
            chars.forEach { char ->
                val button = key(char.toString())
                styleButton(button, char in setOf('+', '%', '-', '⌵'))
                addView(button)
            }
        }


    private fun `symbol-backspace`(chars: String): LinearLayout =
        row().apply {
            var textcheck=""

             if (specialKey){
                 textcheck="=/<"
             }else{
                 textcheck="1234"
             }

            addView(specialKey("$textcheck",1f) {

                specialKey = specialKey==false
                setInputView(specialKeyfn())
            })
            chars.forEach { addView(key(it.toString())) }
            addView(specialKey("⌫", 1f) { backspace() })
        }
    private fun calculater(): LinearLayout =
        row().apply {
            addView(specialKey("ABC", 2f) {
                NumberMode = false
                setInputView(createKeyboard())
            })
            ",".forEach { addView(key(it.toString())) }
//            addView(specialKey("1234", 2f) { commit("1234") })
            addView(specialKey("0", 2f) { commit("0") })
            addView(specialKey("=", 2f) { commit("=") })
            ".".forEach { addView(key(it.toString())) }
            addView(specialKey("↵", 2f, Color.rgb(0,122,255),25f) { enter() })
        }
    private fun symbolLastRow(): LinearLayout =
        row().apply {
            addView(specialKey("ABC", 2f) {
                NumberMode = false
                setInputView(createKeyboard())
            })
            ",".forEach { addView(key(it.toString())) }
//            addView(specialKey("1234", 1.2f) { commit("1234") })
            addView(specialKey("SPACE", 4f) { commit(" ") })
            ".".forEach { addView(key(it.toString())) }
            addView(specialKey("ENTER", 2f, Color.rgb(0,122,255)) { enter() })
        }

    private fun row(): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(3), 0, dp(3))
        }

    // buttons
    private fun key(text: String): Button =
        createButton(text, 1f, Color.WHITE, textSize = 15f) { commit(text) }
//specalkey button
    private fun specialKey(

        text: String,
        weight: Float,
        color: Int = Color.rgb(52, 52, 52),
        textSize: Float = 15f,
        action: () -> Unit
    ): Button =
        createButton(text, weight, color,textSize, action)

    private fun createButton(
        text: String,
        weight: Float,
        bg: Int,
        textSize:Float,
        action: () -> Unit
    ): Button =
        Button(this).apply {
            this.text = text
            this.textSize = textSize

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

//            setOnTouchListener { v, e ->
//                when (e.action) {
//                    MotionEvent.ACTION_DOWN -> v.scaleX = 0.95f
//                    MotionEvent.ACTION_UP,
//                    MotionEvent.ACTION_CANCEL -> v.scaleX = 1f
//                }
//                false
//            }
        }

    private fun rounded(color: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(14).toFloat()
        }

    // action
    private fun commit(text: String) {
        val out = if (Shifted) text.uppercase() else text
        inputConnection?.commitText(out, 1)
        if (Shifted) {
            Shifted = false
            setInputView(createKeyboard())
        }
    }

    private fun backspace() {
        inputConnection?.deleteSurroundingText(1, 0)
    }

    private fun enter() {
        inputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
        inputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))
    }

    //dp
    private fun dp(value: Int): Int =
        TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics
        ).toInt()
}
