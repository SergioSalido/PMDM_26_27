package com.salido.ud3.e5

import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.graphics.*
import android.os.Bundle
import android.os.SystemClock
import android.provider.MediaStore
import android.net.Uri
import android.util.Log
import android.widget.*
import java.io.ByteArrayOutputStream

class MainActivity : BaseActivity() {
    private var original: Bitmap? = null
    private var editada: Bitmap? = null
    private var gris = false
    private var brillo = 0f
    private var contraste = 1f
    private var angulo = 0
    private lateinit var imagen: ImageView
    private lateinit var resultado: TextView
    private lateinit var barraBrillo: SeekBar
    private lateinit var barraContraste: SeekBar
    private lateinit var switchGris: Switch
    private lateinit var etiquetaBrillo: TextView
    private lateinit var etiquetaContraste: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pantalla("E5 · Editor de fotografías")
        boton("Seleccionar foto") { startActivityForResult(Intent(MediaStore.ACTION_PICK_IMAGES).apply { type = "image/*" }, 20) }
        imagen = ImageView(this).apply { scaleType = ImageView.ScaleType.FIT_CENTER }
        layout.addView(imagen, LinearLayout.LayoutParams(-1, dp(260)))
        switchGris = interruptor("Escala de grises") { gris = it; aplicar() }
        etiquetaBrillo = texto("Brillo: 0")
        barraBrillo = barra(200, 100) { brillo = (it - 100).toFloat(); etiquetaBrillo.text = "Brillo: ${it - 100}"; aplicar() }
        etiquetaContraste = texto("Contraste: 1,00")
        barraContraste = barra(200, 100) { contraste = it / 100f; etiquetaContraste.text = "Contraste: %.2f".format(contraste); aplicar() }
        boton("Rotar 90°") { angulo = (angulo + 90) % 360; aplicar() }
        boton("Comparar JPEG, PNG y WebP") { comparar() }
        boton("Guardar JPEG en galería") { guardar() }
        resultado = texto("")
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 20 && resultCode == Activity.RESULT_OK) data?.data?.let { cargar(it) }
    }
    private fun cargar(uri: Uri) {
        try {
            val opciones = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) }
            require(opciones.outWidth > 0 && opciones.outHeight > 0)
            var muestra = 1
            while (maxOf(opciones.outWidth, opciones.outHeight) / muestra >= 1080) muestra *= 2
            opciones.inJustDecodeBounds = false; opciones.inSampleSize = muestra
            val bitmap = contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) } ?: error("Imagen no válida")
            val mayor = maxOf(bitmap.width, bitmap.height)
            original = if (mayor >= 1080) Bitmap.createScaledBitmap(bitmap, (bitmap.width * 1079.0 / mayor).toInt().coerceAtLeast(1), (bitmap.height * 1079.0 / mayor).toInt().coerceAtLeast(1), true) else bitmap
            Log.d("E5_IMAGEN", "inSampleSize=$muestra; ${original?.width}x${original?.height}")
            gris = false; brillo = 0f; contraste = 1f; angulo = 0
            switchGris.isChecked = false; barraBrillo.progress = 100; barraContraste.progress = 100
            etiquetaBrillo.text = "Brillo: 0"; etiquetaContraste.text = "Contraste: 1,00"
            aplicar(); resultado.text = "Imagen: ${original?.width} × ${original?.height} px"
        } catch (_: Exception) { aviso("No se pudo abrir la imagen") }
    }
    private fun aplicar() {
        val base = original ?: return
        val filtro = ColorMatrix().apply { setSaturation(if (gris) 0f else 1f) }
        val desplazamiento = brillo + 128f * (1f - contraste)
        filtro.postConcat(ColorMatrix(floatArrayOf(
            contraste,0f,0f,0f,desplazamiento, 0f,contraste,0f,0f,desplazamiento,
            0f,0f,contraste,0f,desplazamiento, 0f,0f,0f,1f,0f)))
        val nueva = Bitmap.createBitmap(base.width, base.height, Bitmap.Config.ARGB_8888)
        Canvas(nueva).drawBitmap(base, 0f, 0f, Paint().apply { colorFilter = ColorMatrixColorFilter(filtro) })
        editada = if (angulo == 0) nueva else Bitmap.createBitmap(nueva, 0, 0, nueva.width, nueva.height, Matrix().apply { postRotate(angulo.toFloat()) }, true)
        imagen.setImageBitmap(editada)
    }
    private fun comparar() {
        val bmp = editada ?: return aviso("Selecciona una foto primero")
        val datos = StringBuilder("Formato · Calidad · KB · ms\n")
        val formatos = listOf("JPEG" to Bitmap.CompressFormat.JPEG, "PNG" to Bitmap.CompressFormat.PNG, "WebP" to Bitmap.CompressFormat.WEBP_LOSSY)
        for ((nombre, formato) in formatos) for (calidad in listOf(100, 80, 50)) {
            val inicio = SystemClock.elapsedRealtimeNanos()
            val bytes = ByteArrayOutputStream().use { bmp.compress(formato, calidad, it); it.size() }
            val ms = (SystemClock.elapsedRealtimeNanos() - inicio) / 1_000_000.0
            datos.append("%s · %d · %.1f · %.2f\n".format(nombre, calidad, bytes / 1024.0, ms))
        }
        resultado.text = datos; Log.d("E5_IMAGEN", datos.toString())
    }
    private fun guardar() {
        val bmp = editada ?: return aviso("Selecciona una foto primero")
        var uri: Uri? = null
        try {
            val valores = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, "UD3_${System.currentTimeMillis()}.jpg")
                put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/UD3")
                put(MediaStore.Images.Media.IS_PENDING, 1)
            }
            val destino = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, valores) ?: error("No hay destino")
            uri = destino
            val ok = contentResolver.openOutputStream(destino)?.use { bmp.compress(Bitmap.CompressFormat.JPEG, 90, it) } ?: false
            check(ok)
            contentResolver.update(destino, ContentValues().apply { put(MediaStore.Images.Media.IS_PENDING, 0) }, null, null)
            aviso("Guardada en Pictures/UD3")
        } catch (_: Exception) { uri?.let { contentResolver.delete(it, null, null) }; aviso("No se pudo guardar") }
    }
}
