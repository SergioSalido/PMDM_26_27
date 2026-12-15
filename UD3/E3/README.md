# E3 · Reproductor de vídeo

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código (pendientes de comprobar en el emulador)

- Nivel 1: PlayerView y vídeo local al abrir la aplicación.
- Nivel 2: vídeo local y remoto, anterior/siguiente y estados en español.
- Reto: subtítulos WebVTT, gestión de errores con Reintentar y posición guardada al girar.

## Secuencia de estados de Logcat

Filtro: `E3_VIDEO`.

Secuencia esperada: Cargando… → Listo → Terminado. También puede aparecer En espera. En red puede volver a Cargando… durante el buffering.

**Secuencia observada:** pendiente de copiar desde Logcat tras ejecutar la aplicación.

## Cómo funciona

ExoPlayer reproduce el vídeo y PlayerView lo muestra. MediaItem contiene su URI y los subtítulos. Player.Listener comunica estados y errores. Se guarda la posición en milisegundos antes de liberar el reproductor. El vídeo local incluido es un recurso de prueba generado de 12 segundos.

## Pruebas pendientes

Comprueba reproducción automática, subtítulos y conservación de posición al girar. Cambia al vídeo remoto con conexión y prueba Reintentar después de provocar un error de red. La disponibilidad de la URL externa no se ha verificado.

## Captura de pantalla

Pendiente de añadir una captura real de la ejecución: guardar como `captura.png` y añadir `![Captura](captura.png)`.
