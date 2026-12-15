package com.salido.ud3.e4


import android.Manifest
import android.app.AlertDialog
import android.content.pm.PackageManager
import android.media.MediaRecorder
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.widget.*
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : BaseActivity() {
    private var grabador: MediaRecorder? = null
    private var reproductor: MediaPlayer? = null
    private var archivo: File? = null
    private var ultima: File? = null
    private var inicio = 0L
    private lateinit var info: TextView
    private lateinit var tiempo: TextView
    private lateinit var nivel: ProgressBar
    private val handler = Handler(Looper.getMainLooper())
    private val reloj = object : Runnable {
        override fun run() {
            val g = grabador ?: return
            val ms = SystemClock.elapsedRealtime() - inicio
            tiempo.text = "%02d:%02d".format(ms / 60000, ms / 1000 % 60)
            nivel.progress = runCatching { g.maxAmplitude * 100 / 32767 }.getOrDefault(0).coerceIn(0,100)
            handler.postDelayed(this, 100)
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pantalla("E4 · Grabadora de voz")
        tiempo = texto("00:00", 32)
        texto("Nivel del micrófono")
        nivel = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply { max = 100; layout.addView(this) }
        info = texto("Sin grabaciones")
        ultima = filesDir.listFiles()?.filter { it.name.startsWith("nota_") && it.extension == "m4a" }?.maxByOrNull { it.lastModified() }
        mostrarUltima()
        boton("Grabar") { pedirPermiso() }; boton("Parar") { parar() }; boton("Escuchar última nota") { escuchar() }
    }
    private fun pedirPermiso() {
        if (grabador != null) return
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) grabar()
        else if (shouldShowRequestPermissionRationale(Manifest.permission.RECORD_AUDIO)) {
            AlertDialog.Builder(this).setTitle("Permiso de micrófono").setMessage("La grabadora necesita acceder al micrófono para crear notas de voz.")
                .setPositiveButton("Continuar") { _, _ -> requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 10) }
                .setNegativeButton("Cancelar", null).show()
        } else requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 10)
    }
    override fun onRequestPermissionsResult(c: Int, p: Array<out String>, r: IntArray) {
        super.onRequestPermissionsResult(c, p, r)
        if (c == 10) { if (r.firstOrNull() == PackageManager.PERMISSION_GRANTED) grabar() else aviso("Permiso denegado. Puedes activarlo en Ajustes.") }
    }
    private fun grabar() {
        if (grabador != null) return
        reproductor?.release(); reproductor = null
        val nombre = "nota_" + SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date()) + ".m4a"
        val f = File(filesDir, nombre); archivo = f
        val g = MediaRecorder(this)
        try {
            g.setAudioSource(MediaRecorder.AudioSource.MIC); g.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            g.setAudioEncoder(MediaRecorder.AudioEncoder.AAC); g.setOutputFile(f.absolutePath)
            g.prepare(); g.start(); grabador = g; inicio = SystemClock.elapsedRealtime(); info.text = "Grabando…"; handler.post(reloj)
        } catch (_: Exception) { g.release(); f.delete(); archivo = null; aviso("No se pudo iniciar la grabación") }
    }
    private fun parar() {
        val g = grabador ?: return
        handler.removeCallbacks(reloj)
        val duracion = SystemClock.elapsedRealtime() - inicio
        val correcto = runCatching { g.stop() }.isSuccess
        g.release(); grabador = null; nivel.progress = 0
        val f = archivo; archivo = null
        if (!correcto || duracion < 1000) { f?.delete(); aviso("Grabación descartada: debe durar al menos 1 segundo") }
        else ultima = f
        mostrarUltima()
    }
    private fun mostrarUltima() { info.text = ultima?.let { "${it.name} · %.1f KB".format(it.length() / 1024.0) } ?: "Sin grabaciones" }
    private fun escuchar() {
        if (grabador != null) { aviso("Para la grabación primero"); return }
        val f = ultima ?: return aviso("Todavía no hay notas")
        reproductor?.release(); val p = MediaPlayer(); reproductor = p
        try { p.setDataSource(f.absolutePath); p.prepare(); p.start(); p.setOnCompletionListener { it.release(); reproductor = null } }
        catch (_: Exception) { p.release(); reproductor = null; aviso("No se pudo reproducir la nota") }
    }
    override fun onStop() { parar(); reproductor?.release(); reproductor = null; super.onStop() }
}
