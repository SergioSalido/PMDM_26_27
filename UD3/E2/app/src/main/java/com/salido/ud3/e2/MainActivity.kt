package com.salido.ud3.e2

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.view.animation.LinearInterpolator
import android.widget.*
import android.graphics.Color
import android.graphics.drawable.GradientDrawable

class MainActivity : BaseActivity() {
    private val pistas = intArrayOf(R.raw.pista1, R.raw.pista2, R.raw.pista3)
    private val titulos = arrayOf("Pista 1", "Pista 2", "Pista 3")
    private var indice = 0
    private var reproductor: MediaPlayer? = null
    private var listo = false
    private var direccion = 1
    private var visible = false
    private var quiereSonar = false
    private var posicionPendiente = 0
    private lateinit var titulo: TextView
    private lateinit var tiempo: TextView
    private lateinit var progreso: SeekBar
    private lateinit var play: Button
    private lateinit var giro: ObjectAnimator
    private val handler = Handler(Looper.getMainLooper())
    private val reloj = object : Runnable {
        override fun run() {
            val p = reproductor
            if (listo && p != null) {
                progreso.max = p.duration; progreso.progress = p.currentPosition
                tiempo.text = "${formato(p.currentPosition)} / ${formato(p.duration)}"
            }
            handler.postDelayed(this, 250)
        }
    }
    private fun formato(ms: Int): String { val s = ms / 1000; return "%d:%02d".format(s / 60, s % 60) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pantalla("E2 · Lista de reproducción")
        titulo = texto("")
        val disco = TextView(this).apply {
            text = "●\n♫"; textSize = 36f; gravity = android.view.Gravity.CENTER; setTextColor(Color.WHITE)
            background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(Color.DKGRAY) }
        }
        layout.addView(disco, LinearLayout.LayoutParams(dp(140), dp(140)).apply { gravity = android.view.Gravity.CENTER })
        giro = ObjectAnimator.ofFloat(disco, "rotation", 0f, 360f).apply {
            duration = 2500; repeatCount = ValueAnimator.INFINITE; interpolator = LinearInterpolator()
        }
        tiempo = texto("0:00 / 0:00")
        progreso = barra(1, 0) { if (listo) reproductor?.seekTo(it) }
        play = boton("Play") {
            if (listo) reproductor?.let {
                quiereSonar = !it.isPlaying
                if (quiereSonar) it.start() else it.pause()
                sincronizar()
            }
        }
        boton("Anterior") { mover(-1) }; boton("Siguiente") { mover(1) }
        boton("Probar pista dañada") { direccion = 1; cargar(indice, 0, true, rota = true) }
        cargar(savedInstanceState?.getInt("indice") ?: 0, savedInstanceState?.getInt("pos") ?: 0, savedInstanceState?.getBoolean("play") ?: false)
    }
    private fun sincronizar() {
        val suena = listo && reproductor?.isPlaying == true
        play.text = if (suena) "Pausa" else "Play"
        if (suena) {
            if (giro.isPaused) giro.resume() else if (!giro.isStarted) giro.start()
        } else if (giro.isRunning && !giro.isPaused) giro.pause()
    }
    private fun mover(paso: Int) { direccion = paso; cargar((indice + paso + pistas.size) % pistas.size, 0, true) }
    private fun cargar(i: Int, pos: Int, auto: Boolean, intentos: Int = 0, rota: Boolean = false) {
        listo = false; reproductor?.release(); reproductor = null; sincronizar()
        indice = i; quiereSonar = auto; posicionPendiente = pos
        titulo.text = if (rota) "Pista dañada" else "${i + 1}/${pistas.size} · ${titulos[i]}"
        progreso.progress = 0; tiempo.text = "0:00 / 0:00"
        val p = MediaPlayer(); reproductor = p
        fun error() {
            if (reproductor !== p) return
            listo = false
            aviso("No se puede reproducir ${if (rota) "pista_rota.mp3" else titulos[i]}. Se salta la pista.")
            if (intentos < pistas.size - 1) cargar((i + direccion + pistas.size) % pistas.size, 0, auto, intentos + 1)
            else { p.release(); reproductor = null; quiereSonar = false; sincronizar() }
        }
        p.setOnErrorListener { _, _, _ -> error(); true }
        p.setOnPreparedListener {
            if (reproductor === it) {
                listo = true; if (pos > 0) it.seekTo(pos)
                if (quiereSonar && visible) it.start()
                sincronizar()
            }
        }
        p.setOnCompletionListener { if (reproductor === it) mover(1) }
        try {
            val fd = resources.openRawResourceFd(if (rota) R.raw.pista_rota else pistas[i]) ?: throw IllegalStateException("No se puede abrir el archivo")
            fd.use { p.setDataSource(it.fileDescriptor, it.startOffset, it.length) }
            p.prepareAsync()
        } catch (_: Exception) { error() }
    }
    override fun onStart() {
        super.onStart(); visible = true
        if (listo && quiereSonar) reproductor?.start()
        sincronizar(); handler.post(reloj)
    }
    override fun onStop() {
        visible = false; handler.removeCallbacks(reloj)
        if (listo && reproductor?.isPlaying == true) reproductor?.pause()
        sincronizar(); super.onStop()
    }
    override fun onSaveInstanceState(out: Bundle) {
        out.putInt("indice", indice)
        out.putInt("pos", if (listo) reproductor?.currentPosition ?: 0 else posicionPendiente)
        out.putBoolean("play", quiereSonar); super.onSaveInstanceState(out)
    }
    override fun onDestroy() { handler.removeCallbacks(reloj); giro.cancel(); reproductor?.release(); reproductor = null; super.onDestroy() }
}
