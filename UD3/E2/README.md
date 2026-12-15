# E2 · Lista de reproducción

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código (pendientes de comprobar en el emulador)

- Nivel 1: SeekBar con posición, duración y salto manual.
- Nivel 2: tres pistas en lista circular con anterior, siguiente y avance automático.
- Reto: prueba de pista dañada, animación de disco y recuperación de pista/posición al girar.

## ¿Qué pasa si onError devuelve false?

El error no se considera gestionado y MediaPlayer llama a OnCompletionListener si está registrado. Se devuelve true tras avisar y saltar la pista para evitar un avance duplicado.

Fuente: https://developer.android.com/reference/android/media/MediaPlayer.OnErrorListener

## Cómo funciona

Un Handler actualiza el tiempo cada 250 ms. seekTo mueve la posición. El operador módulo permite volver al principio o al final de la lista. onPrepared prepara la reproducción, onCompletion avanza y onSaveInstanceState conserva índice y posición. ObjectAnimator mueve el disco solo mientras suena. Las tres pistas WAV de 20 segundos contienen tonos generados; pista_rota.mp3 es un archivo inválido intencionadamente.

## Pruebas pendientes

Reproduce la pista 1, arrastra la barra, cambia de pista y espera a que acabe. Pulsa Probar pista dañada: debe avisar y continuar. Gira la pantalla y revisa que conserva la pista.

## Captura de pantalla

Pendiente de añadir una captura real de la ejecución: guardar como `captura.png` y añadir `![Captura](captura.png)`.
