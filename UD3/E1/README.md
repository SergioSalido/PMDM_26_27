# E1 · Botonera de sonidos

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código

- Nivel 1: tres botones de 80 dp y un único SoundPool con efectos simultáneos.
- Nivel 2: música en bucle con Play/Pausa y volumen 0–100 %.
- Reto: velocidad de 0,5x a 2x, silencio y recursos creados en onStart y liberados en onStop.

## ¿Qué hace setMaxStreams()?

Indica el número máximo de efectos que SoundPool puede reproducir a la vez. Con 5 se pueden solapar varios efectos; no limita el número de archivos cargados.

## Cómo funciona

SoundPool carga efectos cortos y los reproduce al pulsar un botón. MediaPlayer reproduce la música en bucle. La SeekBar cambia el volumen de la música de 0 a 1 y el parámetro rate cambia la velocidad de los efectos. Silencio detiene los efectos activos e impide otros nuevos.

Los recursos WAV son tonos y una melodía de prueba generados para esta práctica.

## Pruebas realizadas el 15/12/2026 (proyecto local)

- Compilación y ejecución en el emulador.
- Se muestran tres botones de efectos, Play/Pausa y los controles de volumen, velocidad y silencio.
- Se comprobó visualmente el cambio entre Play y Pausa, el volumen al 90 %, la velocidad a 1,5x y la activación/desactivación de Silencio.
- Pendiente: escuchar los efectos simultáneos y la música, y verificar la liberación de recursos al salir. El ordenador tenía la salida de audio desactivada.

## Captura de pantalla

Recorte en alto contraste de una captura real de la prueba local:

![Controles de la botonera](captura.png)
