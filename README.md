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

En cada muestra, el cuadrado de la **izquierda es el fondo** y el de la **derecha es el color del texto**.

| Muestra | Fondo | Texto | Dónde iría |
|---|---|---|---|
| <img src="colores/negro-blanco.svg" alt="negro y blanco" height="18"> | `black` Negro | `white` Blanco | Fondo de **todas** las pantallas, con títulos y etiquetas en blanco |
| <img src="colores/verde.svg" alt="verde" height="18"> | `#4CAF50` Verde | `#1B5E20` Verde oscuro | Botón *Pilla al topo* y botón *Topo* |
| <img src="colores/azul.svg" alt="azul" height="18"> | `#2196F3` Azul | `#0D47A1` Azul marino | Botón *Calculadora* y botones `+ - * /` |
| <img src="colores/amarillo.svg" alt="amarillo" height="18"> | `#FFCA28` Amarillo ámbar | `#8D6E00` Mostaza oscuro | Botón *Piedra, papel o tijera* y los 3 botones para elegir |
| <img src="colores/rosa.svg" alt="rosa" height="18"> | `#F06292` Rosa | `#880E4F` Granate | Botón *Quiz* y respuestas A / B / C |
| <img src="colores/verde-blanco.svg" alt="verde y blanco" height="18"> | `#4CAF50` Verde | `white` Blanco | Botón *Siguiente* |
| <img src="colores/gris-blanco.svg" alt="gris azulado y blanco" height="18"> | `#607D8B` Gris azulado | `white` Blanco | Botones *Reiniciar* |
| <img src="colores/rojo-blanco.svg" alt="rojo y blanco" height="18"> | `#f44336` Rojo | `white` Blanco | Todos los botones *Volver* |

---

## Código

```java
package com.agarcia.minijuegos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Random;

public class MinigameApplication extends Application {
    Random random = new Random(); // Lo uso para el topo y para Antonio

    int clicks = 0;
    int question = 1; // En qué pregunta va el quiz
    int score = 0;
    int correctOption = 2; // La respuesta buena: 1 = A, 2 = B, 3 = C

    // El stage es la ventana
    @Override
    public void start(Stage stage) {

        // PÁGINA 1 (scene1): MENÚ
        VBox menuRoot = new VBox();
        TilePane menuButtons = new TilePane();

        Label lblTitle = new Label("MINIJUEGOS");

        Button btnGame1 = new Button("Pilla al topo");
        Button btnGame2 = new Button("Calculadora");
        Button btnGame3 = new Button("Piedra, papel o tijera");
        Button btnGame4 = new Button("Quiz");

        menuButtons.getChildren().addAll(
                btnGame1,
                btnGame2,
                btnGame3,
                btnGame4
        );

        menuRoot.getChildren().addAll(
                lblTitle,
                menuButtons
        );

        btnGame1.setMaxWidth(Double.MAX_VALUE); // Así los botones ocupan toda su celda y salen iguales
        btnGame2.setMaxWidth(Double.MAX_VALUE);
        btnGame3.setMaxWidth(Double.MAX_VALUE);
        btnGame4.setMaxWidth(Double.MAX_VALUE);

        menuButtons.setMaxWidth(340); // Con 340 de ancho solo caben 2 botones por fila
        menuButtons.setAlignment(Pos.CENTER);
        menuButtons.setHgap(10); // Hueco entre columnas
        menuButtons.setVgap(10); // Hueco entre filas

        menuRoot.setAlignment(Pos.CENTER); // Todo al centro
        menuRoot.setSpacing(10);           // Hueco entre el título y los botones

        Scene scene1 = new Scene(menuRoot, 600, 400); // Escena del menú

        // PÁGINA 2 (scene2): PILLA AL TOPO
        BorderPane clicksRoot = new BorderPane();

        HBox topBar = new HBox();
        AnchorPane field = new AnchorPane();

        Label lblClicks = new Label("Has pillado 0 topos"); // Aquí se cuentan los topos

        Button btnReset1 = new Button("Reiniciar");
        Button btnBack1 = new Button("Volver");
        Button btnClick = new Button("Topo");

        topBar.getChildren().addAll(
                lblClicks,
                btnReset1,
                btnBack1
        );

        topBar.setAlignment(Pos.CENTER);
        topBar.setSpacing(10); // Hueco entre el texto y los botones

        field.getChildren().add(btnClick); // Meto el topo en el campo

        // El topo empieza en el centro
        double startX = 270;
        double startY = 140;
        AnchorPane.setLeftAnchor(btnClick, startX);
        AnchorPane.setTopAnchor(btnClick, startY);

        clicksRoot.setTop(topBar);
        clicksRoot.setCenter(field);

        BorderPane.setMargin(topBar, new Insets(10)); // Un poco de margen alrededor de la barra

        btnClick.setOnAction(e -> {
            clicks++;
            lblClicks.setText("Has pillado " + clicks + " topos"); // Actualizo el marcador

            // Sale por cualquier sitio de la ventana sin que se corte el topo
            double x = random.nextInt(550); // 600 de ancho menos lo que mide el topo
            double y = random.nextInt(328); // Lo que queda debajo de la barra menos lo que mide el topo
            AnchorPane.setLeftAnchor(btnClick, x);
            AnchorPane.setTopAnchor(btnClick, y);
        });

        // Al reiniciar, el contador vuelve a 0
        btnReset1.setOnAction(e -> {
            clicks = 0;
            lblClicks.setText("Has pillado 0 topos");
        });

        // Saca por consola el ancho de la ventana cuando lo cambias
        stage.widthProperty().addListener((obs, oldW, newW) -> {
            System.out.println("Nueva anchura: " + newW);
        });

        Scene scene2 = new Scene(clicksRoot, 600, 400);

        // PÁGINA 3 (scene3): CALCULADORA
        GridPane calcRoot = new GridPane();

        Label lblNumber1 = new Label("Número 1:");
        Label lblNumber2 = new Label("Número 2:");
        Label lblResult = new Label("Resultado:");
        Label lblTotal = new Label(""); // Aquí sale el resultado, empieza vacío

        TextField txtNumber1 = new TextField();
        TextField txtNumber2 = new TextField();

        Button btnAdd = new Button("+");
        Button btnSubtract = new Button("-");
        Button btnMultiply = new Button("*");
        Button btnDivide = new Button("/");
        Button btnBack2 = new Button("Volver");

        // Las columnas y las filas empiezan en 0
        calcRoot.add(lblNumber1, 0, 0); // Columna 0, fila 0
        calcRoot.add(txtNumber1, 1, 0); // Columna 1, fila 0

        calcRoot.add(lblNumber2, 0, 1);
        calcRoot.add(txtNumber2, 1, 1);

        calcRoot.add(btnAdd, 0, 2);
        calcRoot.add(btnSubtract, 1, 2);
        calcRoot.add(btnMultiply, 0, 3);
        calcRoot.add(btnDivide, 1, 3);

        calcRoot.add(lblResult, 0, 4);
        calcRoot.add(lblTotal, 1, 4); // Va al lado de "Resultado:"

        calcRoot.add(btnBack2, 0, 5, 2, 1);

        calcRoot.setAlignment(Pos.CENTER);
        calcRoot.setHgap(10);
        calcRoot.setVgap(10);

        // Botón de sumar
        btnAdd.setOnAction(e -> {
            int number1 = Integer.parseInt(txtNumber1.getText()); // Paso el texto de la caja a número
            int number2 = Integer.parseInt(txtNumber2.getText());
            lblTotal.setText("" + (number1 + number2));
        });

        btnSubtract.setOnAction(e -> {
            int number1 = Integer.parseInt(txtNumber1.getText());
            int number2 = Integer.parseInt(txtNumber2.getText());
            lblTotal.setText("" + (number1 - number2));
        });

        btnMultiply.setOnAction(e -> {
            int number1 = Integer.parseInt(txtNumber1.getText());
            int number2 = Integer.parseInt(txtNumber2.getText());
            lblTotal.setText("" + (number1 * number2));
        });

        btnDivide.setOnAction(e -> {
            int number1 = Integer.parseInt(txtNumber1.getText());
            int number2 = Integer.parseInt(txtNumber2.getText());
            // Si el segundo número es 0 no se puede dividir
            if (number2 == 0) {
                lblTotal.setText("¿Entre 0? Eso no se puede, listillo");
            } else {
                lblTotal.setText("" + (number1 / number2)); // Si no es 0, divido normal
            }
        });

        Scene scene3 = new Scene(calcRoot, 600, 400); // Escena de la calculadora


        // PÁGINA 4 (scene4): PIEDRA, PAPEL O TIJERA
        VBox rpsRoot = new VBox();
        HBox options = new HBox();

        Label lblRpsTitle = new Label("Piedra, papel o tijera");
        Label lblRpsResult = new Label("Elige, que Antonio está esperando"); // Aquí sale quién gana

        Button btnRock = new Button("Piedra");
        Button btnPaper = new Button("Papel");
        Button btnScissors = new Button("Tijera");
        Button btnBack3 = new Button("Volver");

        options.getChildren().addAll(
                btnRock,
                btnPaper,
                btnScissors
        );

        options.setAlignment(Pos.CENTER);
        options.setSpacing(10);

        rpsRoot.getChildren().addAll(
                lblRpsTitle,
                options,
                lblRpsResult,
                btnBack3
        );

        rpsRoot.setAlignment(Pos.CENTER);
        rpsRoot.setSpacing(10);

        // Lo que saca Antonio: 0 = piedra, 1 = papel, 2 = tijera
        // Cuando eliges piedra
        btnRock.setOnAction(e -> {
            int pc = random.nextInt(3); // Antonio saca un número del 0 al 2
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Has empatado");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Pierdes por tonto");
            } else {
                lblRpsResult.setText("Antonio sacó tijera. Ganaste porque hiciste trampa");
            }
        });

        btnPaper.setOnAction(e -> {
            int pc = random.nextInt(3);
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Ganaste porque hiciste trampa");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Has empatado");
            } else {
                lblRpsResult.setText("Antonio sacó tijera. Pierdes por tonto");
            }
        });

        btnScissors.setOnAction(e -> {
            int pc = random.nextInt(3);
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Pierdes por tonto");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Ganaste porque hiciste trampa");
            } else {
                lblRpsResult.setText("Antonio sacó tijera. Has empatado");
            }
        });

        Scene scene4 = new Scene(rpsRoot, 600, 400); // Escena de piedra, papel o tijera


        // PÁGINA 5 (scene5): QUIZ
        VBox quizRoot = new VBox();
        HBox quizButtons = new HBox();

        Label lblQuestion = new Label("1. ¿Qué método inicia la aplicación JavaFX?"); // Empieza con la pregunta 1
        Label lblAnswer = new Label(""); // Aquí sale si aciertas, empieza vacío

        Button btnA = new Button("A) start()");
        Button btnB = new Button("B) launch()");
        Button btnC = new Button("C) init()");

        Button btnNext = new Button("Siguiente");
        Button btnReset4 = new Button("Reiniciar");
        Button btnBack4 = new Button("Volver");

        // Los 3 botones de abajo en fila
        quizButtons.getChildren().addAll(
                btnNext,
                btnReset4,
                btnBack4
        );

        quizButtons.setAlignment(Pos.CENTER);
        quizButtons.setSpacing(10);

        quizRoot.getChildren().addAll(
                lblQuestion,
                btnA,
                btnB,
                btnC,
                lblAnswer,
                quizButtons
        );

        quizRoot.setAlignment(Pos.CENTER);
        quizRoot.setSpacing(10);
        quizRoot.setPadding(new Insets(20));

        // Botón A (el B y el C funcionan igual)
        btnA.setOnAction(e -> {
            if (correctOption == 1) {
                score++; // Un acierto más
                lblAnswer.setText("¡Ole los caracoles!");
            } else {
                lblAnswer.setText("¡FATAL! Otra vez será");
            }
            correctOption = 0; // Lo pongo a 0 para que no puntúe otra vez
        });

        btnB.setOnAction(e -> {
            if (correctOption == 2) {
                score++;
                lblAnswer.setText("¡Ole los caracoles!");
            } else {
                lblAnswer.setText("¡FATAL! Otra vez será");
            }
            correctOption = 0;
        });

        btnC.setOnAction(e -> {
            if (correctOption == 3) {
                score++;
                lblAnswer.setText("¡Ole los caracoles!");
            } else {
                lblAnswer.setText("¡FATAL! Otra vez será");
            }
            correctOption = 0;
        });

        btnNext.setOnAction(e -> {
            question++;            // Paso a la siguiente pregunta
            lblAnswer.setText(""); // Quito el mensaje de antes

            if (question == 2) {
                lblQuestion.setText("2. ¿Qué componente representa la ventana?"); // Cambio la pregunta
                btnA.setText("A) Scene"); // y las respuestas
                btnB.setText("B) Stage");
                btnC.setText("C) Node");
                correctOption = 2; // Ahora la buena es la B
            } else if (question == 3) {
                lblQuestion.setText("3. ¿Qué layout coloca nodos en filas y columnas?");
                btnA.setText("A) GridPane");
                btnB.setText("B) VBox");
                btnC.setText("C) FlowPane");
                correctOption = 1;
            } else if (question == 4) {
                lblQuestion.setText("4. ¿Qué layout divide la ventana en 5 zonas?");
                btnA.setText("A) StackPane");
                btnB.setText("B) BorderPane");
                btnC.setText("C) AnchorPane");
                correctOption = 2;
            } else if (question == 5) {
                lblQuestion.setText("5. ¿Qué método cambia la pantalla del Stage?");
                btnA.setText("A) setScene()");
                btnB.setText("B) show()");
                btnC.setText("C) addAll()");
                correctOption = 1;
            } else {
                lblQuestion.setText("Se acabó. Has acertado " + score + " de 5"); // Si ya pasó la 5, se acaba y salen los aciertos
                correctOption = 0; // Ya no suma más puntos
            }
        });

        // Reiniciar deja todo como al principio
        btnReset4.setOnAction(e -> {
            question = 1;      // Primera pregunta
            score = 0;         // Aciertos a 0
            correctOption = 2; // En la 1 la buena es la B
            lblQuestion.setText("1. ¿Qué método inicia la aplicación JavaFX?"); // Vuelvo a poner la pregunta 1
            btnA.setText("A) start()"); // y sus respuestas
            btnB.setText("B) launch()");
            btnC.setText("C) init()");
            lblAnswer.setText(""); // Borro el mensaje
        });

        Scene scene5 = new Scene(quizRoot, 600, 400); // Escena del quiz


        // Cambiar de escena
        btnGame1.setOnAction(e -> stage.setScene(scene2));
        btnGame2.setOnAction(e -> stage.setScene(scene3));
        btnGame3.setOnAction(e -> stage.setScene(scene4));
        btnGame4.setOnAction(e -> stage.setScene(scene5));

        btnBack1.setOnAction(e -> stage.setScene(scene1));
        btnBack2.setOnAction(e -> stage.setScene(scene1));
        btnBack3.setOnAction(e -> stage.setScene(scene1));
        btnBack4.setOnAction(e -> stage.setScene(scene1));

        stage.setTitle("Minijuegos");
        stage.setScene(scene1);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
```
