
# DiccionarioApp

Aplicación móvil para Android desarrollada en **Java** utilizando **Android Studio** y **SQLite**. Permite registrar, consultar, buscar, editar y eliminar palabras junto con sus definiciones de manera local en el dispositivo. Además, usa el **GPS** para guardar dónde se aprendió cada palabra, el **sensor de luz** para cambiar entre modo oscuro y modo claro según la iluminación y la **bocina** para el sonido de bienvenida.

**Integrantes:** José Ramón López Gasca y Joaquín Blanca Barranco
**Materia:** ISW211 – Programación de Dispositivos Móviles (UPAEP)

## Problema que atiende

Quien estudia un idioma o una materia técnica acumula términos nuevos que suelen quedar dispersos en cuadernos, notas o capturas de pantalla. Mi Diccionario concentra esas palabras en un diccionario personal que funciona sin internet, recuerda dónde se aprendió cada término y facilita el repaso.

## Características principales

* **Pantalla de inicio (`PantallaCarga`):** Muestra el logotipo de la aplicación sobre un fondo personalizado durante unos segundos antes de redirigir automáticamente a la pantalla principal.
* **Listado y búsqueda en tiempo real (`MainActivity`):** Muestra todas las palabras almacenadas mediante un `RecyclerView` y permite filtrarlas dinámicamente usando un `SearchView`.
* **Gestión completa de registros (CRUD):**
  * **Agregar (`MainActivity2`):** Formulario para guardar nuevas palabras y sus definiciones.
  * **Visualizar (`VerActivity`):** Pantalla de detalle para consultar la información completa de una palabra seleccionada.
  * **Editar y eliminar (`editarActivity` / `VerActivity`):** Opciones para modificar el contenido existente o eliminar registros de la base de datos.
* **Almacenamiento local:** Persistencia de datos en el dispositivo mediante SQLite sin necesidad de conexión a internet.

## Tecnologías móviles del dispositivo

| Recurso | Dónde | Qué hace |
| --- | --- | --- |
| **GPS** (`LocationManager`) | `MainActivity2` | Al registrar una palabra obtiene la latitud y longitud actuales (GPS o red) y las guarda junto con la palabra. Pide el permiso de ubicación en tiempo de ejecución. |
| **Mapa** (Intent `geo:`) | `VerActivity` | Muestra dónde se registró la palabra y el botón **Ver en mapa** abre la app de mapas con un marcador en ese punto. |
| **Sensor de luz** (`SensorManager`, `TYPE_LIGHT`) | `MainActivity` | Mide la iluminación en lux. Con menos de 15 lx activa el **modo oscuro** y con más de 40 lx el **modo claro** (`AppCompatDelegate.setDefaultNightMode`). Entre 15 y 40 lx conserva el modo actual para que la pantalla no parpadee. El sensor se registra en `onResume()` y se libera en `onPause()`. |
| **Bocina** (`MediaPlayer`) | `PantallaCarga` | Reproduce `res/raw/jet.mp3` al abrir la aplicación. |

**Permisos:** `ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`. Si el usuario no da el permiso, la palabra se guarda sin ubicación.

**Base de datos:** versión 2 de `Diccionario.db`. La tabla `t_palabras` tiene las columnas `id`, `palabra`, `definicion`, `latitud` y `longitud`. Al actualizar desde la versión 1, `onUpgrade()` agrega las dos columnas nuevas con `ALTER TABLE` sin borrar las palabras existentes.

## Estructura del proyecto

```text
app/src/main/java/com/example/myapplication/
├── adaptadores/
│   └── listaPalabrasAdapter.java   # Adaptador para el RecyclerView y lógica de filtrado
├── db/
│   ├── DbHelper.java               # Creación y actualización de la base de datos SQLite
│   └── DbPalabras.java             # Operaciones CRUD
├── entidades/
│   └── Palabras.java               # Modelo de datos (ID, palabra, definición, latitud, longitud)
├── PantallaCarga.java              # Actividad inicial (Splash) con sonido
├── MainActivity.java               # Lista, buscador y sensor de luz (modo oscuro/claro)
├── MainActivity2.java              # Alta de palabras con ubicación GPS
├── VerActivity.java                # Detalle, mapa y opción de borrado
└── editarActivity.java             # Pantalla para editar palabras existentes
```

## Tecnologías utilizadas

* **Lenguaje:** Java
* **Entorno de desarrollo:** Android Studio
* **Base de datos:** SQLite (`SQLiteOpenHelper`)
* **Componentes de interfaz:** `ConstraintLayout`, `RelativeLayout`, `RecyclerView`, `SearchView`, `FloatingActionButton`
* **Recursos del dispositivo:** `LocationManager` (GPS), `SensorManager` (sensor de luz), `AppCompatDelegate` (modo oscuro), `MediaPlayer` (audio), Intent `geo:` (mapas)

## Documentación

* `docs/modelo_bd.sql`: script de creación de la tabla `t_palabras` (versión 2).
* `docs/diagrama_bd.png`: diagrama del modelo de base de datos.
* `docs/prototipos.png`: prototipo de baja fidelidad de las pantallas y su navegación.

## Cómo ejecutar el proyecto

1. Clona este repositorio en tu computadora:
   ```bash
   git clone https://github.com/Joaquinb-b/DiccionarioApp.git
   ```
2. Abre **Android Studio** y selecciona **File > Open** buscando la carpeta `DiccionarioApp`.
3. Espera a que **Gradle** termine de sincronizar las dependencias del proyecto.
4. Conecta un dispositivo Android (con depuración USB activada) o inicia un emulador y presiona el botón **Run** (`Shift + F10`).
5. Acepta el permiso de ubicación y activa el GPS del celular para que cada palabra guarde dónde se registró.

> El sensor de luz y el GPS se prueban mejor en un **celular real**. En el emulador se pueden simular desde *Extended controls* (ubicación y sensores virtuales). Para probar el sensor de luz basta con tapar con el dedo la parte superior del celular, junto a la cámara frontal.

## Fuentes

* Android Developers. (s.f.). *Save data using SQLite*. https://developer.android.com/training/data-storage/sqlite
* Android Developers. (s.f.). *Motion sensors*. https://developer.android.com/develop/sensors-and-location/sensors/sensors_motion
* Android Developers. (s.f.). *Request location permissions*. https://developer.android.com/develop/sensors-and-location/location/permissions
* Códigos de Programación - MR. (2021, 10 de marzo). *Crear base de datos en Android Studio (SQLite)* [Video]. YouTube. https://www.youtube.com/watch?v=iWQIXjQ8ucA
