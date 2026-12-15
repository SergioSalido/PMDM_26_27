# E4 · Grabadora de notas de voz

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM  
**Fecha:** 15/12/2026

## Niveles implementados

- **Nivel 1:** solicitud del permiso `RECORD_AUDIO` al pulsar Grabar y gestión de la denegación.
- **Nivel 2:** grabación en formato M4A (contenedor MPEG-4 y codificación AAC), nombre con fecha y hora, tamaño en KB y opción de escuchar la última nota.
- **Reto:** cronómetro, medidor de nivel cada 100 ms, descarte de grabaciones de menos de un segundo y parada al pasar a segundo plano.

## Ruta en Device Explorer

Carpeta `com.salido.ud3.e4/files`. Ruta de almacenamiento interno de la aplicación:

```text
/data/data/com.salido.ud3.e4/files/nota_20261215_090630.m4a
```

En Device Explorer aparecen dos archivos: `nota_20261215_090141.m4a` (42,2 KB) y `nota_20261215_090630.m4a` (10,6 KB).

## Pruebas realizadas

- El proyecto local compila y se ejecuta en el emulador.
- Se muestra la solicitud del permiso del micrófono.
- Se guarda una grabación de 26 segundos y se muestra su tamaño.
- El cronómetro avanza y se detiene.
- Las grabaciones de menos de un segundo se descartan con un aviso.
- Al pasar a segundo plano, la grabación se detiene (prueba de 4 segundos).
- La reproducción con sonido y la respuesta del medidor a la voz quedan pendientes de comprobar, porque el ordenador no dispone de micrófono. La denegación del permiso tampoco se ha probado durante estas pruebas.

## Cómo funciona

`MediaRecorder` graba desde el micrófono y guarda el archivo. `MediaPlayer` reproduce la última nota. El cronómetro y el nivel se actualizan periódicamente; `onStop()` detiene la grabación cuando la actividad pasa a segundo plano. Los archivos se guardan en el almacenamiento interno de la app.

## Abrir el proyecto

Abrir la carpeta UD3/E4 en Android Studio, sincronizar Gradle y ejecutar el módulo app en un emulador con API 33 o superior. Se utiliza AGP 9.0.1 y compileSdk 36. Si el IDE solicita un Gradle Wrapper, generarlo con una instalación compatible de Gradle o utilizar la configuración de Gradle del IDE.

## Capturas reales

Las imágenes son recortes de las capturas del emulador y Device Explorer, reducidas para conservar las evidencias esenciales.

### Grabación guardada

![Grabación guardada](captura.png)

### Device Explorer

![Archivos de audio](device-explorer.png)

### Descarte de una grabación corta

![Grabación descartada](grabacion-descartada.png)

### Permiso de micrófono

![Solicitud de permiso](permiso.png)
