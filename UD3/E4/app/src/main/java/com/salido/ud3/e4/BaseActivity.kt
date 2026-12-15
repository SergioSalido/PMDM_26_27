package com.salido.ud3.e4

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.view.*
import android.graphics.Color

open class BaseActivity : Activity() {
    lateinit var layout: LinearLayout
    fun dp(n: Int) = (n * resources.displayMetrics.density + 0.5f).toInt()
    fun pantalla(titulo: String) {
        layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(24))
        }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(layout) }
        scroll.setOnApplyWindowInsetsListener { v, insets ->
            val b = insets.getInsets(android.view.WindowInsets.Type.systemBars())
            v.setPadding(b.left, b.top, b.right, b.bottom); insets
        }
        setContentView(scroll)
        texto(titulo, 26)
    }
    fun texto(s: String, size: Int = 17): TextView = TextView(this).apply {
        text = s; textSize = size.toFloat(); setPadding(0, dp(8), 0, dp(8)); this@BaseActivity.layout.addView(this)
    }
    fun boton(s: String, alto: Int = 56, accion: () -> Unit): Button = Button(this).apply {
        text = s; this@BaseActivity.layout.addView(this, LinearLayout.LayoutParams(-1, dp(alto))); setOnClickListener { accion() }
    }
    fun barra(maximo: Int, inicial: Int, cambio: (Int) -> Unit): SeekBar = SeekBar(this).apply {
        max = maximo; progress = inicial; this@BaseActivity.layout.addView(this)
        setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar, p: Int, usuario: Boolean) { if (usuario) cambio(p) }
            override fun onStartTrackingTouch(s: SeekBar) {}
            override fun onStopTrackingTouch(s: SeekBar) {}
        })
    }
    fun interruptor(s: String, cambio: (Boolean) -> Unit): Switch = Switch(this).apply {
        text = s; this@BaseActivity.layout.addView(this); setOnCheckedChangeListener { _, b -> cambio(b) }
    }
    fun aviso(s: String) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show() }
}
