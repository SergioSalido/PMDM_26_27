# E3 · Reproductor de vídeo

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código

- Nivel 1: PlayerView y vídeo local al abrir la aplicación.
- Nivel 2: vídeo local y remoto, anterior/siguiente y estados en español.
- Reto: subtítulos WebVTT, gestión de errores con Reintentar y posición guardada al girar.

## Secuencia de estados de Logcat

Filtro: `E3_VIDEO`.

Secuencia esperada: Cargando… → Listo → Terminado. También puede aparecer En espera. En red puede volver a Cargando… durante el buffering.

**Secuencia observada el 15/12/2026:** Cargando… → Listo → Terminado → Cargando… → Listo → Cargando… → Listo.

El primer ciclo fue registrado entre las 10:47:33 y las 10:47:45, según Logcat.

## Cómo funciona

ExoPlayer reproduce el vídeo y PlayerView lo muestra. MediaItem contiene su URI y los subtítulos. Player.Listener comunica estados y errores. Se guarda la posición en milisegundos antes de liberar el reproductor. El vídeo local incluido es un recurso de prueba generado de 12 segundos.

## Pruebas realizadas el 15/12/2026 (proyecto local)

- Compilación y ejecución en el emulador.
- Vídeo local visible con subtítulos y estado Listo.
- Cambio al vídeo en red: se muestra el vídeo y el estado Listo.
- Secuencia de estados confirmada en Logcat, incluyendo Terminado.
- Pendiente: conservación exacta de posición al girar y recuperación de un error real con Reintentar.

## Capturas

Recortes en alto contraste de capturas reales de la prueba local.

![Vídeo en red](captura.png)

![Logcat E3_VIDEO](logcat.png)
