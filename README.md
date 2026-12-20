<h1 align="center">UT1 JAVAFX - MINIJUEGOS</h1>

<div align="center">
  <a href="https://www.java.com/"><img src="https://img.shields.io/badge/Java_21-ED8B00?style=flat&logo=openjdk&logoColor=white" alt="Java 21"></a>
  &nbsp;
  <a href="https://openjfx.io/"><img src="https://img.shields.io/badge/JavaFX_21.0.6-007396?style=flat&logo=openjdk&logoColor=white" alt="JavaFX 21.0.6"></a>
  &nbsp;
  <a href="https://maven.apache.org/"><img src="https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apachemaven&logoColor=white" alt="Maven"></a>
  &nbsp;
  <a href="https://www.jetbrains.com/idea/"><img src="https://img.shields.io/badge/IntelliJ_IDEA_2026.3.2-000000?style=flat&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA 2026.3.2"></a>
  &nbsp;
  <img src="https://img.shields.io/badge/Estado-Terminado-2EA043?style=flat&labelColor=1B5E20" alt="Estado: Terminado">
</div>

---

Aplicación JavaFX con un menú principal y cuatro minijuegos, cada uno en su propia `Scene`. Se cambia de pantalla con `stage.setScene(...)`.

| Escena | Pantalla | Layouts usados |
|---|---|---|
| `scene1` | Menú principal | `VBox` + `TilePane` |
| `scene2` | 1. Pilla al topo | `BorderPane` + `HBox` + `AnchorPane` |
| `scene3` | 2. Calculadora | `GridPane` + `HBox` |
| `scene4` | 3. Piedra, papel o tijera | `VBox` + `HBox` |
| `scene5` | 4. Quiz | `VBox` + `HBox` |

Todas las ventanas miden **600 × 400** px.

Para ejecutarla hay que lanzar `Launcher.java`.

---

## Cómo funciona cada pantalla

### Menú principal
- Título **"MINIJUEGOS"** arriba.
- Cuatro botones del mismo tamaño en un `TilePane` de 2 × 2: **Pilla al topo**, **Calculadora**, **Piedra, papel o tijera** y **Quiz**.

### 1. Pilla al topo
- Barra de arriba (`HBox`) con el marcador **"Has pillado X topos"**, el botón **Reiniciar** y el botón **Volver**.
- En el centro, un `AnchorPane` con el botón **Topo**: cada vez que lo pulsas suma uno y salta a una posición al azar con las anclas (`setLeftAnchor` / `setTopAnchor`).

#### Cómo salta el topo

```java
double x = random.nextInt(550);
double y = random.nextInt(328);
AnchorPane.setLeftAnchor(btnClick, x);
AnchorPane.setTopAnchor(btnClick, y);
```

- **`x`** es la distancia desde el borde **izquierdo** y **`y`** la distancia desde el borde de **arriba**, como los ejes de mates.
- `random.nextInt(550)` da un número al azar del 0 al 549, y `random.nextInt(328)` del 0 al 327.
- `setLeftAnchor` y `setTopAnchor` ponen el topo a esas distancias.
- **¿Por qué 550 y 328?** El campo donde se mueve el topo mide **600 × 354** (la barra de arriba se come el resto de los 400) y el topo mide **49 × 26**. Si al ancho le quitamos lo que mide el topo, 600 − 49 ≈ 550, y al alto, 354 − 26 = 328. Así el topo nunca se sale ni se corta.
- **¿Por qué `double`?** Las anclas piden un número con decimales. `nextInt` da un entero, pero al guardarlo en un `double` Java lo convierte solo.

### 2. Calculadora
- `GridPane` con *Número 1* y *Número 2* (`TextField`), los botones `+ - * /` en una fila (`HBox`) y la etiqueta **Resultado:** con el número al lado.
- Botón **Volver**.

### 3. Piedra, papel o tijera
- Juegas contra **Antonio**, que elige al azar con `Random`.
- Tres botones: **Piedra**, **Papel** y **Tijera**.
- Una etiqueta dice quién gana. Botón **Volver**.

### 4. Quiz
- 5 preguntas sobre JavaFX con tres respuestas (**A / B / C**).
- Botones **Siguiente**, **Reiniciar** y **Volver**.

---

## Paleta de colores (para más adelante)

| Muestra | Fondo | Texto | Dónde iría |
|---|---|---|---|
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-FFFFFF?labelColor=000000&style=flat" alt="negro y blanco"> | `black` Negro | `white` Blanco | Fondo de **todas** las pantallas, con títulos y etiquetas en blanco |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-1B5E20?labelColor=4CAF50&style=flat" alt="verde"> | `#4CAF50` Verde | `#1B5E20` Verde oscuro | Botón *Pilla al topo* y botón *Topo* |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-0D47A1?labelColor=2196F3&style=flat" alt="azul"> | `#2196F3` Azul | `#0D47A1` Azul marino | Botón *Calculadora* y botones `+ - * /` |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-8D6E00?labelColor=FFCA28&style=flat" alt="amarillo"> | `#FFCA28` Amarillo ámbar | `#8D6E00` Mostaza oscuro | Botón *Piedra, papel o tijera* y los 3 botones para elegir |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-880E4F?labelColor=F06292&style=flat" alt="rosa"> | `#F06292` Rosa | `#880E4F` Granate | Botón *Quiz* y respuestas A / B / C |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-FFFFFF?labelColor=4CAF50&style=flat" alt="verde y blanco"> | `#4CAF50` Verde | `white` Blanco | Botón *Siguiente* |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-FFFFFF?labelColor=607D8B&style=flat" alt="gris azulado y blanco"> | `#607D8B` Gris azulado | `white` Blanco | Botones *Reiniciar* |
| <img src="https://img.shields.io/badge/%20%20%20-%20%20%20-FFFFFF?labelColor=F44336&style=flat" alt="rojo y blanco"> | `#f44336` Rojo | `white` Blanco | Todos los botones *Volver* |

---

## Código

Todo el código está en [`MinigameApplication.java`](src/main/java/com/agarcia/minijuegos/MinigameApplication.java).
