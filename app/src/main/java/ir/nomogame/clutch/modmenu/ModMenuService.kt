package ir.nomogame.clutch.modmenu

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ToggleButton

class ModMenuService : Service() {
    private lateinit var windowManager: WindowManager
    private var floatingView: LinearLayout? = null
    private var isMenuVisible = false
    private lateinit var prefs: SharedPreferences

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        prefs = getSharedPreferences("clutch_mods", Context.MODE_PRIVATE)
        
        createFloatingMenu()
    }

    private fun createFloatingMenu() {
        floatingView = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xAA222222.toInt())
            setPadding(16, 16, 16, 16)
            
            // دکمه نمایش/پنهان کردن
            addView(ToggleButton(this@ModMenuService).apply {
                textOn = "⚙ Menu ON"
                textOff = "⚙ Menu OFF"
                isChecked = false
                setOnCheckedChangeListener { _, isChecked ->
                    isMenuVisible = isChecked
                    updateMenuVisibility()
                }
            })

            addView(View(this@ModMenuService).apply {
                layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 10)
            })

            // Money modifier
            addView(createModifierRow("💰 Money:", "money_value", "1000000"))
            
            // Coin modifier
            addView(createModifierRow("🪙 Coins:", "coin_value", "50000"))
            
            // Grip modifier
            addView(createModifierRow("🏎 Grip:", "grip_value", "100"))
            
            // Acceleration modifier
            addView(createModifierRow("⚡ Accel:", "accel_value", "100"))
            
            // Speed limit remover
            addView(Button(this@ModMenuService).apply {
                text = "🚀 Unlimited Speed"
                setOnClickListener {
                    prefs.edit().apply {
                        putBoolean("speed_unlimited", true)
                        putInt("speed_limit", 999)
                        apply()
                    }
                    android.widget.Toast.makeText(
                        this@ModMenuService,
                        "Speed limit removed!",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            })
            
            // Reset button
            addView(Button(this@ModMenuService).apply {
                text = "🔄 Reset All"
                setOnClickListener {
                    prefs.edit().clear().apply()
                    android.widget.Toast.makeText(
                        this@ModMenuService,
                        "All mods reset",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }

        val params = WindowManager.LayoutParams().apply {
            type = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            format = PixelFormat.TRANSLUCENT
            flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or 
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
            width = 300
            height = WindowManager.LayoutParams.WRAP_CONTENT
            x = 0
            y = 0
            gravity = Gravity.TOP or Gravity.START
        }

        windowManager.addView(floatingView, params)
    }

    private fun createModifierRow(label: String, key: String, default: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setPadding(8, 8, 8, 8)

            addView(android.widget.TextView(this@ModMenuService).apply {
                text = label
                textSize = 12f
                layoutParams = LinearLayout.LayoutParams(100, LinearLayout.LayoutParams.WRAP_CONTENT)
            })

            val editText = EditText(this@ModMenuService).apply {
                setText(prefs.getString(key, default))
                layoutParams = LinearLayout.LayoutParams(
                    120,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                inputType = android.text.InputType.TYPE_CLASS_NUMBER
            }
            addView(editText)

            addView(Button(this@ModMenuService).apply {
                text = "✓"
                layoutParams = LinearLayout.LayoutParams(50, LinearLayout.LayoutParams.WRAP_CONTENT)
                setOnClickListener {
                    val value = editText.text.toString()
                    prefs.edit().putString(key, value).apply()
                    android.widget.Toast.makeText(
                        this@ModMenuService,
                        "$label set to $value",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }
    }

    private fun updateMenuVisibility() {
        floatingView?.let {
            val params = it.layoutParams as WindowManager.LayoutParams
            params.flags = if (isMenuVisible) {
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
            } else {
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or 
                WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
            }
            windowManager.updateViewLayout(it, params)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        floatingView?.let { windowManager.removeView(it) }
    }
}
