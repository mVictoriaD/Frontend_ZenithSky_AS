# ZenithSky Mobile

Aplicación Android nativa en Kotlin, siguiendo la estructura sencilla del proyecto NotesApp compartido:

- `MainActivity`: pantalla principal con accesos a Aviones, Aerolíneas y Tipos de avión.
- `DisplayAirplanesActivity`: lista y CRUD de aviones.
- `DisplayAirlinesActivity`: lista y CRUD de aerolíneas.
- `DisplayAirplaneTypesActivity`: consulta del catálogo de tipos de avión.
- `data`: entidades, DAO y base de datos Room.
- `network`: DTO de API, interfaz Retrofit y configuración de conexión.
- `repository`: sincronización entre API y Room.
- `ui/theme`: tema Material 3.

## Requisitos

- Android Studio compatible con Android 17 / API 37.
- Android SDK Platform 37 y Build Tools 37 instalados desde SDK Manager.
- JDK 17 o superior.
- Backend `ZenithSky.API` ejecutándose y accesible desde el dispositivo/emulador.

La configuración del módulo está en `app/build.gradle.kts` con `compileSdk = 37` y `targetSdk = 37`. Se deja `minSdk = 26` para admitir dispositivos anteriores a Android 17.

## 1. Configurar la URL del backend

Editar:

`app/src/main/java/com/zenithsky/mobile/network/RetrofitClient.kt`

```kotlin
object ApiConfig {
    const val BASE_URL = "http://10.0.2.2:5000/"
}
```

- Emulador Android: `10.0.2.2` representa el `localhost` de la computadora.
- Si el backend utiliza otro puerto HTTP, reemplazar `5000` por el puerto del perfil HTTP de `ZenithSky.API`.
- Teléfono físico: reemplazar `10.0.2.2` por la dirección IPv4 de la computadora en la red local y permitir el acceso en el firewall.
- Para esta configuración local se habilitó tráfico HTTP sin cifrar. Es una configuración de desarrollo; en producción se debe usar HTTPS y retirar `usesCleartextTraffic`.

El backend debe escuchar en una interfaz accesible por el emulador/dispositivo. No usar `https://localhost` como URL del emulador: el certificado de desarrollo de ASP.NET Core normalmente no es confiable para Android.

## 2. Rutas REST utilizadas

| Operación | Endpoint | Uso en la app |
|---|---|---|
| GET | `/api/airplanes` | Listar/sincronizar aviones |
| POST | `/api/airplanes` | Registrar avión |
| PUT | `/api/airplanes/{id}` | Actualizar avión |
| DELETE | `/api/airplanes/{id}` | Eliminar avión |
| GET | `/api/airlines` | Listar/sincronizar aerolíneas |
| POST | `/api/airlines` | Registrar aerolínea |
| PUT | `/api/airlines/{id}` | Actualizar aerolínea |
| DELETE | `/api/airlines/{id}` | Eliminar aerolínea |
| GET | `/api/airplane-types` | Consultar catálogo de tipos |

**Verificar la ruta del catálogo:** el proyecto móvil supone que el controlador de tipos está publicado como `api/airplane-types`. Si tu `AirplaneTypesController` usa otra ruta, cambia únicamente la anotación `@GET("api/airplane-types")` de `ZenithApi.kt`.

El catálogo de tipos se implementa como consulta, porque el alcance conocido del backend lo define como catálogo. La app no presenta botones de alta, edición o eliminación de tipos sin endpoints de escritura confirmados.

## 3. JSON de los formularios

Avión (POST/PUT):

```json
{
  "capacity": 180,
  "typeId": 1,
  "airlineId": 1
}
```

Aerolínea (POST/PUT):

```json
{
  "iata": "ZZ",
  "airlineName": "ZenithSky Airlines",
  "baseAirport": 1
}
```

Los IDs de tipo y aerolínea se eligen desde los catálogos que la app descarga. El ID del aeropuerto base se introduce manualmente; consultar `GET /api/airports` en Swagger para utilizar un ID que exista.

## 4. Room y funcionamiento sin conexión

La base local `ZenithSky.db` contiene las tablas `airplanes`, `airlines` y `airplane_types`. Al abrir cada sección, la app solicita los datos remotos y reemplaza la copia local cuando la descarga termina correctamente. Las pantallas observan Room con `Flow`, así que presentan los últimos datos guardados si la API no está disponible.

Las altas, modificaciones y eliminaciones se envían primero al backend. Después de una respuesta exitosa, la app vuelve a consultar la lista y actualiza Room. Por lo tanto, el backend sigue siendo la fuente principal de verdad.

## 5. Abrir en Android Studio

1. Descomprimir el proyecto.
2. Abrir la carpeta `ZenithSkyMobile` (no solo la carpeta `app`).
3. Configurar/instalar Android SDK 37 desde SDK Manager.
4. Revisar `ApiConfig.BASE_URL` y el puerto HTTP del backend.
5. Esperar la sincronización de Gradle y ejecutar en un emulador o dispositivo.

## Nota de compatibilidad con el backend

Los DTO Retrofit reflejan los DTO que ya definimos para ZenithSky: `AirplaneDto`, `AirplaneRequestDto`, `AirlineDto`, `AirlineRequestDto` y `AirplaneTypeDto`. Si se cambia el nombre de alguna propiedad JSON o la ruta de los controladores, se debe actualizar `ApiModels.kt` o `ZenithApi.kt` respectivamente.
