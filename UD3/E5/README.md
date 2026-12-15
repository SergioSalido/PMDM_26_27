# E5 · Editor de fotografías

**Alumno:** Sergio Salido García  
**Curso:** 2.º DAM

## Niveles implementados en el código

- Nivel 1: selector del sistema, carga reducida e interruptor de grises.
- Nivel 2: brillo, contraste y rotación de 90 grados.
- Reto: comparativa JPEG, PNG y WebP a calidades 100, 80 y 50; exportación a Pictures/UD3 con MediaStore.

## Tabla de tamaños y tiempos

Las mediciones de la aplicación todavía no se han obtenido. No se han inventado valores.

| Formato | Calidad | Tamaño (KB) | Tiempo (ms) |
|---|---:|---:|---:|
| JPEG | 100 | Pendiente | Pendiente |
| JPEG | 80 | Pendiente | Pendiente |
| JPEG | 50 | Pendiente | Pendiente |
| PNG | 100 | Pendiente | Pendiente |
| PNG | 80 | Pendiente | Pendiente |
| PNG | 50 | Pendiente | Pendiente |
| WebP | 100 | Pendiente | Pendiente |
| WebP | 80 | Pendiente | Pendiente |
| WebP | 50 | Pendiente | Pendiente |

PNG ignora el parámetro calidad porque utiliza compresión sin pérdida. Para una galería de fotos usaría JPEG o WebP con pérdida, según compatibilidad y tamaño. Para un icono transparente usaría PNG, porque conserva el canal alfa y no introduce pérdidas.

## Cómo funciona

BitmapFactory lee primero las dimensiones y luego decodifica con inSampleSize para consumir menos memoria. Se asegura un lado mayor inferior a 1080 píxeles. ColorMatrix modifica colores, brillo y contraste; Matrix rota el bitmap. MediaStore guarda la foto editada en la galería. El filtro de Logcat es `E5_IMAGEN`.

## Pruebas realizadas el 15/12/2026 (proyecto local)

- Compilación y ejecución en el emulador.
- Se seleccionó una imagen y se mostró con dimensiones de 268 × 598 px.
- Se observaron los cambios de brillo (-81), contraste (1,91), rotación y escala de grises.
- Pendiente: probar con una foto de más de 1080 px, verificar inSampleSize en Logcat, ejecutar la comparación de formatos y confirmar el guardado real en Pictures/UD3.

## Captura de pantalla

Recorte en alto contraste de una captura real del editor:

![Imagen editada](captura.png)
