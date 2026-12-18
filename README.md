# Minijuegos DAM (JavaFX)

Aplicación JavaFX con un menú principal y cuatro minijuegos, cada uno en su propia `Scene`. Se navega entre ellos con `stage.setScene(...)`.

| Pantalla | Layouts usados |
|---|---|
| Menú principal | `StackPane` + `VBox` + `HBox` |
| 1. Contador de Clics | `BorderPane` + `HBox` + `AnchorPane` |
| 2. Calculadora | `StackPane` + `GridPane` + `HBox` |
| 3. Piedra, Papel o Tijera | `StackPane` + `VBox` + `HBox` |
| 4. Quiz de 5 preguntas | `StackPane` + `VBox` + `HBox` |

Todas las ventanas miden **950 × 600** px.

---

## Paleta de colores

En cada muestra, el cuadrado de la **izquierda es el fondo** y el de la **derecha es el color del texto**.

| Muestra | Fondo | Texto | Dónde se usa |
|---|---|---|---|
| <img src="colores/negro-blanco.svg" alt="negro y blanco" height="18"> | `black` Negro | `white` Blanco | Fondo de **todas** las pantallas, con títulos y etiquetas en blanco |
| <img src="colores/verde.svg" alt="verde" height="18"> | `#4CAF50` Verde | `#1B5E20` Verde oscuro | Botón *Contador de Clics* y botón *¡Púlsame!* |
| <img src="colores/azul.svg" alt="azul" height="18"> | `#2196F3` Azul | `#0D47A1` Azul marino | Botón *Calculadora* y botones `+ - * /` |
| <img src="colores/amarillo.svg" alt="amarillo" height="18"> | `#FFCA28` Amarillo ámbar | `#8D6E00` Mostaza oscuro | Botón *Piedra, Papel o Tijera* y botones Piedra / Papel / Tijera |
| <img src="colores/rosa.svg" alt="rosa" height="18"> | `#F06292` Rosa | `#880E4F` Granate | Botón *Quiz* y respuestas A / B / C |
| <img src="colores/verde-blanco.svg" alt="verde y blanco" height="18"> | `#4CAF50` Verde | `white` Blanco | Botón *Siguiente pregunta* |
| <img src="colores/gris-blanco.svg" alt="gris azulado y blanco" height="18"> | `#607D8B` Gris azulado | `white` Blanco | Botones *Reiniciar*, *C* (limpiar calculadora) y *Reiniciar Quiz* |
| <img src="colores/rojo-blanco.svg" alt="rojo y blanco" height="18"> | `#f44336` Rojo | `white` Blanco | Todos los botones *Volver al menú* |

> Los `TextField` de la calculadora no tienen estilo: se ven con el aspecto por defecto de JavaFX (caja blanca con texto negro).

---

## Cómo se ve cada pantalla

### Menú principal
- Fondo **negro**.
- Título **"MINIJUEGOS"** en **blanco**, tamaño 70.
- Cuatro botones grandes (350 × 90) en dos filas:
  - **1. Contador de Clics** → fondo **verde** `#4CAF50`, texto **verde oscuro** `#1B5E20`
  - **2. Calculadora** → fondo **azul** `#2196F3`, texto **azul marino** `#0D47A1`
  - **3. Piedra, Papel o Tijera** → fondo **amarillo** `#FFCA28`, texto **mostaza oscuro** `#8D6E00`
  - **4. Quiz de 5 preguntas** → fondo **rosa** `#F06292`, texto **granate** `#880E4F`

### 1. Contador de Clics
- Fondo **negro**.
- Barra superior: etiqueta **"Clics: 0"** en **blanco**, botón **Reiniciar** **gris azulado** con texto blanco y botón **Volver al menú** **rojo** con texto blanco.
- Botón **¡Púlsame!** **verde** con texto **verde oscuro**, que salta a una posición aleatoria en cada clic.

### 2. Calculadora
- Fondo **negro**.
- Título **"CALCULADORA"** y etiquetas *Número 1* / *Número 2* en **blanco**.
- Dos cajas de texto **blancas** (estilo por defecto).
- Botones `+ - * /` **azules** con texto **azul marino**; botón **C** **gris azulado** con texto blanco.
- Etiqueta **"Resultado:"** en **blanco**.
- Botón **Volver al menú** **rojo**.

### 3. Piedra, Papel o Tijera
- Fondo **negro**.
- Título y mensaje de resultado en **blanco**.
- Botones **Piedra**, **Papel** y **Tijera** **amarillos** con texto **mostaza oscuro**.
- Botón **Volver al menú** **rojo**.

### 4. Quiz de 5 preguntas
- Fondo **negro**.
- Pregunta y mensaje de estado en **blanco**.
- Respuestas **A / B / C** en **rosa** con texto **granate**.
- Botones de control: **Siguiente pregunta** **verde** (texto blanco), **Reiniciar Quiz** **gris azulado** (texto blanco), **Volver al menú** **rojo** (texto blanco).
- Cuando un botón se desactiva (`setDisable(true)`), JavaFX lo muestra **semitransparente / apagado**.

---

## Código comentado

```java
package com.agarcia.minijuegos;

// ---------- IMPORTS ----------
import javafx.application.Application;   // Clase base de toda app JavaFX
import javafx.geometry.Insets;           // Márgenes y rellenos (arriba, derecha, abajo, izquierda)
import javafx.geometry.Pos;              // Alineaciones (CENTER, TOP_LEFT, ...)
import javafx.scene.Scene;               // "Pantalla" que se muestra dentro de la ventana
import javafx.scene.control.Button;      // Botones
import javafx.scene.control.Label;       // Etiquetas de texto
import javafx.scene.control.TextField;   // Cajas de texto editables
import javafx.scene.layout.*;            // Layouts: VBox, HBox, GridPane, BorderPane, StackPane, AnchorPane
import javafx.scene.text.Font;           // Tamaño de letra
import javafx.stage.Stage;               // La ventana

import java.io.IOException;
import java.util.Random;                 // Números aleatorios (posición del botón y jugada de la CPU)

public class MinigameApplication extends Application {

    // ---------- VARIABLES DE ESTADO ----------
    // Son atributos de la clase (no locales) porque las lambdas
    // de los eventos necesitan modificarlas.
    private int clics = 0;     // Contador del juego 1
    private int numPreg = 1;   // Número de la pregunta actual del quiz (1..5)
    private int aciertos = 0;  // Respuestas correctas del quiz
    private int correcta = 2;  // Respuesta correcta de la pregunta actual: 1 = A, 2 = B, 3 = C

    // start() es el punto de entrada de la interfaz: JavaFX lo llama al arrancar
    @Override
    public void start(Stage stage) throws IOException {
        Random rnd = new Random(); // Un único generador aleatorio para toda la app

        // =====================================================================
        // PANTALLA MENÚ DE MINIJUEGOS (StackPane + VBox + HBox)
        // =====================================================================

        // StackPane de fondo: solo sirve para pintar el fondo NEGRO y centrar el contenido
        StackPane fondoMenu = new StackPane();
        fondoMenu.setStyle("-fx-background-color: black;");

        // VBox: coloca título y filas de botones uno debajo de otro
        VBox rootMenu = new VBox();
        rootMenu.setSpacing(20);           // 20 px entre elementos
        rootMenu.setAlignment(Pos.CENTER); // Todo centrado

        // Título grande en BLANCO
        Label lblTitulo = new Label("MINIJUEGOS");
        lblTitulo.setFont(new Font(70));
        lblTitulo.setStyle("-fx-text-fill: white;");
        VBox.setMargin(lblTitulo, new Insets(10, 0, 20, 0)); // Margen arriba 10 y abajo 20

        // Un botón por minijuego
        Button btnJ1 = new Button("1. Contador de Clics");
        Button btnJ2 = new Button("2. Calculadora");
        Button btnJ3 = new Button("3. Piedra, Papel o Tijera");
        Button btnJ4 = new Button("4. Quiz de 5 preguntas");

        // Todos del mismo tamaño (350 x 90)
        btnJ1.setPrefSize(350, 90);
        btnJ2.setPrefSize(350, 90);
        btnJ3.setPrefSize(350, 90);
        btnJ4.setPrefSize(350, 90);

        // Letra de tamaño 18
        btnJ1.setFont(new Font(18));
        btnJ2.setFont(new Font(18));
        btnJ3.setFont(new Font(18));
        btnJ4.setFont(new Font(18));

        // Cada juego tiene su color: fondo claro + texto del mismo tono más oscuro
        btnJ1.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: #1B5E20;"); // VERDE / verde oscuro
        btnJ2.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;"); // AZUL / azul marino
        btnJ3.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;"); // AMARILLO / mostaza
        btnJ4.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;"); // ROSA / granate

        // Fila 1 (HBox horizontal): juegos 1 y 2
        HBox fila1 = new HBox();
        fila1.setSpacing(20);
        fila1.setAlignment(Pos.CENTER);
        fila1.getChildren().addAll(btnJ1, btnJ2);

        // Fila 2 (HBox horizontal): juegos 3 y 4
        HBox fila2 = new HBox();
        fila2.setSpacing(20);
        fila2.setAlignment(Pos.CENTER);
        fila2.getChildren().addAll(btnJ3, btnJ4);

        // Montaje: título + fila1 + fila2 dentro del VBox, y el VBox dentro del fondo
        rootMenu.getChildren().addAll(lblTitulo, fila1, fila2);
        fondoMenu.getChildren().add(rootMenu);
        Scene scMenu = new Scene(fondoMenu, 950, 600);

        // =====================================================================
        // 1. CONTADOR DE CLICS (BorderPane + HBox + AnchorPane)
        // =====================================================================

        // BorderPane: divide la pantalla en TOP, BOTTOM, LEFT, RIGHT y CENTER
        BorderPane rootClics = new BorderPane();
        rootClics.setStyle("-fx-background-color: black;"); // Fondo NEGRO

        // Barra superior (zona TOP) con el marcador y los botones de control
        HBox topClics = new HBox();
        topClics.setSpacing(20);
        topClics.setAlignment(Pos.CENTER);
        BorderPane.setMargin(topClics, new Insets(15, 10, 15, 10));

        // Marcador de clics en BLANCO
        Label lblPuntos = new Label("Clics: 0");
        lblPuntos.setFont(new Font(20));
        lblPuntos.setStyle("-fx-text-fill: white;");

        // Botón Reiniciar: GRIS AZULADO con texto blanco
        Button btnReiniciarClics = new Button("Reiniciar");
        btnReiniciarClics.setPrefSize(110, 35);
        btnReiniciarClics.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

        // Botón Volver: ROJO con texto blanco
        Button btnVol1 = new Button("Volver al menú");
        btnVol1.setPrefSize(140, 35);
        btnVol1.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        topClics.getChildren().addAll(lblPuntos, btnReiniciarClics, btnVol1);
        rootClics.setTop(topClics);

        // AnchorPane (zona CENTER): permite colocar el botón en coordenadas exactas
        AnchorPane zonaClics = new AnchorPane();

        // Botón objetivo: VERDE con texto verde oscuro
        Button btnObj = new Button("¡Púlsame!");
        btnObj.setPrefSize(120, 45);
        btnObj.setFont(new Font(16));
        btnObj.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: #1B5E20;");
        // Posición inicial: 400 px desde la izquierda y 200 px desde arriba
        AnchorPane.setLeftAnchor(btnObj, 400.0);
        AnchorPane.setTopAnchor(btnObj, 200.0);

        // Evento de acción: suma clics y mueve el botón dentro de los límites actuales
        btnObj.setOnAction(e -> {
            clics++;
            lblPuntos.setText("Clics: " + clics);

            // Espacio libre = tamaño de la zona - tamaño del botón (para que no se salga)
            int maxAncho = (int) (zonaClics.getWidth() - btnObj.getWidth());
            int maxAlto = (int) (zonaClics.getHeight() - btnObj.getHeight());
            // Mínimo de 50 para que nextInt() nunca reciba 0 o un negativo
            if (maxAncho < 50) maxAncho = 50;
            if (maxAlto < 50) maxAlto = 50;

            // Nueva posición aleatoria
            AnchorPane.setLeftAnchor(btnObj, (double) rnd.nextInt(maxAncho));
            AnchorPane.setTopAnchor(btnObj, (double) rnd.nextInt(maxAlto));
        });

        // Reiniciar: contador a 0 y botón de vuelta a su posición inicial
        btnReiniciarClics.setOnAction(e -> {
            clics = 0;
            lblPuntos.setText("Clics: 0");
            AnchorPane.setLeftAnchor(btnObj, 400.0);
            AnchorPane.setTopAnchor(btnObj, 200.0);
        });

        // Listener de tamaño de ventana (UT1f) para evitar que el botón quede fuera si se reduce:
        // cada vez que cambia el ancho de la ventana, el botón se recoloca a 100 px de la izquierda
        stage.widthProperty().addListener((obs, oldW, newW) -> {
            AnchorPane.setLeftAnchor(btnObj, 100.0);
        });

        zonaClics.getChildren().add(btnObj);
        rootClics.setCenter(zonaClics);
        Scene scClics = new Scene(rootClics, 950, 600);

        // =====================================================================
        // 2. CALCULADORA DE DOS NÚMEROS (StackPane + GridPane + HBox)
        // =====================================================================

        // Fondo NEGRO
        StackPane fondoCalc = new StackPane();
        fondoCalc.setStyle("-fx-background-color: black;");

        // GridPane: rejilla de filas y columnas
        GridPane rootCalc = new GridPane();
        rootCalc.setHgap(15); // Separación horizontal entre columnas
        rootCalc.setVgap(15); // Separación vertical entre filas
        rootCalc.setAlignment(Pos.CENTER);

        // Título en BLANCO
        Label lblTituloCalc = new Label("CALCULADORA");
        lblTituloCalc.setFont(new Font(24));
        lblTituloCalc.setStyle("-fx-text-fill: white;");

        // Etiqueta BLANCA + caja de texto (blanca por defecto) para el número 1
        Label lblN1 = new Label("Número 1:");
        lblN1.setFont(new Font(16));
        lblN1.setStyle("-fx-text-fill: white;");
        TextField txtN1 = new TextField();

        // Etiqueta BLANCA + caja de texto para el número 2
        Label lblN2 = new Label("Número 2:");
        lblN2.setFont(new Font(16));
        lblN2.setStyle("-fx-text-fill: white;");
        TextField txtN2 = new TextField();

        // HBox con los botones de operación en horizontal
        HBox boxCalc = new HBox();
        boxCalc.setSpacing(15);
        boxCalc.setAlignment(Pos.CENTER);

        Button btnSum = new Button("+");
        Button btnRes = new Button("-");
        Button btnMul = new Button("*");
        Button btnDiv = new Button("/");
        Button btnLimpiarCalc = new Button("C"); // Limpiar

        // Botones cuadrados pequeños (50 x 40)
        btnSum.setPrefSize(50, 40);
        btnRes.setPrefSize(50, 40);
        btnMul.setPrefSize(50, 40);
        btnDiv.setPrefSize(50, 40);
        btnLimpiarCalc.setPrefSize(50, 40);

        btnSum.setFont(new Font(16));
        btnRes.setFont(new Font(16));
        btnMul.setFont(new Font(16));
        btnDiv.setFont(new Font(16));
        btnLimpiarCalc.setFont(new Font(16));

        // Operaciones en AZUL con texto azul marino; "C" en GRIS AZULADO con texto blanco
        btnSum.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnRes.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnMul.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnDiv.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnLimpiarCalc.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

        boxCalc.getChildren().addAll(btnSum, btnRes, btnMul, btnDiv, btnLimpiarCalc);

        // Resultado en BLANCO
        Label lblResCalc = new Label("Resultado: ");
        lblResCalc.setFont(new Font(18));
        lblResCalc.setStyle("-fx-text-fill: white;");

        // Botón Volver: ROJO con texto blanco
        Button btnVol2 = new Button("Volver al menú");
        btnVol2.setPrefSize(140, 35);
        btnVol2.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        // SUMA: convierte los textos a double; si no son números, salta NumberFormatException
        btnSum.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                lblResCalc.setText("Resultado: " + (n1 + n2));
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

        // RESTA
        btnRes.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                lblResCalc.setText("Resultado: " + (n1 - n2));
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

        // MULTIPLICACIÓN
        btnMul.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                lblResCalc.setText("Resultado: " + (n1 * n2));
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

        // DIVISIÓN: además comprueba la división entre 0
        btnDiv.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                if (n2 == 0) {
                    lblResCalc.setText("Error: No se puede dividir entre 0");
                } else {
                    lblResCalc.setText("Resultado: " + (n1 / n2));
                }
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

        // LIMPIAR: vacía las cajas y el resultado
        btnLimpiarCalc.setOnAction(e -> {
            txtN1.setText("");
            txtN2.setText("");
            lblResCalc.setText("Resultado: ");
        });

        // Uso de colspan en GridPane (UT1e)
        // add(nodo, columna, fila, colspan, rowspan)
        rootCalc.add(lblTituloCalc, 0, 0, 2, 1); // Fila 0: título ocupando 2 columnas
        rootCalc.add(lblN1, 0, 1);               // Fila 1: etiqueta | caja
        rootCalc.add(txtN1, 1, 1);
        rootCalc.add(lblN2, 0, 2);               // Fila 2: etiqueta | caja
        rootCalc.add(txtN2, 1, 2);
        rootCalc.add(boxCalc, 0, 3, 2, 1);       // Fila 3: botones (2 columnas)
        rootCalc.add(lblResCalc, 0, 4, 2, 1);    // Fila 4: resultado (2 columnas)
        rootCalc.add(btnVol2, 0, 5, 2, 1);       // Fila 5: volver (2 columnas)

        fondoCalc.getChildren().add(rootCalc);
        Scene scCalc = new Scene(fondoCalc, 950, 600);

        // =====================================================================
        // 3. PIEDRA, PAPEL O TIJERA (StackPane + VBox + HBox)
        // =====================================================================

        // Fondo NEGRO
        StackPane fondoPPT = new StackPane();
        fondoPPT.setStyle("-fx-background-color: black;");

        // VBox vertical centrado
        VBox rootPPT = new VBox();
        rootPPT.setSpacing(20);
        rootPPT.setAlignment(Pos.CENTER);

        // Título en BLANCO
        Label lblTituloPPT = new Label("PIEDRA, PAPEL O TIJERA");
        lblTituloPPT.setFont(new Font(24));
        lblTituloPPT.setStyle("-fx-text-fill: white;");

        // Mensaje de resultado en BLANCO (cambia tras cada jugada)
        Label lblResPPT = new Label("Elige una opción:");
        lblResPPT.setFont(new Font(18));
        lblResPPT.setStyle("-fx-text-fill: white;");

        // HBox con las tres opciones en horizontal
        HBox boxPPT = new HBox();
        boxPPT.setSpacing(15);
        boxPPT.setAlignment(Pos.CENTER);

        Button btnPie = new Button("Piedra");
        Button btnPap = new Button("Papel");
        Button btnTij = new Button("Tijera");
        Button btnVol3 = new Button("Volver al menú");

        btnPie.setPrefSize(120, 45);
        btnPap.setPrefSize(120, 45);
        btnTij.setPrefSize(120, 45);
        btnVol3.setPrefSize(140, 35);

        btnPie.setFont(new Font(16));
        btnPap.setFont(new Font(16));
        btnTij.setFont(new Font(16));

        // Opciones en AMARILLO con texto mostaza oscuro; Volver en ROJO
        btnPie.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnPap.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnTij.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnVol3.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        // 0 = Piedra, 1 = Papel, 2 = Tijera
        // En cada botón la CPU elige al azar y se compara con la jugada del usuario

        // El usuario elige PIEDRA
        btnPie.setOnAction(e -> {
            int cpu = rnd.nextInt(3); // 0, 1 o 2
            if (cpu == 0) {
                lblResPPT.setText("CPU: Piedra -> Empate");
            } else if (cpu == 1) {
                lblResPPT.setText("CPU: Papel -> Pierdes");   // Papel envuelve piedra
            } else {
                lblResPPT.setText("CPU: Tijera -> ¡Ganas!");  // Piedra rompe tijera
            }
        });

        // El usuario elige PAPEL
        btnPap.setOnAction(e -> {
            int cpu = rnd.nextInt(3);
            if (cpu == 0) {
                lblResPPT.setText("CPU: Piedra -> ¡Ganas!");  // Papel envuelve piedra
            } else if (cpu == 1) {
                lblResPPT.setText("CPU: Papel -> Empate");
            } else {
                lblResPPT.setText("CPU: Tijera -> Pierdes");  // Tijera corta papel
            }
        });

        // El usuario elige TIJERA
        btnTij.setOnAction(e -> {
            int cpu = rnd.nextInt(3);
            if (cpu == 0) {
                lblResPPT.setText("CPU: Piedra -> Pierdes");  // Piedra rompe tijera
            } else if (cpu == 1) {
                lblResPPT.setText("CPU: Papel -> ¡Ganas!");   // Tijera corta papel
            } else {
                lblResPPT.setText("CPU: Tijera -> Empate");
            }
        });

        // Montaje: título, resultado, fila de botones y Volver
        boxPPT.getChildren().addAll(btnPie, btnPap, btnTij);
        rootPPT.getChildren().addAll(lblTituloPPT, lblResPPT, boxPPT, btnVol3);
        fondoPPT.getChildren().add(rootPPT);
        Scene scPPT = new Scene(fondoPPT, 950, 600);

        // =====================================================================
        // 4. QUIZ DE 5 PREGUNTAS (StackPane + VBox + HBox)
        // =====================================================================

        // Fondo NEGRO
        StackPane fondoQuiz = new StackPane();
        fondoQuiz.setStyle("-fx-background-color: black;");

        // VBox vertical con relleno interior de 20 px
        VBox rootQuiz = new VBox();
        rootQuiz.setSpacing(15);
        rootQuiz.setAlignment(Pos.CENTER);
        rootQuiz.setPadding(new Insets(20));

        // Texto de la pregunta en BLANCO
        Label lblPreg = new Label("1. ¿Qué método inicia la aplicación JavaFX?");
        lblPreg.setFont(new Font(18));
        lblPreg.setStyle("-fx-text-fill: white;");

        // Mensaje de estado (correcto / incorrecto) en BLANCO
        Label lblEstQuiz = new Label("Elige una respuesta");
        lblEstQuiz.setFont(new Font(15));
        lblEstQuiz.setStyle("-fx-text-fill: white;");

        // Las tres respuestas (el texto cambia en cada pregunta)
        Button btnA = new Button("A) start()");
        Button btnB = new Button("B) launch()");
        Button btnC = new Button("C) init()");

        // HBox con los botones de control abajo
        HBox boxControlQuiz = new HBox();
        boxControlQuiz.setSpacing(15);
        boxControlQuiz.setAlignment(Pos.CENTER);

        Button btnSig = new Button("Siguiente pregunta");
        Button btnRei = new Button("Reiniciar Quiz");
        Button btnVol4 = new Button("Volver al menú");

        boxControlQuiz.getChildren().addAll(btnSig, btnRei, btnVol4);

        btnA.setPrefSize(220, 40);
        btnB.setPrefSize(220, 40);
        btnC.setPrefSize(220, 40);
        btnSig.setPrefSize(170, 35);
        btnRei.setPrefSize(140, 35);
        btnVol4.setPrefSize(140, 35);

        btnA.setFont(new Font(14));
        btnB.setFont(new Font(14));
        btnC.setFont(new Font(14));

        // Respuestas en ROSA con texto granate
        btnA.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");
        btnB.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");
        btnC.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");
        // Siguiente en VERDE, Reiniciar en GRIS AZULADO, Volver en ROJO (los tres con texto blanco)
        btnSig.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        btnRei.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        btnVol4.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        // Respuesta A: si es la correcta suma un acierto.
        // Después desactiva A, B y C para que no se pueda responder dos veces.
        btnA.setOnAction(e -> {
            if (correcta == 1) {
                aciertos++;
                lblEstQuiz.setText("¡Correcto! Pulsa Siguiente");
            } else {
                lblEstQuiz.setText("Incorrecto. Pulsa Siguiente");
            }
            btnA.setDisable(true);
            btnB.setDisable(true);
            btnC.setDisable(true);
        });

        // Respuesta B (misma lógica)
        btnB.setOnAction(e -> {
            if (correcta == 2) {
                aciertos++;
                lblEstQuiz.setText("¡Correcto! Pulsa Siguiente");
            } else {
                lblEstQuiz.setText("Incorrecto. Pulsa Siguiente");
            }
            btnA.setDisable(true);
            btnB.setDisable(true);
            btnC.setDisable(true);
        });

        // Respuesta C (misma lógica)
        btnC.setOnAction(e -> {
            if (correcta == 3) {
                aciertos++;
                lblEstQuiz.setText("¡Correcto! Pulsa Siguiente");
            } else {
                lblEstQuiz.setText("Incorrecto. Pulsa Siguiente");
            }
            btnA.setDisable(true);
            btnB.setDisable(true);
            btnC.setDisable(true);
        });

        // SIGUIENTE: avanza de pregunta, reactiva las respuestas y cambia textos
        btnSig.setOnAction(e -> {
            numPreg++;
            lblEstQuiz.setText("Elige una respuesta");
            btnA.setDisable(false);
            btnB.setDisable(false);
            btnC.setDisable(false);

            if (numPreg == 2) {
                lblPreg.setText("2. ¿Qué componente representa la ventana?");
                btnA.setText("A) Scene");
                btnB.setText("B) Stage");
                btnC.setText("C) Node");
                correcta = 2; // B
            } else if (numPreg == 3) {
                lblPreg.setText("3. ¿Qué layout coloca nodos en filas y columnas?");
                btnA.setText("A) GridPane");
                btnB.setText("B) VBox");
                btnC.setText("C) FlowPane");
                correcta = 1; // A
            } else if (numPreg == 4) {
                lblPreg.setText("4. ¿Qué layout divide la ventana en 5 zonas?");
                btnA.setText("A) StackPane");
                btnB.setText("B) BorderPane");
                btnC.setText("C) AnchorPane");
                correcta = 2; // B
            } else if (numPreg == 5) {
                lblPreg.setText("5. ¿Qué método cambia la pantalla del Stage?");
                btnA.setText("A) setScene()");
                btnB.setText("B) show()");
                btnC.setText("C) addAll()");
                correcta = 1; // A
            } else {
                // Pasada la pregunta 5: fin del quiz, se muestra la nota
                // y se bloquean las respuestas y el botón Siguiente
                lblPreg.setText("Fin del Quiz. Aciertos: " + aciertos + " de 5");
                lblEstQuiz.setText("Pulsa Reiniciar Quiz para volver a jugar");
                btnA.setDisable(true);
                btnB.setDisable(true);
                btnC.setDisable(true);
                btnSig.setDisable(true);
            }
        });

        // REINICIAR: vuelve todo al estado de la pregunta 1
        btnRei.setOnAction(e -> {
            numPreg = 1;
            aciertos = 0;
            correcta = 2; // En la pregunta 1 la correcta es B
            lblPreg.setText("1. ¿Qué método inicia la aplicación JavaFX?");
            btnA.setText("A) start()");
            btnB.setText("B) launch()");
            btnC.setText("C) init()");
            lblEstQuiz.setText("Quiz reiniciado");
            btnA.setDisable(false);
            btnB.setDisable(false);
            btnC.setDisable(false);
            btnSig.setDisable(false);
        });

        // Montaje: pregunta, A, B, C, estado y fila de control
        rootQuiz.getChildren().addAll(lblPreg, btnA, btnB, btnC, lblEstQuiz, boxControlQuiz);
        fondoQuiz.getChildren().add(rootQuiz);
        Scene scQuiz = new Scene(fondoQuiz, 950, 600);

        // =====================================================================
        // NAVEGACIÓN ENTRE ESCENAS (stage.setScene)
        // =====================================================================

        // Desde el menú se abre cada juego
        btnJ1.setOnAction(e -> stage.setScene(scClics));
        btnJ2.setOnAction(e -> stage.setScene(scCalc));
        btnJ3.setOnAction(e -> stage.setScene(scPPT));
        btnJ4.setOnAction(e -> stage.setScene(scQuiz));

        // Desde cada juego, el botón rojo vuelve al menú
        btnVol1.setOnAction(e -> stage.setScene(scMenu));
        btnVol2.setOnAction(e -> stage.setScene(scMenu));
        btnVol3.setOnAction(e -> stage.setScene(scMenu));
        btnVol4.setOnAction(e -> stage.setScene(scMenu));

        // Configuración final de la ventana y arranque mostrando el menú
        stage.setTitle("Minijuegos DAM");
        stage.setScene(scMenu);
        stage.setWidth(950);
        stage.setHeight(600);
        stage.show();
    }
}
```
