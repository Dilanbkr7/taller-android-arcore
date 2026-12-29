# Taller 01 - Android nativo y realidad aumentada con ARCore

**Estudiante:** Dilan Obando  
**Institución:** Escuela Politécnica Nacional  
**Asignatura:** Desarrollo de Aplicaciones Móviles

El repositorio contiene dos aplicaciones Android nativas, sin Ionic, Flutter ni Unity:

| Carpeta | Aplicación | APK |
|---|---|---|
| [`01-primera-app`](01-primera-app) | Primera app en Kotlin con Jetpack Compose | [`primera-app-debug.apk`](apk/primera-app-debug.apk) |
| [`02-hello-ar`](02-hello-ar) | Hello AR de Google, personalizada | [`hello-ar-debug.apk`](apk/hello-ar-debug.apk) |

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
- **Instalación en el teléfono.** No se usó depuración USB. La primera app se ejecutó en un emulador, y los APK de depuración se enviaron al teléfono para instalarlos.
- **Detección de superficies.** ARCore reconoció bien el piso de madera, que tiene textura. En las pruebas, la cuadrícula se formó sobre el piso y no sobre la mesa blanca y lisa, porque ofrece pocos puntos de referencia.

## Capturas

### Configuración del entorno

<img src="capturas/01-sdk-manager.png" alt="SDK Manager de Android Studio" width="700">

SDK Manager de Android Studio con la plataforma Android 17 (API 37.0) instalada, que es la que usan las dos apps para compilar.

### Configuración del proyecto

<img src="capturas/02-configuracion-proyecto.png" alt="Configuración del proyecto en Android Studio" width="700">

Creación de la primera app en Android Studio con la plantilla Empty Activity, Jetpack Compose, API mínima 24 y Kotlin DSL.

### Dispositivo detectado

<img src="capturas/03-dispositivo-detectado.png" alt="Emulador detectado en Android Studio" width="700">

Emulador Medium Phone detectado en Android Studio, con PrimeraApp compilada, instalada y en ejecución.

### Primera aplicación en el teléfono

| Instalación | Pantalla de inicio | Campo de texto |
|:---:|:---:|:---:|
| <img src="capturas/04-primera-app-instalada.png" alt="Instalación" width="240"> | <img src="capturas/05-primera-app-inicio.png" alt="Pantalla de inicio" width="240"> | <img src="capturas/06-primera-app-escribiendo.png" alt="Campo de texto" width="240"> |
| El APK de depuración se instala en el teléfono. | Muestra la imagen, el nombre del estudiante, el campo de texto y los botones. | El usuario escribe un nombre. |

| Acción del botón | Segunda pantalla |
|:---:|:---:|
| <img src="capturas/07-primera-app-saludo.png" alt="Acción del botón" width="240"> | <img src="capturas/08-primera-app-segunda-pantalla.png" alt="Segunda pantalla" width="240"> |
| Al pulsar Saludar aparece el saludo con el nombre escrito. | Se abre con la navegación y conserva el saludo. |

### Realidad aumentada en el teléfono

| Instalación | Permiso de cámara | Superficie detectada |
|:---:|:---:|:---:|
| <img src="capturas/09-ar-instalada.png" alt="Instalación" width="240"> | <img src="capturas/10-ar-permiso-camara.png" alt="Permiso de cámara" width="240"> | <img src="capturas/11-ar-superficie-detectada.jpg" alt="Superficie detectada" width="240"> |
| El APK de Hello AR EPN se instala en el teléfono. | La app pide acceso a la cámara, necesario para ARCore. | La cuadrícula marca el piso reconocido y el mensaje invita a tocarlo. |

| Objetos anclados | Más objetos | Opciones |
|:---:|:---:|:---:|
| <img src="capturas/12-ar-dos-objetos.jpg" alt="Objetos anclados" width="240"> | <img src="capturas/13-ar-cinco-objetos.jpg" alt="Más objetos" width="240"> | <img src="capturas/14-ar-colocacion-instantanea.jpg" alt="Opciones" width="240"> |
| Dos modelos con los colores personalizados y el contador en 2. | Cinco modelos sobre el plano, vistos desde otra posición. | Menú de colocación instantánea traducido al español. |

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
