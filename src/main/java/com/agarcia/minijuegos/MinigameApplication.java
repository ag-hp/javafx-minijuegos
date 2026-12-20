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
    Random random = new Random(); // Números al azar (topo y Antonio)

    int clicks = 0;
    int question = 1;      // Pregunta actual del quiz
    int score = 0;         // Aciertos
    int correctOption = 2; // Respuesta correcta (1 = A, 2 = B, 3 = C)

    @Override
    public void start(Stage stage) { // Stage (la ventana)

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

        btnGame1.setMaxWidth(Double.MAX_VALUE); // Se estira para llenar su celda
        btnGame2.setMaxWidth(Double.MAX_VALUE);
        btnGame3.setMaxWidth(Double.MAX_VALUE);
        btnGame4.setMaxWidth(Double.MAX_VALUE);

        menuButtons.setMaxWidth(340);         // Máximo 340 de ancho: 2 botones por fila
        menuButtons.setAlignment(Pos.CENTER); // Botones centrados
        menuButtons.setHgap(10);              // Separación entre columnas
        menuButtons.setVgap(10);              // Separación entre filas

        menuRoot.setAlignment(Pos.CENTER); // Menú centrado
        menuRoot.setSpacing(10);           // Separación entre título y botones

        Scene scene1 = new Scene(menuRoot, 600, 400); // Escena del menú

        // PÁGINA 2 (scene2): PILLA AL TOPO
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
        topBar.setSpacing(10); // Separación entre elementos

        field.getChildren().add(btnClick); // El topo va dentro del campo

        // 9 agujeros: 3 columnas x 3 filas
        AnchorPane.setLeftAnchor(btnClick, 270.0); // Empieza a 270 de la izquierda
        AnchorPane.setTopAnchor(btnClick, 140.0);  // y a 140 de arriba

        clicksRoot.setTop(topBar);
        clicksRoot.setCenter(field);

        BorderPane.setMargin(topBar, new Insets(10)); // Margen alrededor de la barra

        btnClick.setOnAction(e -> {
            clicks++;
            lblClicks.setText("Has pillado " + clicks + " topos"); // Actualiza el marcador

            AnchorPane.setLeftAnchor(btnClick, 100.0 + random.nextInt(3) * 170);
            AnchorPane.setTopAnchor(btnClick, 40.0 + random.nextInt(3) * 100);
        });

        btnReset1.setOnAction(e -> { // Al pulsar Reiniciar
            clicks = 0;              // Contador a 0
            lblClicks.setText("Has pillado 0 topos");
        });

        // Avisa por consola cuando cambia el ancho de la ventana
        stage.widthProperty().addListener((obs, oldW, newW) -> {
            System.out.println("Nueva anchura: " + newW);
        });

        Scene scene2 = new Scene(clicksRoot, 600, 400);

        // PÁGINA 3 (scene3): CALCULADORA
        GridPane calcRoot = new GridPane();

        Label lblNumber1 = new Label("Número 1:");
        Label lblNumber2 = new Label("Número 2:");
        Label lblResult = new Label("Resultado:");
        Label lblTotal = new Label(""); // Aquí sale el resultado. Empieza vacío

        TextField txtNumber1 = new TextField();
        TextField txtNumber2 = new TextField();

        Button btnAdd = new Button("+");
        Button btnSubtract = new Button("-");
        Button btnMultiply = new Button("*");
        Button btnDivide = new Button("/");
        Button btnBack2 = new Button("Volver");

        // Columnas y filas empiezan en 0
        calcRoot.add(lblNumber1, 0, 0); // Columna 0, fila 0
        calcRoot.add(txtNumber1, 1, 0); // Columna 1, fila 0

        calcRoot.add(lblNumber2, 0, 1);
        calcRoot.add(txtNumber2, 1, 1);

        calcRoot.add(btnAdd, 0, 2);
        calcRoot.add(btnSubtract, 1, 2);
        calcRoot.add(btnMultiply, 0, 3);
        calcRoot.add(btnDivide, 1, 3);

        calcRoot.add(lblResult, 0, 4);
        calcRoot.add(lblTotal, 1, 4); // Al lado de "Resultado:"

        calcRoot.add(btnBack2, 0, 5, 2, 1);

        calcRoot.setAlignment(Pos.CENTER);
        calcRoot.setHgap(10);
        calcRoot.setVgap(10);

        btnAdd.setOnAction(e -> { // Al pulsar +
            int number1 = Integer.parseInt(txtNumber1.getText()); // Pasa el texto a número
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
            if (number2 == 0) { // Si el segundo es 0...
                lblTotal.setText("¿Entre 0? Eso no se puede, listillo"); // no se puede dividir
            } else { // Si no...
                lblTotal.setText("" + (number1 / number2)); // divide
            }
        });

        Scene scene3 = new Scene(calcRoot, 600, 400); // Escena de la calculadora


        // PÁGINA 4 (scene4): PIEDRA, PAPEL, TIJERA, LAGARTO O SPOCK
        VBox rpsRoot = new VBox(); // Una cosa debajo de otra
        HBox options = new HBox(); // Fila con los 5 botones

        Label lblRpsTitle = new Label("Piedra, papel, tijera, lagarto o Spock");
        Label lblRpsResult = new Label("Elige, que Antonio está esperando"); // Aquí sale quién gana

        Button btnRock = new Button("Piedra");
        Button btnPaper = new Button("Papel");
        Button btnScissors = new Button("Tijera");
        Button btnLizard = new Button("Lagarto");
        Button btnSpock = new Button("Spock");
        Button btnBack3 = new Button("Volver");

        // Los 5 botones en la fila
        options.getChildren().addAll(
                btnRock,
                btnPaper,
                btnScissors,
                btnLizard,
                btnSpock
        );

        options.setAlignment(Pos.CENTER); // Fila centrada
        options.setSpacing(10);           // Separación entre botones

        // Todo en el VBox, de arriba abajo
        rpsRoot.getChildren().addAll(
                lblRpsTitle,
                options,
                lblRpsResult,
                btnBack3
        );

        rpsRoot.setAlignment(Pos.CENTER); // Todo centrado
        rpsRoot.setSpacing(10);           // Separación entre elementos

        // Antonio: 0 = piedra, 1 = papel, 2 = tijera, 3 = lagarto, 4 = Spock

        btnRock.setOnAction(e -> {      // Tú sacas piedra
            int pc = random.nextInt(5); // Antonio saca del 0 al 4
            if (pc == 0) {              // Piedra
                lblRpsResult.setText("Antonio sacó piedra. Has empatado");
            } else if (pc == 1) {       // Papel
                lblRpsResult.setText("Antonio sacó papel. Pierdes por tonto");
            } else if (pc == 2) {       // Tijera
                lblRpsResult.setText("Antonio sacó tijera. Ganaste porque hiciste trampa");
            } else if (pc == 3) {       // Lagarto
                lblRpsResult.setText("Antonio sacó lagarto. Ganaste porque hiciste trampa");
            } else {                    // Spock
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

        Scene scene4 = new Scene(rpsRoot, 600, 400); // Escena de piedra, papel...


        // PÁGINA 5 (scene5): QUIZ
        VBox quizRoot = new VBox();    // Una cosa debajo de otra
        HBox quizButtons = new HBox(); // Fila con Siguiente, Reiniciar y Volver

        Label lblQuestion = new Label("1. ¿Qué método inicia la aplicación JavaFX?"); // La pregunta
        Label lblAnswer = new Label(""); // Si has acertado. Empieza vacío

        Button btnA = new Button("A) start()"); // Las respuestas son botones
        Button btnB = new Button("B) launch()");
        Button btnC = new Button("C) init()");

        Button btnNext = new Button("Siguiente");
        Button btnReset4 = new Button("Reiniciar");
        Button btnBack4 = new Button("Volver");

        // Los 3 botones en la fila
        quizButtons.getChildren().addAll(
                btnNext,
                btnReset4,
                btnBack4
        );

        quizButtons.setAlignment(Pos.CENTER); // Fila centrada
        quizButtons.setSpacing(10);           // Separación entre botones

        // Todo en el VBox, de arriba abajo
        quizRoot.getChildren().addAll(
                lblQuestion,
                btnA,
                btnB,
                btnC,
                lblAnswer,
                quizButtons
        );

        quizRoot.setAlignment(Pos.CENTER);   // Todo centrado
        quizRoot.setSpacing(10);             // Separación entre elementos
        quizRoot.setPadding(new Insets(20)); // Margen interior de 20

        btnA.setOnAction(e -> {       // Al pulsar la A
            if (correctOption == 1) { // Si la buena es la A
                score++;              // Suma un acierto
                lblAnswer.setText("Ole ole y ole los caracoles!!");
            } else {                  // Si no, has fallado
                lblAnswer.setText("Mal no, FATAL, pero vuelve a intentarlo");
            }
            correctOption = 0;        // 0 = ya respondida, no suma más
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
            question++;            // Siguiente pregunta
            lblAnswer.setText(""); // Borra el mensaje

            if (question == 2) { // Pregunta 2
                lblQuestion.setText("2. ¿Qué componente representa la ventana?"); // Cambia la pregunta
                btnA.setText("A) Scene"); // Cambia las respuestas
                btnB.setText("B) Stage");
                btnC.setText("C) Node");
                correctOption = 2; // La buena es la B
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
            } else { // Después de la 5, se acaba
                lblQuestion.setText("Se acabó. Has acertado " + score + " de 5"); // Muestra los aciertos
                correctOption = 0; // Ya no suma puntos
            }
        });

        btnReset4.setOnAction(e -> { // Reiniciar: todo como al principio
            question = 1;      // Pregunta 1
            score = 0;         // Aciertos a 0
            correctOption = 2; // En la 1 la buena es la B
            lblQuestion.setText("1. ¿Qué método inicia la aplicación JavaFX?"); // Pregunta 1 otra vez
            btnA.setText("A) start()"); // Y sus respuestas
            btnB.setText("B) launch()");
            btnC.setText("C) init()");
            lblAnswer.setText(""); // Borra el mensaje
        });

        Scene scene5 = new Scene(quizRoot, 600, 400); // Escena del quiz


        // Cambiar de escena

        btnGame1.setOnAction(e -> stage.setScene(scene2)); // Menú -> Pilla al topo
        btnGame2.setOnAction(e -> stage.setScene(scene3)); // Menú -> Calculadora
        btnGame3.setOnAction(e -> stage.setScene(scene4)); // Menú -> Piedra, papel o Spock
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
        launch(); // Arranca JavaFX y llama a start()
    }
}
