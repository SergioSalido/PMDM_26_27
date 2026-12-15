package com.salido.ud3.e3

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.media3.common.*
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import android.widget.TextView
import android.widget.LinearLayout

class MainActivity : BaseActivity() {
    private var player: ExoPlayer? = null
    private lateinit var vista: PlayerView
    private lateinit var estado: TextView
    private lateinit var titulo: TextView
    private var indice = 0
    private var posicion = 0L
    private var reproducir = true
    private val url = "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pantalla("E3 · Reproductor de vídeo")
        indice = savedInstanceState?.getInt("indice") ?: 0
        posicion = savedInstanceState?.getLong("pos") ?: 0L
        reproducir = savedInstanceState?.getBoolean("play") ?: true
        titulo = texto("")
        vista = PlayerView(this).apply { useController = true }
        layout.addView(vista, LinearLayout.LayoutParams(-1, dp(240)))
        estado = texto("Cargando…")
        boton("Anterior") { cambiar() }; boton("Siguiente") { cambiar() }
        boton("Reintentar") { player?.let { it.prepare(); it.play() } }
    }
    private fun local(nombre: String) = Uri.parse("asset:///$nombre")
    private fun cargar() {
        val p = player ?: return
        titulo.text = if (indice == 0) "1/2 · Vídeo local" else "2/2 · Vídeo en red"
        val item = if (indice == 0) MediaItem.Builder().setUri(local("video_prueba.mp4"))
            .setSubtitleConfigurations(listOf(MediaItem.SubtitleConfiguration.Builder(local("subtitulos.vtt"))
                .setMimeType(MimeTypes.TEXT_VTT).setLanguage("es").setSelectionFlags(C.SELECTION_FLAG_DEFAULT).build())).build()
            else MediaItem.fromUri(url)
        p.setMediaItem(item, posicion); p.prepare(); p.playWhenReady = reproducir
    }
    private fun cambiar() { indice = 1 - indice; posicion = 0; reproducir = true; cargar() }
    override fun onStart() {
        super.onStart()
        player = ExoPlayer.Builder(this).build().also { p ->
            vista.player = p
            p.addListener(object : Player.Listener {
                override fun onPlaybackStateChanged(s: Int) {
                    if (s == Player.STATE_IDLE && p.playerError != null) return
                    val mensaje = when (s) {
                        Player.STATE_IDLE -> "En espera"
                        Player.STATE_BUFFERING -> "Cargando…"
                        Player.STATE_READY -> "Listo"
                        Player.STATE_ENDED -> "Terminado"
                        else -> "Desconocido"
                    }
                    estado.text = mensaje; Log.d("E3_VIDEO", mensaje)
                }
                override fun onPlayerError(error: PlaybackException) {
                    estado.text = "No se pudo cargar el vídeo. Comprueba la conexión y pulsa Reintentar."
                    Log.e("E3_VIDEO", "Error de reproducción", error)
                }
            })
        }
        cargar()
    }
    private fun guardar() { player?.let { posicion = it.currentPosition; reproducir = it.playWhenReady } }
    override fun onSaveInstanceState(out: Bundle) {
        guardar(); out.putInt("indice", indice); out.putLong("pos", posicion); out.putBoolean("play", reproducir); super.onSaveInstanceState(out)
    }
    override fun onStop() { guardar(); vista.player = null; player?.release(); player = null; super.onStop() }
}
