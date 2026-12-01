# Práctica 3 – Información institucional UTEQ con Supabase en Android

Aplicación Android nativa (Kotlin) que consulta un proyecto de **Supabase** con el SDK `supabase-kt` y muestra información de la Universidad Técnica Estatal de Quevedo (UTEQ) en tres listados con `ListView` y **adaptadores personalizados**: noticias, resúmenes semanales en YouTube y revista mensual. Las imágenes se cargan desde Internet con **Glide** y los enlaces se abren con un `Intent`.

## ¿Qué hace?

La app inicia en un menú (`MenuActivity`) con cuatro opciones:

| Pantalla | Tabla | Consulta | Datos de cada elemento |
|---|---|---|---|
| **Noticias UTEQ** (`NoticiasActivity`) | `noticias` | Últimas 10, `fecha_publicacion` descendente | Categoría (con el color de `datos_api`), titular, imagen de portada, fecha y enlace "Leer noticia completa" |
| **Resúmenes semanales** (`VideosActivity`) | `videos_youtube` | Últimos 10, `fecha_publicacion` descendente | Título, portada con ícono de reproducción, fecha y enlace al video |
| **Revista mensual** (`RevistasActivity`) | `revistas` | Últimas 10, `anio` y `mes` descendente | Portada a la izquierda; título, año, mes y enlace a la derecha |
| **Práctica: alumnos y materias** (`MainActivity`) | `alumnos`, `materias` | Nivel → materias; alumnos por `nombres` | Selectores Material, `ListView` con `SimpleAdapter` y foto circular |

Detalles de comportamiento:

- Cada listado muestra un indicador de progreso mientras carga y un mensaje si no hay registros.
- Los enlaces se abren con `Intent.ACTION_VIEW`; en los videos, tanto el enlace como la portada abren YouTube (o el navegador).
- Los errores de Supabase (`RestException`) se muestran en un diálogo; los de red, en un mensaje.
- Los colores siguen la identidad de la UTEQ (verde y dorado, valores aproximados definidos en `res/values/colors.xml`).

## Estructura del proyecto

```
appsupabase_guia_2/app/src/main/java/com/uteq/software/appsupabase_guia_2/
├── MenuActivity.kt            # Pantalla de inicio con las opciones
├── BaseListaActivity.kt       # Base común: título, consulta, progreso y errores
├── NoticiasActivity.kt        # Lista de noticias
├── VideosActivity.kt          # Lista de videos de YouTube
├── RevistasActivity.kt        # Lista de revistas
├── MainActivity.kt            # Práctica anterior: niveles, materias y alumnos
├── adapters/
│   ├── NoticiaAdapter.kt      # Adaptador personalizado (ViewHolder + Glide)
│   ├── VideoAdapter.kt
│   └── RevistaAdapter.kt
├── data/SupabaseManager.kt    # Cliente Supabase (singleton) con Postgrest
├── models/                    # Un modelo @Serializable por tabla
│   ├── Noticia.kt  VideoYoutube.kt  VideoTiktok.kt  Revista.kt
│   ├── Facultad.kt  Carrera.kt  Materia.kt  Alumno.kt
└── utils/
    ├── SupabaseErrorHandler.kt  # Diálogo Material para RestException
    └── UiUtils.kt               # Abrir enlaces, formato de fecha, carga de imágenes
```

Layouts en `res/layout/`: `activity_menu`, `activity_lista` (compartido por las tres listas), `item_noticia`, `item_video`, `item_revista`, `activity_main` e `item_alumno`.

### Modelos por tabla

Todos los campos, salvo `id`, son opcionales. Las columnas con guion bajo se mapean con `@SerialName`; `datos_api` (jsonb) se lee como `JsonElement`.

| Tabla | Modelo | Campos |
|---|---|---|
| `noticias` | `Noticia` | `titulo`, `categoria`, `fechaPublicacion`, `url`, `imagen`, `datosApi` |
| `videos_youtube` | `VideoYoutube` | `titulo`, `fechaPublicacion`, `url`, `imagen`, `datosApi` |
| `videos_tiktok` | `VideoTiktok` | `titulo`, `fechaPublicacion`, `url`, `imagen`, `datosApi` |
| `revistas` | `Revista` | `titulo`, `anio`, `mes`, `url`, `imagen`, `datosApi` |
| `facultades` | `Facultad` | `codigo`, `nombre`, `url`, `datosApi` |
| `carreras` | `Carrera` | `codigo`, `nombre`, `facultadCodigo`, `url`, `imagen`, `datosApi` |
| `materias` | `Materia` | `nombre`, `nivel` |
| `alumnos` | `Alumno` | `nombres`, `correo`, `telefono`, `paralelo`, `foto` |

`Noticia.colorCategoria` lee `datos_api.objCategoriaNotc.gtColorIdentf` (por ejemplo `#CA9E12`) para colorear la etiqueta de la categoría.

## Tecnologías

- Kotlin + Android (AppCompat, Material 3, ConstraintLayout), `minSdk 34`, `compileSdk/targetSdk 37`
- [supabase-kt](https://github.com/supabase-community/supabase-kt) 3.6.0 (`postgrest-kt`)
- Ktor Client Android 3.5.0
- kotlinx-serialization-json 1.9.0
- [Glide](https://github.com/bumptech/glide) 4.16.0 para las imágenes
- Corrutinas con `lifecycleScope`

## Cómo ejecutarlo

1. Abrir la carpeta `appsupabase_guia_2` (no la carpeta superior) en Android Studio.
2. Sincronizar Gradle.
3. Tener en Supabase las tablas `noticias`, `videos_youtube`, `revistas` (y `alumnos`/`materias` para la práctica anterior) con una política RLS que permita `SELECT` a la clave pública.
4. Ejecutar en un emulador o dispositivo con Android 14 (API 34) o superior.

> La URL y la clave en `SupabaseManager.kt` son la clave *publishable* (pensada para ser pública); nunca se usa `service_role` en Android. Para otros proyectos conviene moverlas a `local.properties`/`BuildConfig`.

## Evidencias

### Noticias UTEQ
Últimas noticias con categoría, titular, portada, fecha y enlace.

![Lista de noticias](docs/evidencia-noticias.png)

### Resúmenes semanales UTEQ
Videos de YouTube con portada, título, fecha y enlace.

![Lista de videos](docs/evidencia-videos.png)

### Revista mensual UTEQ
Portada a la izquierda e información de la edición a la derecha.

![Lista de revistas](docs/evidencia-revistas.png)

### Desarrollo en Android Studio
Estructura del proyecto (`adapters`, `data`, `models`, `utils` y las actividades), el diseño `item_revista.xml` y el emulador ejecutando la app.

![Android Studio con el proyecto y el emulador](docs/evidencia-android-studio.png)
