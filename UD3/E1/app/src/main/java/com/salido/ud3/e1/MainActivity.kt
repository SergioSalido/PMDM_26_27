package com.salido.ud3.e1

import android.media.AudioAttributes
import android.media.SoundPool
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button

class MainActivity : BaseActivity() {
    private var pool: SoundPool? = null
    private var musica: MediaPlayer? = null
    private val sonidos = IntArray(3)
    private val cargados = mutableSetOf<Int>()
    private var volumen = 0.7f
    private var velocidad = 1f
    private var silencio = false
    private lateinit var play: Button
    private val streams = mutableSetOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pantalla("E1 · Botonera de sonidos")
        listOf("Efecto 1", "Efecto 2", "Efecto 3").forEachIndexed { i, nombre ->
            boton(nombre, 80) {
                if (!silencio && sonidos[i] in cargados) {
                    pool?.play(sonidos[i], 1f, 1f, 1, 0, velocidad)?.let {
                        if (it != 0) {
                            if (streams.size >= 5) streams.remove(streams.first())
                            streams.add(it)
                        }
                    }
                }
            }
        }
        play = boton("Play / Pausa") {
            musica?.let { if (it.isPlaying) it.pause() else it.start() }
            actualizarBoton()
        }
        val porcentaje = texto("Volumen: 70 %")
        barra(100, 70) { volumen = it / 100f; porcentaje.text = "Volumen: $it %"; aplicarVolumen() }
        val tasa = texto("Velocidad: 1,0x")
        barra(15, 5) { velocidad = 0.5f + it / 10f; tasa.text = "Velocidad: %.1fx".format(velocidad) }
        interruptor("Silencio") {
            silencio = it
            if (it) { streams.forEach { id -> pool?.stop(id) }; streams.clear() }
            aplicarVolumen()
        }
    }
    private fun actualizarBoton() { play.text = if (musica?.isPlaying == true) "Pausa" else "Play" }
    private fun aplicarVolumen() { val v = if (silencio) 0f else volumen; musica?.setVolume(v, v) }
    override fun onStart() {
        super.onStart()
        cargados.clear()
        pool = SoundPool.Builder().setMaxStreams(5).setAudioAttributes(
            AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
        ).build().apply {
            setOnLoadCompleteListener { _, id, estado -> if (estado == 0) cargados.add(id) }
            sonidos[0] = load(this@MainActivity, R.raw.efecto1, 1)
            sonidos[1] = load(this@MainActivity, R.raw.efecto2, 1)
            sonidos[2] = load(this@MainActivity, R.raw.efecto3, 1)
        }
        musica = MediaPlayer.create(this, R.raw.fondo)?.apply { isLooping = true }
        aplicarVolumen(); actualizarBoton()
    }
    override fun onStop() {
        pool?.release(); pool = null; cargados.clear(); streams.clear()
        musica?.release(); musica = null
        super.onStop()
    }
}
