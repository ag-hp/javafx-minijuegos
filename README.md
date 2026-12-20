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
| `scene3` | 2. Calculadora | `GridPane` |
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

### 2. Calculadora
- `GridPane` con *Número 1* y *Número 2* (`TextField`), los botones `+ - * /` y la etiqueta **Resultado:** con el número al lado.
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

| Fondo | Texto | Dónde iría |
|---|---|---|
| <img src="https://img.shields.io/badge/%23000000-000000?style=flat" alt="#000000"> Negro | <img src="https://img.shields.io/badge/%23FFFFFF-FFFFFF?style=flat" alt="#FFFFFF"> Blanco | Fondo de **todas** las pantallas, con títulos y etiquetas en blanco |
| <img src="https://img.shields.io/badge/%234CAF50-4CAF50?style=flat" alt="#4CAF50"> Verde | <img src="https://img.shields.io/badge/%231B5E20-1B5E20?style=flat" alt="#1B5E20"> Verde oscuro | Botón *Pilla al topo* y botón *Topo* |
| <img src="https://img.shields.io/badge/%232196F3-2196F3?style=flat" alt="#2196F3"> Azul | <img src="https://img.shields.io/badge/%230D47A1-0D47A1?style=flat" alt="#0D47A1"> Azul marino | Botón *Calculadora* y botones `+ - * /` |
| <img src="https://img.shields.io/badge/%23FFCA28-FFCA28?style=flat" alt="#FFCA28"> Amarillo ámbar | <img src="https://img.shields.io/badge/%238D6E00-8D6E00?style=flat" alt="#8D6E00"> Mostaza oscuro | Botón *Piedra, papel o tijera* y los 3 botones para elegir |
| <img src="https://img.shields.io/badge/%23F06292-F06292?style=flat" alt="#F06292"> Rosa | <img src="https://img.shields.io/badge/%23880E4F-880E4F?style=flat" alt="#880E4F"> Granate | Botón *Quiz* y respuestas A / B / C |
| <img src="https://img.shields.io/badge/%234CAF50-4CAF50?style=flat" alt="#4CAF50"> Verde | <img src="https://img.shields.io/badge/%23FFFFFF-FFFFFF?style=flat" alt="#FFFFFF"> Blanco | Botón *Siguiente* |
| <img src="https://img.shields.io/badge/%23607D8B-607D8B?style=flat" alt="#607D8B"> Gris azulado | <img src="https://img.shields.io/badge/%23FFFFFF-FFFFFF?style=flat" alt="#FFFFFF"> Blanco | Botones *Reiniciar* |
| <img src="https://img.shields.io/badge/%23F44336-F44336?style=flat" alt="#F44336"> Rojo | <img src="https://img.shields.io/badge/%23FFFFFF-FFFFFF?style=flat" alt="#FFFFFF"> Blanco | Todos los botones *Volver* |

---

## Código

Todo el código está en [`MinigameApplication.java`](src/main/java/com/agarcia/minijuegos/MinigameApplication.java).
