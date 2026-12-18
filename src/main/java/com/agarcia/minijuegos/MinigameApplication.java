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

    int clicks = 0; // Cuántos topos llevas pillados

    int question = 1;      // En qué pregunta del quiz estamos
    int score = 0;         // Cuántas preguntas has acertado
    int correctOption = 2; // Cuál es la respuesta buena (1 = A, 2 = B, 3 = C). En la 1 es la B

    @Override
    public void start(Stage stage) { // Aquí empieza la aplicación. stage es la ventana

        // PÁGINA 1 (scene1): MENÚ
        VBox menuRoot = new VBox();             // Layout principal: pone las cosas una debajo de otra
        TilePane menuButtons = new TilePane();  // Layout de los botones: todas las celdas miden lo mismo

        Label lblTitle = new Label("MINIJUEGOS"); // Texto de arriba del menú

        Button btnGame1 = new Button("Pilla al topo"); // Botón que lleva al juego 1
        Button btnGame2 = new Button("Calculadora");
        Button btnGame3 = new Button("Piedra, papel o Spock");
        Button btnGame4 = new Button("Quiz");

        // Metemos los 4 botones en el TilePane
        menuButtons.getChildren().addAll(
                btnGame1,
                btnGame2,
                btnGame3,
                btnGame4
        );

        // Metemos el título y el TilePane en el VBox (el título arriba, los botones debajo)
        menuRoot.getChildren().addAll(
                lblTitle,
                menuButtons
        );

        btnGame1.setMaxWidth(Double.MAX_VALUE); // El botón se estira hasta llenar su celda (así todos iguales)
        btnGame2.setMaxWidth(Double.MAX_VALUE);
        btnGame3.setMaxWidth(Double.MAX_VALUE);
        btnGame4.setMaxWidth(Double.MAX_VALUE);

        menuButtons.setMaxWidth(340);           // Como mucho 340 de ancho, así solo caben 2 botones por fila
        menuButtons.setAlignment(Pos.CENTER);   // Los botones van en el centro
        menuButtons.setHgap(10);                // 10 de separación entre columnas
        menuButtons.setVgap(10);                // 10 de separación entre filas

        menuRoot.setAlignment(Pos.CENTER);      // Todo el menú va en el centro de la ventana
        menuRoot.setSpacing(10);                // 10 de separación entre el título y los botones

        Scene scene1 = new Scene(menuRoot, 600, 400); // Creamos la escena del menú de 600 x 400


        // PÁGINA 2 (scene2): PILLA AL TOPO (contador de clics)

        BorderPane clicksRoot = new BorderPane(); // Layout principal: arriba la barra, en el centro el juego

        HBox topBar = new HBox();                 // Barra de arriba: pone las cosas una al lado de otra
        AnchorPane field = new AnchorPane();      // Zona del campo: aquí colocamos el topo con anclas

        Label lblClicks = new Label("Has pillado 0 topos"); // Marcador

        Button btnReset1 = new Button("Reiniciar");
        Button btnBack1 = new Button("Volver");
        Button btnClick = new Button("Topo");      // El topo es un botón

        // Metemos el marcador y los botones en la barra de arriba
        topBar.getChildren().addAll(
                lblClicks,
                btnReset1,
                btnBack1
        );

        topBar.setAlignment(Pos.CENTER); // La barra va centrada
        topBar.setSpacing(10);           // 10 de separación entre sus cosas

        field.getChildren().add(btnClick); // Metemos el topo en el campo

        // Hay 9 agujeros (3 columnas x 3 filas). El topo empieza en el del medio
        AnchorPane.setLeftAnchor(btnClick, 270.0); // A 270 del borde izquierdo
        AnchorPane.setTopAnchor(btnClick, 140.0);  // A 140 del borde de arriba

        clicksRoot.setTop(topBar);      // La barra va arriba del BorderPane
        clicksRoot.setCenter(field);    // El campo va en el centro

        BorderPane.setMargin(topBar, new Insets(10)); // 10 de margen alrededor de la barra

        btnClick.setOnAction(e -> {      // Cuando pillas al topo...
            clicks++;                   // Suma 1 topo pillado
            lblClicks.setText("Has pillado " + clicks + " topos"); // Actualiza el marcador

            // El topo sale por otro agujero: random.nextInt(3) da 0, 1 o 2
            AnchorPane.setLeftAnchor(btnClick, 100.0 + random.nextInt(3) * 170); // 100, 270 o 440 desde la izquierda
            AnchorPane.setTopAnchor(btnClick, 40.0 + random.nextInt(3) * 100);   // 40, 140 o 240 desde arriba
        });

        btnReset1.setOnAction(e -> {    // Cuando pulsas Reiniciar...
            clicks = 0;                 // El contador vuelve a 0
            lblClicks.setText("Has pillado 0 topos"); // Y el marcador también
        });

        // Listener: cada vez que cambias el ancho de la ventana, lo escribe en la consola
        stage.widthProperty().addListener((obs, oldW, newW) -> {
            System.out.println("Nueva anchura: " + newW);
        });

        Scene scene2 = new Scene(clicksRoot, 600, 400); // Creamos la escena del topo


        // PÁGINA 3 (scene3): CALCULADORA

        GridPane calcRoot = new GridPane(); // Layout en forma de tabla: columnas y filas

        Label lblNumber1 = new Label("Número 1:");
        Label lblNumber2 = new Label("Número 2:");
        Label lblResult = new Label("Resultado:"); // Texto fijo, no cambia nunca
        Label lblTotal = new Label("");            // Al lado sale el número. Empieza vacío

        TextField txtNumber1 = new TextField(); // Caja donde escribes el primer número
        TextField txtNumber2 = new TextField(); // Caja donde escribes el segundo número

        Button btnAdd = new Button("+");
        Button btnSubtract = new Button("-");
        Button btnMultiply = new Button("*");
        Button btnDivide = new Button("/");
        Button btnBack2 = new Button("Volver");

        // add(cosa, columna, fila). Las columnas y filas empiezan en 0
        calcRoot.add(lblNumber1, 0, 0); // Columna 0, fila 0
        calcRoot.add(txtNumber1, 1, 0); // Columna 1, fila 0 (al lado de su texto)

        calcRoot.add(lblNumber2, 0, 1);
        calcRoot.add(txtNumber2, 1, 1);

        calcRoot.add(btnAdd, 0, 2);
        calcRoot.add(btnSubtract, 1, 2);
        calcRoot.add(btnMultiply, 0, 3);
        calcRoot.add(btnDivide, 1, 3);

        calcRoot.add(lblResult, 0, 4);
        calcRoot.add(lblTotal, 1, 4);       // Al lado de "Resultado:", igual que las cajas al lado de "Número 1:"

        calcRoot.add(btnBack2, 0, 5, 2, 1); // Columna 0, fila 5, ocupa 2 columnas y 1 fila

        calcRoot.setAlignment(Pos.CENTER); // La tabla va en el centro
        calcRoot.setHgap(10);              // 10 de separación entre columnas
        calcRoot.setVgap(10);              // 10 de separación entre filas

        btnAdd.setOnAction(e -> {          // Cuando pulsas +...
            int number1 = Integer.parseInt(txtNumber1.getText()); // Coge el texto de la caja y lo pasa a número
            int number2 = Integer.parseInt(txtNumber2.getText());
            lblTotal.setText("" + (number1 + number2)); // Suma y enseña el número. El "" + lo convierte en texto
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
            if (number2 == 0) {            // Si el segundo número es 0...
                lblTotal.setText("¿Entre 0? Eso no se puede, listillo"); // No dividimos, que da error
            } else {                       // Si no es 0...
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
