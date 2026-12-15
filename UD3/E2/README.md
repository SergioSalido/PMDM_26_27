# E2 · Lista de reproducción

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código

- Nivel 1: SeekBar con posición, duración y salto manual.
- Nivel 2: tres pistas en lista circular con anterior, siguiente y avance automático.
- Reto: prueba de pista dañada, animación de disco y recuperación de pista/posición al girar.

## ¿Qué pasa si onError devuelve false?

El error no se considera gestionado y MediaPlayer llama a OnCompletionListener si está registrado. Se devuelve true tras avisar y saltar la pista para evitar un avance duplicado.

Fuente: https://developer.android.com/reference/android/media/MediaPlayer.OnErrorListener

## Cómo funciona

Un Handler actualiza el tiempo cada 250 ms. seekTo mueve la posición. El operador módulo permite volver al principio o al final de la lista. onPrepared prepara la reproducción, onCompletion avanza y onSaveInstanceState conserva índice y posición. ObjectAnimator mueve el disco solo mientras suena. Las tres pistas WAV de 20 segundos contienen tonos generados; pista_rota.mp3 es un archivo inválido intencionadamente.

## Pruebas realizadas el 15/12/2026 (proyecto local)

- Compilación y ejecución correctas en el emulador.
- Se observó el progreso de la pista 1 (0:03 / 0:20) y el cambio a pista 2 (0:04 / 0:20).
- Se observó el giro del disco mientras avanzaba el cronómetro.
- Al probar la pista dañada, apareció el aviso «No se puede reproducir pista_rota.mp3. Se salta la pista» y la aplicación continuó con una pista válida.
- Pendiente de confirmar: salto manual, avance automático al terminar, conservación exacta de pista y posición al girar la pantalla y comprobación auditiva.

## Captura de pantalla

Recorte en alto contraste de una captura real del aviso de pista dañada:

![Pista dañada y continuación de la reproducción](captura.png)
