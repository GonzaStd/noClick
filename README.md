> [!NOTE]  
> See English version [here](README_en.md)

# noClick 
![noClick-logo](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/noClick-logo-small.jpeg)

*Zero Clicks. Full access.*

Un juego top-down para PC con el objetivo de enseñar seguridad informática desde el entretenimiento.

[![Latest release](https://img.shields.io/github/v/release/GonzaStd/noClick?label=Latest%20Release&logo=github)](https://github.com/GonzaStd/noClick/releases/latest)
[![Java JDK](https://img.shields.io/badge/Java_JDK-21-orange?logo=openjdk&logoColor=white)](https://www.oracle.com/java/technologies/javase/21all-relnotes.html)
[![LibGDX](https://img.shields.io/badge/LibGDX-1.14.2-red?logo=libgdx&logoColor=white)](https://github.com/libgdx/libgdx/releases/tag/1.14.2)
[![License: PolyForm Noncommercial](https://img.shields.io/badge/License-PolyForm_Noncommercial-blue?logo=opensource&logoColor=white)](https://github.com/GonzaStd/noClick/blob/main/LICENSE)

## Desarrollador

Gonzalo Vattino ([_GonzaStd_](https://github.com/GonzaStd))

# Descripción Corta del Videojuego

Este juego busca enseñar conceptos técnicos y realistas de la forma más amigable posible. El jugador será un hacker que aprenderá conceptos y técnicas de seguridad informática de manera progresiva a medida que avanzan los niveles.

El jugador deberá analizar situaciones, tomar decisiones y aplicar los conceptos reales dentro de escenarios inspirados en la realidad, con pruebas de penetración e ingeniería social.

## Características

1. Menú para iniciar una partida, configurar música y sonido; o salir
2. Pantalla de juego con gestión de la música al pausar y reanudar.
3. Movimiento y animación del jugador, con colisiones en el mapa.
4. Autos generados con colores y patentes variables; en cada partida se selecciona uno al azar como objetivo y su patente aparece en el HUD.
5. HUD con objetivos, indicaciones contextuales para interactuar con autos cercanos, temporizador visible, muestra de dispositivos disponibles y de teclas para salir del menú y para alternar música, ventanas de instrucciones y de confirmación (por ejemplo para volver al menu).
6. Música por nivel, con opción para alternar silencio y efectos de sonido al consultar patentes, desbloquear/bloquear auto, ganar/perder. Algunos sonidos fueron obtenidos de opengameart.org y otros fueron obtenidos por diferentes medios.
7. Estructura de niveles extensible, preparada para agregar más niveles.
8. NPCs que recorren rutas hasta sus autos y accionan sus llaves durante sus rutinas.
9. Un temporizador en el HUD indica cuándo comienzan las rutinas de los NPCs y cuánto tiempo queda para terminar el ataque de repetición.
10. Diferentes tipos de fuente para muchos textos desplegados, con diferentes tamaños.
11. Spritesheet para el Jugador y para cada uno de los NPC, creados a mano por mí con una base que encontré en opengameart.org e inspirado en dos imágenes diferentes de sprites simples, generadas por IA.
12. Mapa creado en Tiled con assets de opengameart.org (ver `assets/sprites/credits.zip`)


## Screenshots
![MenuScreen.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/MenuScreen.png)
![OptionsScreen.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/OptionsScreen.png)
![GameScreen_1.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/GameScreen_1.png)
![GameScreen_2.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/GameScreen_2.png)
![GameScreen_3.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/GameScreen_3.png)
![GameScreen_4.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/GameScreen_4.png)
![DefeatScreen.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/DefeatScreen.png)
![VictoryScreen.png](https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/images/screenshots/VictoryScreen.png)

## Estado actual (v1.0.0)

El primer y único nivel por el momento es un estacionamiento donde el jugador debe encontrar un auto por su patente, ejecutar un ataque para conseguir entrar a un auto objetivo y obtener unos documentos confidenciales.

## Controles

- **Menú:** usá el mouse para seleccionar las opciones.
- **Mover al personaje:** `W` (arriba), `A` (izquierda), `S` (abajo) y `D` (derecha).
- **Interacción 1** `E`.
- **Interacción 2** `F`.
- **Activar o silenciar la música:** `M`.
- **Volver al menú:** `Esc`.

### Dispositivos
#### Nivel 1
**Software Defined Radio (SDR)** `2`.

Acciones:
- Copiar señal de apertura `C`.
- Repetir señal de apertura `R`.
- Interferir señales `J`.

---

## Video de presentación (de la v0.1.0 Unreleased)

[![Ver video de noClick en YouTube](https://img.youtube.com/vi/7QO27DjLKEA/0.jpg)](https://youtu.be/7QO27DjLKEA)

Este video pertenece a un prototipo

> [!NOTE]
> Desafortunadamente el video tiene un audio horrible.

# Tecnologías Principales

**Version de Java:** [Java 21 LTS](https://docs.oracle.com/en/java/javase/21/install/overview-jdk-installation.html)  
**Framework:** [libGDX 1.14.2](https://github.com/libgdx/libgdx/releases/tag/1.14.2)  
**Plataformas de desarrollo objetivo:** Computadoras Personales

# Wiki

[Propuesta completa](https://github.com/GonzaStd/noClick/wiki/Propuesta-%5BES%5D) en la Wiki de Github

# Como descargar y ejecutar el proyecto

## Descargar e instalar dependencias
Buscá y descargá el archivo correspondiente a tu Sistema Operativo acá (para Windows 10/11 normalmente es x86_64): https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html

Buscá, seleccioná y seguí las instrucciones para tu sistema operativo acá: https://docs.oracle.com/en/java/javase/21/install/overview-jdk-installation.html

## Ejecutar el `.jar` publicado

Con Java 21 instalado, ejecutá el siguiente comando en una terminal. Descarga el archivo en la carpeta actual y luego inicia el juego.

**Linux (Bash):**
```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/scripts/linux-get-latest-release.sh -H 'Cache-Control: no-cache, no-store' -H 'Pragma: no-cache')" && java -jar noClick.jar
```

**Windows 10/11 (PowerShell):**
```powershell
irm https://raw.githubusercontent.com/GonzaStd/noClick/refs/heads/main/.github/scripts/windows-get-latest-release.ps1 -Headers @{"Cache-Control"="no-cache, no-store"; "Pragma"="no-cache"} | iex; if ($?) { java -jar .\noClick.jar }
```

## (Opcional) Compilar desde código fuente

### Windows (x64)

> [!NOTE]
> Para abrir una terminal en Windows basta con hacer click derecho en el explorador y luego click en "Abrir en terminal".
> Deberías ver algo similar a esto: `PS C:\ruta\a\carpeta>`.

#### 1. Descargar proyecto
Realizar alguna de las dos siguientes opciones:

##### Descargar e instalar Git, y clonar repositorio

1. Descargar el `Git-{version}-64-bit.exe` de la [latest release](https://github.com/git-for-windows/git/releases/latest) del repositorio oficial de git para windows (github.com/git-for-windows/git).
2. Hacer doble click y seguir los [pasos de instalación](https://www.youtube.com/watch?v=4sw0ROVaoQ0) (es intuitivo, no es necesario ver el link del hipervínculo)
3. En la carpeta que quieras (Documentos, Escritorio) Es necesario abrir una terminal (cmd o powershell).
4. Una vez la terminal en la carpeta destino, ejecutá el siguiente comando: `git clone https://github.com/GonzaStd/noClick` y presioná enter, para clonar este repositorio en la misma carpeta.

Ó

##### Descargar y descomprimir .zip del repositorio desde Github

1. En la parte superior del repositorio hay un botón desplegable verde que dice "Code". Hacé click en él. 
2. Hacé click en la última opción que dice "Download ZIP" o "Descargar ZIP".
3. Hacé click derecho en el `.zip` que descargaste y seleccioná "Descomprimir en `\noClick`", o algo similar.


#### 2. Ejecutar el proyecto
##### Abrir terminal
Es necesario abrir una terminal (cmd o powershell) en la carpeta raíz del repositorio local. Deberías ver algo similar a esto: `PS C:\Users\<USUARIO>\Documents\noClick>`.

##### Ejecutar proyecto con gradlew
Ejecutar en la terminal una gradlew task con el siguiente comando `gradlew.bat lwjgl3:run`, el mismo compila y ejecuta el proyecto.

# Registro de cambios

Accedé al [changelog](./CHANGELOG.md)

---

<a href="https://github.com/GonzaStd/noClick">noClick</a> © 2026 by <a href="https://github.com/GonzaStd">Gonzalo Vattino</a> is licensed under <a href="[https://creativecommons.org/licenses/by-nc-sa/4.0/](https://polyformproject.org/licenses/noncommercial/1.0.0)">PolyForm Noncommercial License 1.0.0</a>
