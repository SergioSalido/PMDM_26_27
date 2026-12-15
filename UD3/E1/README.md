# E1 · Botonera de sonidos

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código (pendientes de comprobar en el emulador)

- Nivel 1: tres botones de 80 dp y un único SoundPool con efectos simultáneos.
- Nivel 2: música en bucle con Play/Pausa y volumen 0–100 %.
- Reto: velocidad de 0,5x a 2x, silencio y recursos creados en onStart y liberados en onStop.

## ¿Qué hace setMaxStreams()?

Indica el número máximo de efectos que SoundPool puede reproducir a la vez. Con 5 se pueden solapar varios efectos; no limita el número de archivos cargados.

## Cómo funciona

SoundPool carga efectos cortos y los reproduce al pulsar un botón. MediaPlayer reproduce la música en bucle. La SeekBar cambia el volumen de la música de 0 a 1 y el parámetro rate cambia la velocidad de los efectos. Silencio detiene los efectos activos e impide otros nuevos.

Los recursos WAV son tonos y una melodía de prueba generados para esta práctica.

## Pruebas pendientes

Pulsa dos botones seguidos para comprobar el solapamiento, activa la música y modifica volumen y velocidad. Activa Silencio y prueba salir de la aplicación.

## Captura de pantalla

Pendiente de añadir una captura real de la ejecución: guardar como `captura.png` y añadir `![Captura](captura.png)`.
