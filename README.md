# GreenTrack

Aplicación Android para **registrar plantas y consultar su estado de cuidado**.

Es un ejercicio de **Programación Multimedia y Dispositivos Móviles** desarrollado con **Kotlin** y **Android Studio**.

---

## ¿Qué hace la aplicación?

GreenTrack permite:

- Ver un listado de plantas con su imagen, nombre, ubicación, último riego y estado de salud.
- Ordenar el listado deslizando hacia abajo.
- Añadir una planta nueva mediante un formulario.
- Elegir la fecha y la hora del último riego.
- Seleccionar una imagen para la planta o usar una imagen genérica.
- Consultar el detalle de una planta.
- Cambiar su estado entre **Saludable** y **Necesita atención**.
- Volver a la pantalla principal con la planta actualizada.

### Orden del listado

Al deslizar en la pantalla principal se aplica este orden:

1. Primero las plantas que **necesitan atención**.
2. Después las plantas **saludables**.
3. Dentro de cada grupo, primero las más **antiguas** y después las más recientes.

---

## Pantallas

### MainActivity

Pantalla principal. Muestra:

- Barra superior con el título **GreenTrack**.
- Botón **+** para añadir una planta.
- Lista de plantas dentro de un `SwipeRefreshLayout` y un `RecyclerView`.

Cada tarjeta muestra la imagen, el nombre, la ubicación, la fecha y hora del último riego y una pastilla con el estado de salud.

### NuevaPlantaActivity

Formulario para añadir una planta:

- Nombre.
- Ubicación.
- Notas opcionales.
- Fecha del último riego.
- Hora del último riego.
- Imagen: genérica, Monstera, Sansevieria, Pothos, Ficus o Cactus.
- Botón **Guardar planta**.

Campos obligatorios: nombre, ubicación, fecha y hora. Las notas y la imagen son opcionales.

### PlantaDetalleActivity

Muestra el detalle completo de la planta:

- Imagen grande.
- Nombre.
- Ubicación.
- Último riego.
- Notas.
- Estado de salud.
- Botón para cambiar el estado.
- Botón **Guardar cambios**.

Al guardar, la planta actualizada vuelve a `MainActivity`.

---

## Estructura del proyecto

```text
ExamenJulian_GreenTrack/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/examenjulian_greentrack/
│       │   ├── MainActivity.kt
│       │   ├── NuevaPlantaActivity.kt
│       │   ├── PlantaDetalleActivity.kt
│       │   ├── Planta.kt
│       │   ├── PlantaAdapter.kt
│       │   └── PlantasEjemplos.kt
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml
│           │   ├── activity_nueva_planta.xml
│           │   ├── activity_planta_detalle.xml
│           │   └── item_planta.xml
│           ├── values/
│           │   ├── strings.xml
│           │   ├── colors.xml
│           │   ├── dimens.xml
│           │   └── themes.xml
│           ├── drawable/
│           └── mipmap/
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## Cómo ejecutar la aplicación desde Android Studio

1. Abre la carpeta del proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Conecta un dispositivo por USB o inicia un emulador.
4. Comprueba que el dispositivo aparece en la barra superior.
5. Pulsa **Run 'app'**
6. La aplicación se abrirá en `MainActivity`.

---

## Cómo usar la aplicación

1. Abre GreenTrack. Verás la lista de plantas de ejemplo.
2. Desliza hacia abajo para volver a ordenar la lista.
3. Pulsa el botón **+** para añadir una planta.
4. Escribe el nombre y la ubicación.
5. Añade notas si quieres.
6. Pulsa **Seleccionar fecha** y elige el día del último riego.
7. Pulsa **Seleccionar hora** y elige la hora.
8. Pulsa **Seleccionar imagen** y elige una ilustración. Si no eliges ninguna, se usará la imagen genérica.
9. Pulsa **Guardar planta**.
10. Pulsa una planta de la lista para abrir su detalle.
11. Pulsa **Cambiar estado** para alternar entre Saludable y Necesita atención.
12. Pulsa **Guardar cambios** para volver a la lista con la planta actualizada.

---
