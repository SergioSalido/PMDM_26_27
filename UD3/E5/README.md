# E5 · Editor de fotografías

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código

- Nivel 1: selector del sistema, carga reducida e interruptor de grises.
- Nivel 2: brillo, contraste y rotación de 90 grados.
- Reto: comparativa JPEG, PNG y WebP a calidades 100, 80 y 50; exportación a Pictures/UD3 con MediaStore.

## Tabla de tamaños y tiempos

Mediciones reales obtenidas el 15/12/2026 en el emulador, con una imagen de 268 × 598 px editada en escala de grises, brillo -81 y contraste 1,91.

| Formato | Calidad | Tamaño (KB) | Tiempo (ms) |
|---|---:|---:|---:|
| JPEG | 100 | 36,8 | 6,76 |
| JPEG | 80 | 14,0 | 1,41 |
| JPEG | 50 | 9,9 | 1,45 |
| PNG | 100 | 33,7 | 11,93 |
| PNG | 80 | 33,7 | 10,92 |
| PNG | 50 | 33,7 | 11,22 |
| WebP | 100 | 17,1 | 28,86 |
| WebP | 80 | 7,3 | 10,35 |
| WebP | 50 | 5,6 | 8,39 |

PNG ignora el parámetro calidad porque utiliza compresión sin pérdida. Para una galería de fotos usaría JPEG o WebP con pérdida, según compatibilidad y tamaño. Para un icono transparente usaría PNG, porque conserva el canal alfa y no introduce pérdidas.

## Cómo funciona

BitmapFactory lee primero las dimensiones y luego decodifica con inSampleSize para consumir menos memoria. Se asegura un lado mayor inferior a 1080 píxeles. ColorMatrix modifica colores, brillo y contraste; Matrix rota el bitmap. MediaStore guarda la foto editada en la galería. El filtro de Logcat es `E5_IMAGEN`.

## Pruebas realizadas el 15/12/2026 (proyecto local)

- Compilación y ejecución en el emulador.
- Se seleccionó una imagen y se mostró con dimensiones de 268 × 598 px.
- Se observaron los cambios de brillo (-81), contraste (1,91), rotación y escala de grises.
- Se ejecutó la comparativa de los nueve ajustes de formato y calidad. En esta prueba WebP obtuvo los tamaños más bajos y JPEG los tiempos más cortos; PNG mantuvo el mismo tamaño.
- Se pulsó Guardar JPEG en galería y se observó el aviso «Guardada en Pictures/UD3».
- Logcat (15/12/2026, 12:25:50.199, etiqueta E5_IMAGEN): `inSampleSize=4; 268x598`. La reducción de carga queda comprobada; el lado mayor de la imagen resultante es 598 px, inferior a 1080 px.
- Pendiente únicamente de esta práctica: abrir el archivo exportado en la galería para verificarlo de forma independiente.

## Captura de pantalla

Recorte en alto contraste de una captura real del editor:

![Imagen editada](captura.png)

![Mediciones reales de formatos (recorte en alto contraste)](comparativa.png)

![Confirmación de guardado (recorte en escala de grises)](guardado.png)

![Registro real de Logcat (recorte en alto contraste)](logcat.png)
