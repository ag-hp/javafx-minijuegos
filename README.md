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
  <a href="https://linuxmint.com/"><img src="https://img.shields.io/badge/Linux_Mint_22.3-87CF3E?style=flat&logo=linuxmint&logoColor=white" alt="Linux Mint 22.3"></a>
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
| `scene4` | 3. Piedra, papel o Spock | `VBox` + `HBox` |
| `scene5` | 4. Quiz | `VBox` + `HBox` |

Todas las ventanas miden **600 × 400** px.

Para ejecutarla hay que lanzar `Launcher.java`.

---

## Cómo funciona cada pantalla

### Menú principal
- Título **"MINIJUEGOS"** arriba.
- Cuatro botones del mismo tamaño en un `TilePane` de 2 × 2: **Pilla al topo**, **Calculadora**, **Piedra, papel o Spock** y **Quiz**.

### 1. Pilla al topo
- Barra de arriba (`HBox`) con el marcador **"Has pillado X topos"**, el botón **Reiniciar** y el botón **Volver**.
- En el centro, un `AnchorPane` con el botón **Topo**: cada vez que lo pulsas suma uno y salta a una posición al azar con las anclas (`setLeftAnchor` / `setTopAnchor`).

### 2. Calculadora
- `GridPane` con *Número 1* y *Número 2* (`TextField`), los botones `+ - * /` y la etiqueta **Resultado:** con el número al lado.
- Botón **Volver**.

### 3. Piedra, papel o Spock
- Juegas contra **Antonio**, que elige al azar con `Random`.
- Cinco botones: **Piedra**, **Papel**, **Tijera**, **Lagarto** y **Spock**.
- Una etiqueta dice quién gana. Botón **Volver**.

### 4. Quiz
- 5 preguntas sobre JavaFX con tres respuestas (**A / B / C**).
- Botones **Venga va a la siguiente**, **Reiniciar** y **Volver**.

---

## Paleta de colores (para más adelante)

> De momento el código **no tiene colores**: todo se ve con el estilo por defecto de JavaFX. Esta paleta queda apuntada para ponerla cuando lo demos en clase.

En cada muestra, el cuadrado de la **izquierda es el fondo** y el de la **derecha es el color del texto**.

| Muestra | Fondo | Texto | Dónde iría |
|---|---|---|---|
| <img src="colores/negro-blanco.svg" alt="negro y blanco" height="18"> | `black` Negro | `white` Blanco | Fondo de **todas** las pantallas, con títulos y etiquetas en blanco |
| <img src="colores/verde.svg" alt="verde" height="18"> | `#4CAF50` Verde | `#1B5E20` Verde oscuro | Botón *Pilla al topo* y botón *Topo* |
| <img src="colores/azul.svg" alt="azul" height="18"> | `#2196F3` Azul | `#0D47A1` Azul marino | Botón *Calculadora* y botones `+ - * /` |
| <img src="colores/amarillo.svg" alt="amarillo" height="18"> | `#FFCA28` Amarillo ámbar | `#8D6E00` Mostaza oscuro | Botón *Piedra, papel o Spock* y los 5 botones para elegir |
| <img src="colores/rosa.svg" alt="rosa" height="18"> | `#F06292` Rosa | `#880E4F` Granate | Botón *Quiz* y respuestas A / B / C |
| <img src="colores/verde-blanco.svg" alt="verde y blanco" height="18"> | `#4CAF50` Verde | `white` Blanco | Botón *Venga va a la siguiente* |
| <img src="colores/gris-blanco.svg" alt="gris azulado y blanco" height="18"> | `#607D8B` Gris azulado | `white` Blanco | Botones *Reiniciar* |
| <img src="colores/rojo-blanco.svg" alt="rojo y blanco" height="18"> | `#f44336` Rojo | `white` Blanco | Todos los botones *Volver* |

---

## Código

```java
package com.agarcia.minijuegos;

// Importamos las clases de JavaFX que vamos a usar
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

import java.util.Random; // Para sacar números al azar

public class MinigameApplication extends Application {
    Random random = new Random(); // Generador de números al azar (lo usan el topo y Antonio)

    int clicks = 0;
    int question = 1; // Pregunta del quiz en la que estamos
    int score = 0; // Preguntas que has acertado
    int correctOption = 2; // Cuál es la respuesta correcta

    @Override
    public void start(Stage stage) { // Stage

        // PÁGINA 1 (scene1): MENÚ
        VBox menuRoot = new VBox();
        TilePane menuButtons = new TilePane();

        Label lblTitle = new Label("MINIJUEGOS");

        Button btnGame1 = new Button("Pilla al topo");
        Button btnGame2 = new Button("Calculadora");
        Button btnGame3 = new Button("Piedra, papel o Spock");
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

        btnGame1.setMaxWidth(Double.MAX_VALUE); // El botón se estira para llenar su celda
        btnGame2.setMaxWidth(Double.MAX_VALUE);
        btnGame3.setMaxWidth(Double.MAX_VALUE);
        btnGame4.setMaxWidth(Double.MAX_VALUE);

        menuButtons.setMaxWidth(340); // Como mucho 340 de ancho, así solo caben 2 botones por fila
        menuButtons.setAlignment(Pos.CENTER); // Los botones van en el centro
        menuButtons.setHgap(10); // Separación columnas
        menuButtons.setVgap(10); // Separación filas

        menuRoot.setAlignment(Pos.CENTER); // El menú va en el centro de la ventana
        menuRoot.setSpacing(10); // 10 de separación entre el título y los botones

        Scene scene1 = new Scene(menuRoot, 600, 400); // Scene

        // PÁGINA 2 (scene2): PILLA AL TOPO (contador de clics)
        BorderPane clicksRoot = new BorderPane();

        HBox topBar = new HBox();
        AnchorPane field = new AnchorPane();

        Label lblClicks = new Label("Has pillado 0 topos"); // Marcador

        Button btnReset1 = new Button("Reiniciar");
        Button btnBack1 = new Button("Volver");
        Button btnClick = new Button("Topo");

        topBar.getChildren().addAll(
                lblClicks,
                btnReset1,
                btnBack1
        );

        topBar.setAlignment(Pos.CENTER);
        topBar.setSpacing(10); // Separación entre las cosas

        field.getChildren().add(btnClick); // Metemos el topo en el campo

        // Hay 9 agujeros (3 columnas x 3 filas).
        AnchorPane.setLeftAnchor(btnClick, 270.0); // A 270 del borde izquierdo
        AnchorPane.setTopAnchor(btnClick, 140.0);  // A 140 del borde de arriba

        clicksRoot.setTop(topBar);
        clicksRoot.setCenter(field);

        BorderPane.setMargin(topBar, new Insets(10)); // Margen alrededor

        btnClick.setOnAction(e -> {
            clicks++;
            lblClicks.setText("Has pillado " + clicks + " topos"); // Actualiza el marcador

            AnchorPane.setLeftAnchor(btnClick, 100.0 + random.nextInt(3) * 170);
            AnchorPane.setTopAnchor(btnClick, 40.0 + random.nextInt(3) * 100);
        });

        btnReset1.setOnAction(e -> { // Pulso Reiniciar
            clicks = 0; // Contador en 0
            lblClicks.setText("Has pillado 0 topos");
        });

        // Listener para el cambio del ancho en la ventana
        stage.widthProperty().addListener((obs, oldW, newW) -> {
            System.out.println("Nueva anchura: " + newW);
        });

        Scene scene2 = new Scene(clicksRoot, 600, 400);

        // PÁGINA 3 (scene3): CALCULADORA
        GridPane calcRoot = new GridPane();

        Label lblNumber1 = new Label("Número 1:");
        Label lblNumber2 = new Label("Número 2:");
        Label lblResult = new Label("Resultado:");
        Label lblTotal = new Label(""); // Al lado sale el número. Empieza vacío

        TextField txtNumber1 = new TextField();
        TextField txtNumber2 = new TextField();

        Button btnAdd = new Button("+");
        Button btnSubtract = new Button("-");
        Button btnMultiply = new Button("*");
        Button btnDivide = new Button("/");
        Button btnBack2 = new Button("Volver");

        // Las columnas y filas empiezan en 0
        calcRoot.add(lblNumber1, 0, 0); // Columna 0, fila 0
        calcRoot.add(txtNumber1, 1, 0); // Columna 1, fila 0 (al lado del texto)

        calcRoot.add(lblNumber2, 0, 1);
        calcRoot.add(txtNumber2, 1, 1);

        calcRoot.add(btnAdd, 0, 2);
        calcRoot.add(btnSubtract, 1, 2);
        calcRoot.add(btnMultiply, 0, 3);
        calcRoot.add(btnDivide, 1, 3);

        calcRoot.add(lblResult, 0, 4);
        calcRoot.add(lblTotal, 1, 4); // Al lado de "Resultado:", igual que las cajas al lado de "Número 1:"

        calcRoot.add(btnBack2, 0, 5, 2, 1);

        calcRoot.setAlignment(Pos.CENTER);
        calcRoot.setHgap(10);
        calcRoot.setVgap(10);

        btnAdd.setOnAction(e -> { // Cuando pulsas +
            int number1 = Integer.parseInt(txtNumber1.getText()); // Coge el texto de la caja y lo pasa a número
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
            if (number2 == 0) { // Si el segundo número es 0...
                lblTotal.setText("¿Entre 0? Eso no se puede, listillo"); // No dividimos, que da error
            } else { // Si no es 0...
                lblTotal.setText("" + (number1 / number2));   // Dividimos normal
            }
        });

        Scene scene3 = new Scene(calcRoot, 600, 400); // Creamos la escena de la calculadora


        // PÁGINA 4 (scene4): PIEDRA, PAPEL, TIJERA, LAGARTO O SPOCK
        VBox rpsRoot = new VBox(); // Layout principal: una cosa debajo de otra
        HBox options = new HBox(); // Fila con los 5 botones para elegir

        Label lblRpsTitle = new Label("Piedra, papel, tijera, lagarto o Spock");
        Label lblRpsResult = new Label("Elige, que Antonio está esperando"); // Aquí sale quién gana

        Button btnRock = new Button("Piedra");
        Button btnPaper = new Button("Papel");
        Button btnScissors = new Button("Tijera");
        Button btnLizard = new Button("Lagarto");
        Button btnSpock = new Button("Spock");
        Button btnBack3 = new Button("Volver");

        // Metemos los 5 botones en la fila
        options.getChildren().addAll(
                btnRock,
                btnPaper,
                btnScissors,
                btnLizard,
                btnSpock
        );

        options.setAlignment(Pos.CENTER); // La fila va centrada
        options.setSpacing(10);           // 10 de separación entre botones

        // Metemos todo en el VBox, de arriba abajo
        rpsRoot.getChildren().addAll(
                lblRpsTitle,
                options,
                lblRpsResult,
                btnBack3
        );

        rpsRoot.setAlignment(Pos.CENTER); // Todo en el centro
        rpsRoot.setSpacing(10);           // 10 de separación entre cada cosa

        // Lo que saca Antonio: 0 = piedra, 1 = papel, 2 = tijera, 3 = lagarto, 4 = Spock

        btnRock.setOnAction(e -> {        // Cuando tú sacas piedra...
            int pc = random.nextInt(5); // Antonio saca un número al azar del 0 al 4
            if (pc == 0) {              // Si Antonio saca piedra
                lblRpsResult.setText("Antonio sacó piedra. Has empatado");
            } else if (pc == 1) {       // Si saca papel
                lblRpsResult.setText("Antonio sacó papel. Pierdes por tonto");
            } else if (pc == 2) {       // Si saca tijera
                lblRpsResult.setText("Antonio sacó tijera. Ganaste porque hiciste trampa");
            } else if (pc == 3) {       // Si saca lagarto
                lblRpsResult.setText("Antonio sacó lagarto. Ganaste porque hiciste trampa");
            } else {                    // Si no es ninguno de los de arriba, es el 4: Spock
                lblRpsResult.setText("Antonio sacó Spock. Pierdes por tonto");
            }
        });

        btnPaper.setOnAction(e -> {
            int pc = random.nextInt(5);
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Ganaste porque hiciste trampa");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Has empatado");
            } else if (pc == 2) {
                lblRpsResult.setText("Antonio sacó tijera. Pierdes por tonto");
            } else if (pc == 3) {
                lblRpsResult.setText("Antonio sacó lagarto. Pierdes por tonto");
            } else {
                lblRpsResult.setText("Antonio sacó Spock. Ganaste porque hiciste trampa");
            }
        });

        btnScissors.setOnAction(e -> {
            int pc = random.nextInt(5);
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Pierdes por tonto");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Ganaste porque hiciste trampa");
            } else if (pc == 2) {
                lblRpsResult.setText("Antonio sacó tijera. Has empatado");
            } else if (pc == 3) {
                lblRpsResult.setText("Antonio sacó lagarto. Ganaste porque hiciste trampa");
            } else {
                lblRpsResult.setText("Antonio sacó Spock. Pierdes por tonto");
            }
        });

        btnLizard.setOnAction(e -> {
            int pc = random.nextInt(5);
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Pierdes por tonto");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Ganaste porque hiciste trampa");
            } else if (pc == 2) {
                lblRpsResult.setText("Antonio sacó tijera. Pierdes por tonto");
            } else if (pc == 3) {
                lblRpsResult.setText("Antonio sacó lagarto. Has empatado");
            } else {
                lblRpsResult.setText("Antonio sacó Spock. Ganaste porque hiciste trampa");
            }
        });

        btnSpock.setOnAction(e -> {
            int pc = random.nextInt(5);
            if (pc == 0) {
                lblRpsResult.setText("Antonio sacó piedra. Ganaste porque hiciste trampa");
            } else if (pc == 1) {
                lblRpsResult.setText("Antonio sacó papel. Pierdes por tonto");
            } else if (pc == 2) {
                lblRpsResult.setText("Antonio sacó tijera. Ganaste porque hiciste trampa");
            } else if (pc == 3) {
                lblRpsResult.setText("Antonio sacó lagarto. Pierdes por tonto");
            } else {
                lblRpsResult.setText("Antonio sacó Spock. Has empatado");
            }
        });

        Scene scene4 = new Scene(rpsRoot, 600, 400); // Creamos la escena de piedra, papel...


        // PÁGINA 5 (scene5): QUIZ
        VBox quizRoot = new VBox();     // Layout principal: una cosa debajo de otra
        HBox quizButtons = new HBox();  // Fila de abajo con Siguiente, Reiniciar y Volver

        Label lblQuestion = new Label("1. ¿Qué método inicia la aplicación JavaFX?"); // La pregunta
        Label lblAnswer = new Label(""); // Aquí sale si has acertado. Empieza vacío

        Button btnA = new Button("A) start()");  // Las 3 respuestas son botones
        Button btnB = new Button("B) launch()");
        Button btnC = new Button("C) init()");

        Button btnNext = new Button("Venga va a la siguiente");
        Button btnReset4 = new Button("Reiniciar");
        Button btnBack4 = new Button("Volver");

        // Metemos los 3 botones de abajo en la fila
        quizButtons.getChildren().addAll(
                btnNext,
                btnReset4,
                btnBack4
        );

        quizButtons.setAlignment(Pos.CENTER); // La fila va centrada
        quizButtons.setSpacing(10);           // 10 de separación entre botones

        // Metemos todo en el VBox, de arriba abajo
        quizRoot.getChildren().addAll(
                lblQuestion,
                btnA,
                btnB,
                btnC,
                lblAnswer,
                quizButtons
        );

        quizRoot.setAlignment(Pos.CENTER);      // Todo en el centro
        quizRoot.setSpacing(10);                // 10 de separación entre cada cosa
        quizRoot.setPadding(new Insets(20));    // 20 de margen por dentro, por los 4 lados

        btnA.setOnAction(e -> {        // Cuando pulsas la A...
            if (correctOption == 1) {  // Si la buena es la A (la 1)
                score++;               // Suma 1 acierto
                lblAnswer.setText("Ole ole y ole los caracoles!!");
            } else {                   // Si no es la A, has fallado
                lblAnswer.setText("Mal no, FATAL, pero vuelve a intentarlo");
            }
            correctOption = 0;         // Ya has respondido: ponemos 0 para que ningún botón vuelva a sumar
        });

        btnB.setOnAction(e -> {
            if (correctOption == 2) {
                score++;
                lblAnswer.setText("Ole ole y ole los caracoles!!");
            } else {
                lblAnswer.setText("Mal no, FATAL, pero vuelve a intentarlo");
            }
            correctOption = 0;
        });

        btnC.setOnAction(e -> {
            if (correctOption == 3) {
                score++;
                lblAnswer.setText("Ole ole y ole los caracoles!!");
            } else {
                lblAnswer.setText("Mal no, FATAL, pero vuelve a intentarlo");
            }
            correctOption = 0;
        });

        btnNext.setOnAction(e -> {
            question++; // Suma 1 a question: pasamos a la siguiente pregunta
            lblAnswer.setText(""); // Borra el "Ole ole..." o el "Mal no, FATAL..." porque le ponemos un texto vacío

            if (question == 2) { // Si estamos en la pregunta 2
                lblQuestion.setText("2. ¿Qué componente representa la ventana?"); // Cambia el texto de la pregunta
                btnA.setText("A) Scene");   // Cambia el texto del botón A
                btnB.setText("B) Stage");   // Cambia el texto del botón B
                btnC.setText("C) Node");    // Cambia el texto del botón C
                correctOption = 2;          // La respuesta buena es la B (1 = A, 2 = B, 3 = C)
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
            } else {                // Si no es ninguna (ya pasamos la 5), se acaba el quiz
                lblQuestion.setText("Se acabó. Has acertado " + score + " de 5"); // En vez de pregunta, muestra cuántas has acertado
                correctOption = 0;  // Ningún botón es el 0, así que pulsar A, B o C ya no suma puntos
            }
        });

        btnReset4.setOnAction(e -> {   // Cuando pulsas Reiniciar, todo vuelve a como al principio
            question = 1;              // Volvemos a la pregunta 1
            score = 0;                 // Los aciertos vuelven a 0
            correctOption = 2;         // En la pregunta 1 la buena es la B
            lblQuestion.setText("1. ¿Qué método inicia la aplicación JavaFX?"); // Ponemos otra vez la pregunta 1
            btnA.setText("A) start()");                                          // Y sus respuestas
            btnB.setText("B) launch()");
            btnC.setText("C) init()");
            lblAnswer.setText("");     // Borra el mensaje porque le ponemos un texto vacío
        });

        Scene scene5 = new Scene(quizRoot, 600, 400); // Creamos la escena del quiz


        // Cambiar de escena

        btnGame1.setOnAction(e -> stage.setScene(scene2)); // Menú -> Pilla al topo
        btnGame2.setOnAction(e -> stage.setScene(scene3)); // Menú -> Calculadora
        btnGame3.setOnAction(e -> stage.setScene(scene4)); // Menú -> Piedra, papel, tijera, lagarto o Spock
        btnGame4.setOnAction(e -> stage.setScene(scene5)); // Menú -> Quiz

        btnBack1.setOnAction(e -> stage.setScene(scene1)); // Pilla al topo -> Menú
        btnBack2.setOnAction(e -> stage.setScene(scene1)); // Calculadora -> Menú
        btnBack3.setOnAction(e -> stage.setScene(scene1)); // Piedra, papel... -> Menú
        btnBack4.setOnAction(e -> stage.setScene(scene1)); // Quiz -> Menú

        stage.setTitle("Minijuegos"); // Título de la ventana
        stage.setScene(scene1);       // Al abrir, sale el menú
        stage.show();                 // Enseña la ventana
    }

    public static void main(String[] args) {
        launch(); // Arranca JavaFX, que llama a start()
    }
}
```
