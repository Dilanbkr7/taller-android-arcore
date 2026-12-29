# Taller 01 - Android nativo y realidad aumentada con ARCore

**Estudiante:** Dilan Artemio Obando Suarez  
**Institución:** Escuela Politécnica Nacional  
**Asignatura:** Desarrollo de Aplicaciones Móviles

El repositorio contiene dos aplicaciones Android nativas, sin Ionic, Flutter ni Unity:

| Carpeta | Aplicación | APK |
|---|---|---|
| [`01-primera-app`](01-primera-app) | Primera app en Kotlin con Jetpack Compose | [`primera-app-debug.apk`](apk/primera-app-debug.apk) |
| [`02-hello-ar`](02-hello-ar) | Hello AR de Google, personalizada | [`hello-ar-debug.apk`](apk/hello-ar-debug.apk) |

**Video demostrativo (máximo 2 minutos):** PENDIENTE_ENLACE_VIDEO

## Primera aplicación

- Muestra el nombre del estudiante y una imagen.
- Tiene un campo de texto y el botón **Saludar**, que muestra un saludo. Si el campo está vacío, muestra un error.
- Tiene una segunda pantalla a la que se llega con Navigation Compose.
- Conserva los datos al girar el teléfono con `rememberSaveable`.

## Realidad aumentada con ARCore

Parte del ejemplo oficial [`hello_ar_kotlin`](https://github.com/google-ar/arcore-android-sdk/tree/main/samples/hello_ar_kotlin) de Google (licencia Apache 2.0). La app detecta superficies, y al tocar una coloca un modelo 3D anclado a ese punto.

**Cambios realizados sobre el original**

| Cambio | Archivo |
|---|---|
| Colores nuevos del modelo 3D: rojo, azul marino y dorado | `assets/models/pawn_albedo.png` |
| Modelo 1,5 veces más grande | `HelloArRenderer.kt` (`OBJECT_SCALE`) |
| Contador de objetos colocados en pantalla | `HelloArRenderer.kt` y `strings.xml` |
| Interfaz y mensajes de ayuda en español | `strings.xml`, `settings_menu.xml`, `HelloArActivity.kt`, `HelloArRenderer.kt`, `ARCoreSessionLifecycleHelper.kt`, `SnackbarHelper.java` y `TrackingStateHelper.java` |
| Nombre de la app: Hello AR EPN | `strings.xml` |

## Cómo ejecutar

**Con el APK:** descargar el archivo de la carpeta `apk`, abrirlo en el teléfono y permitir la instalación de orígenes desconocidos.

**Con el código fuente:**

1. Clonar el repositorio: `git clone https://github.com/Dilanbkr7/taller-android-arcore.git`
2. En Android Studio, usar **File > Open** y elegir `01-primera-app` o `02-hello-ar`. Cada carpeta es un proyecto independiente.
3. Esperar a que termine la sincronización de Gradle.
4. Pulsar **Run**, o generar el APK con **Build > Generate App Bundles or APKs > Generate APKs**.

**Para usar Hello AR:** se necesita un [teléfono compatible con ARCore](https://developers.google.com/ar/devices) con Servicios de Google Play para RA. Hay que conceder el permiso de cámara, mover el teléfono despacio sobre una superficie con textura e iluminada, y tocar la cuadrícula cuando aparezca.

## Dependencias y versiones

| Elemento | Primera app | Hello AR |
|---|---|---|
| Android Gradle Plugin | 9.4.1 | 9.3.0 |
| Gradle | 9.6.0 | 9.5.1 |
| Kotlin | 2.2.10 | 2.1.0 (biblioteca estándar) |
| compileSdk / targetSdk | 37 / 37 | 37 / 37 |
| minSdk | 24 (Android 7.0) | 24 (Android 7.0) |
| Librerías principales | Compose BOM 2026.02.01, Material 3, Navigation Compose 2.9.8 | ARCore 1.58.0, Obj 0.4.0, Material 1.1.0 |

Requiere Android Studio Quail 4 (2026.1.4) o posterior, Android SDK Platform 37 y Build Tools 36.0.0. Se usa el JDK que gestiona Android Studio.

## Dificultades encontradas

- **Versiones de Gradle distintas.** Las dos apps usan versiones diferentes de Gradle y de su plugin. Se dejaron como proyectos independientes para no alterar el ejemplo oficial.
- **Instalación en el teléfono.** No se usó depuración USB. Se generó el APK de depuración y se envió al teléfono para instalarlo.
- **Compatibilidad con ARCore.** La realidad aumentada depende del modelo del teléfono, por lo que hay que comprobarlo en la lista oficial antes de probar.

## Capturas

| Evidencia | Imagen |
|---|---|
| SDK Manager | ![SDK Manager](capturas/01-sdk-manager.png) |
| Configuración del proyecto | ![Configuración del proyecto](capturas/02-configuracion-proyecto.png) |
| Dispositivo detectado | ![Dispositivo detectado](capturas/03-dispositivo.png) |
| Primera app: inicio | ![Inicio](capturas/04-primera-app-inicio.png) |
| Primera app: segunda pantalla | ![Segunda pantalla](capturas/05-primera-app-detalle.png) |
| Hello AR: superficie detectada | ![Superficie](capturas/06-ar-superficie.png) |
| Hello AR: objeto colocado | ![Objeto](capturas/07-ar-objeto.png) |

## Preguntas de reflexión

**1. ¿Qué diferencias encontró entre el desarrollo nativo y Flutter e Ionic?**
En Android nativo se programa en Kotlin y se accede directamente a las funciones del sistema, como la cámara o ARCore, pero la app solo sirve para Android. Flutter usa Dart y dibuja su propia interfaz, así que un mismo código funciona en Android y iOS. Ionic usa tecnologías web dentro de un WebView y necesita plugins para llegar al hardware. Jetpack Compose se parece a Flutter en que la interfaz se describe con funciones y se actualiza cuando cambia el estado.

**2. ¿Qué función cumplen Gradle y Android SDK?**
Gradle automatiza la construcción: descarga las dependencias, compila el código y genera el APK. Android SDK aporta las bibliotecas de cada versión de Android y las herramientas para compilar, instalar y depurar, como Build Tools y ADB.

**3. ¿Qué sensores utiliza una aplicación de realidad aumentada?**
Usa principalmente la cámara, el acelerómetro y el giroscopio. Algunos teléfonos añaden un sensor de profundidad, y las experiencias por ubicación usan también el GPS y el magnetómetro.

**4. ¿Qué función cumple ARCore?**
ARCore combina la imagen de la cámara con los sensores de movimiento para conocer la posición del teléfono. También detecta superficies y estima la iluminación. Con eso mantiene los objetos virtuales anclados a un punto del mundo real.

**5. ¿Qué aplicación empresarial podría desarrollar utilizando realidad aumentada?**
Una app para una tienda de muebles que muestre cada producto a tamaño real en la casa del cliente antes de comprarlo. Ayudaría a comprobar medidas y estilo, y podría reducir las devoluciones.
