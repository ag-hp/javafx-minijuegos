package com.agarcia.minijuegos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Random;

public class MinigameApplication extends Application {
    private int clics = 0;
    private int numPreg = 1;
    private int aciertos = 0;
    private int correcta = 2; // 1 = A, 2 = B, 3 = C

    @Override
    public void start(Stage stage) throws IOException {
        Random rnd = new Random();

        // PANTALLA MENÚ DE MINIJUEGOS (StackPane + VBox + HBox)
        StackPane fondoMenu = new StackPane();
        fondoMenu.setStyle("-fx-background-color: black;");

        VBox rootMenu = new VBox();
        rootMenu.setSpacing(20);
        rootMenu.setAlignment(Pos.CENTER);

        Label lblTitulo = new Label("MINIJUEGOS");
        lblTitulo.setFont(new Font(70));
        lblTitulo.setStyle("-fx-text-fill: white;");
        VBox.setMargin(lblTitulo, new Insets(10, 0, 20, 0));

        Button btnJ1 = new Button("1. Contador de Clics");
        Button btnJ2 = new Button("2. Calculadora");
        Button btnJ3 = new Button("3. Piedra, Papel o Tijera");
        Button btnJ4 = new Button("4. Quiz de 5 preguntas");

        btnJ1.setPrefSize(350, 90);
        btnJ2.setPrefSize(350, 90);
        btnJ3.setPrefSize(350, 90);
        btnJ4.setPrefSize(350, 90);

        btnJ1.setFont(new Font(18));
        btnJ2.setFont(new Font(18));
        btnJ3.setFont(new Font(18));
        btnJ4.setFont(new Font(18));

        btnJ1.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: #1B5E20;");
        btnJ2.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnJ3.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnJ4.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");

        HBox fila1 = new HBox();
        fila1.setSpacing(20);
        fila1.setAlignment(Pos.CENTER);
        fila1.getChildren().addAll(btnJ1, btnJ2);

        HBox fila2 = new HBox();
        fila2.setSpacing(20);
        fila2.setAlignment(Pos.CENTER);
        fila2.getChildren().addAll(btnJ3, btnJ4);

        rootMenu.getChildren().addAll(lblTitulo, fila1, fila2);
        fondoMenu.getChildren().add(rootMenu);
        Scene scMenu = new Scene(fondoMenu, 950, 600);

        // 1. CONTADOR DE CLICS (BorderPane + HBox + AnchorPane)
        BorderPane rootClics = new BorderPane();
        rootClics.setStyle("-fx-background-color: black;");

        HBox topClics = new HBox();
        topClics.setSpacing(20);
        topClics.setAlignment(Pos.CENTER);
        BorderPane.setMargin(topClics, new Insets(15, 10, 15, 10));

        Label lblPuntos = new Label("Clics: 0");
        lblPuntos.setFont(new Font(20));
        lblPuntos.setStyle("-fx-text-fill: white;");

        Button btnReiniciarClics = new Button("Reiniciar");
        btnReiniciarClics.setPrefSize(110, 35);
        btnReiniciarClics.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

        Button btnVol1 = new Button("Volver al menú");
        btnVol1.setPrefSize(140, 35);
        btnVol1.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        topClics.getChildren().addAll(lblPuntos, btnReiniciarClics, btnVol1);
        rootClics.setTop(topClics);

        AnchorPane zonaClics = new AnchorPane();
        Button btnObj = new Button("¡Púlsame!");
        btnObj.setPrefSize(120, 45);
        btnObj.setFont(new Font(16));
        btnObj.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: #1B5E20;");
        AnchorPane.setLeftAnchor(btnObj, 400.0);
        AnchorPane.setTopAnchor(btnObj, 200.0);

        // Evento de acción: suma clics y mueve el botón dentro de los límites actuales
        btnObj.setOnAction(e -> {
            clics++;
            lblPuntos.setText("Clics: " + clics);

            int maxAncho = (int) (zonaClics.getWidth() - btnObj.getWidth());
            int maxAlto = (int) (zonaClics.getHeight() - btnObj.getHeight());
            if (maxAncho < 50) maxAncho = 50;
            if (maxAlto < 50) maxAlto = 50;

            AnchorPane.setLeftAnchor(btnObj, (double) rnd.nextInt(maxAncho));
            AnchorPane.setTopAnchor(btnObj, (double) rnd.nextInt(maxAlto));
        });

        btnReiniciarClics.setOnAction(e -> {
            clics = 0;
            lblPuntos.setText("Clics: 0");
            AnchorPane.setLeftAnchor(btnObj, 400.0);
            AnchorPane.setTopAnchor(btnObj, 200.0);
        });

        // Listener de tamaño de ventana (UT1f) para evitar que el botón quede fuera si se reduce
        stage.widthProperty().addListener((obs, oldW, newW) -> {
            AnchorPane.setLeftAnchor(btnObj, 100.0);
        });

        zonaClics.getChildren().add(btnObj);
        rootClics.setCenter(zonaClics);
        Scene scClics = new Scene(rootClics, 950, 600);


        // 2. CALCULADORA DE DOS NÚMEROS (StackPane + GridPane + HBox)
        StackPane fondoCalc = new StackPane();
        fondoCalc.setStyle("-fx-background-color: black;");

        GridPane rootCalc = new GridPane();
        rootCalc.setHgap(15);
        rootCalc.setVgap(15);
        rootCalc.setAlignment(Pos.CENTER);

        Label lblTituloCalc = new Label("CALCULADORA");
        lblTituloCalc.setFont(new Font(24));
        lblTituloCalc.setStyle("-fx-text-fill: white;");

        Label lblN1 = new Label("Número 1:");
        lblN1.setFont(new Font(16));
        lblN1.setStyle("-fx-text-fill: white;");
        TextField txtN1 = new TextField();

        Label lblN2 = new Label("Número 2:");
        lblN2.setFont(new Font(16));
        lblN2.setStyle("-fx-text-fill: white;");
        TextField txtN2 = new TextField();

        HBox boxCalc = new HBox();
        boxCalc.setSpacing(15);
        boxCalc.setAlignment(Pos.CENTER);

        Button btnSum = new Button("+");
        Button btnRes = new Button("-");
        Button btnMul = new Button("*");
        Button btnDiv = new Button("/");
        Button btnLimpiarCalc = new Button("C");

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

        btnSum.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnRes.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnMul.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnDiv.setStyle("-fx-background-color: #2196F3; -fx-text-fill: #0D47A1;");
        btnLimpiarCalc.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");

        boxCalc.getChildren().addAll(btnSum, btnRes, btnMul, btnDiv, btnLimpiarCalc);

        Label lblResCalc = new Label("Resultado: ");
        lblResCalc.setFont(new Font(18));
        lblResCalc.setStyle("-fx-text-fill: white;");

        Button btnVol2 = new Button("Volver al menú");
        btnVol2.setPrefSize(140, 35);
        btnVol2.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        btnSum.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                lblResCalc.setText("Resultado: " + (n1 + n2));
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

        btnRes.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                lblResCalc.setText("Resultado: " + (n1 - n2));
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

        btnMul.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                lblResCalc.setText("Resultado: " + (n1 * n2));
            } catch (NumberFormatException ex) {
                lblResCalc.setText("Error: Introduce dos números válidos");
            }
        });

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

        btnLimpiarCalc.setOnAction(e -> {
            txtN1.setText("");
            txtN2.setText("");
            lblResCalc.setText("Resultado: ");
        });

        // Uso de colspan en GridPane (UT1e)
        rootCalc.add(lblTituloCalc, 0, 0, 2, 1);
        rootCalc.add(lblN1, 0, 1);
        rootCalc.add(txtN1, 1, 1);
        rootCalc.add(lblN2, 0, 2);
        rootCalc.add(txtN2, 1, 2);
        rootCalc.add(boxCalc, 0, 3, 2, 1);
        rootCalc.add(lblResCalc, 0, 4, 2, 1);
        rootCalc.add(btnVol2, 0, 5, 2, 1);

        fondoCalc.getChildren().add(rootCalc);
        Scene scCalc = new Scene(fondoCalc, 950, 600);


        // 3. PIEDRA, PAPEL O TIJERA (StackPane + VBox + HBox)
        StackPane fondoPPT = new StackPane();
        fondoPPT.setStyle("-fx-background-color: black;");

        VBox rootPPT = new VBox();
        rootPPT.setSpacing(20);
        rootPPT.setAlignment(Pos.CENTER);

        Label lblTituloPPT = new Label("PIEDRA, PAPEL O TIJERA");
        lblTituloPPT.setFont(new Font(24));
        lblTituloPPT.setStyle("-fx-text-fill: white;");

        Label lblResPPT = new Label("Elige una opción:");
        lblResPPT.setFont(new Font(18));
        lblResPPT.setStyle("-fx-text-fill: white;");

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

        btnPie.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnPap.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnTij.setStyle("-fx-background-color: #FFCA28; -fx-text-fill: #8D6E00;");
        btnVol3.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        // 0 = Piedra, 1 = Papel, 2 = Tijera
        btnPie.setOnAction(e -> {
            int cpu = rnd.nextInt(3);
            if (cpu == 0) {
                lblResPPT.setText("CPU: Piedra -> Empate");
            } else if (cpu == 1) {
                lblResPPT.setText("CPU: Papel -> Pierdes");
            } else {
                lblResPPT.setText("CPU: Tijera -> ¡Ganas!");
            }
        });

        btnPap.setOnAction(e -> {
            int cpu = rnd.nextInt(3);
            if (cpu == 0) {
                lblResPPT.setText("CPU: Piedra -> ¡Ganas!");
            } else if (cpu == 1) {
                lblResPPT.setText("CPU: Papel -> Empate");
            } else {
                lblResPPT.setText("CPU: Tijera -> Pierdes");
            }
        });

        btnTij.setOnAction(e -> {
            int cpu = rnd.nextInt(3);
            if (cpu == 0) {
                lblResPPT.setText("CPU: Piedra -> Pierdes");
            } else if (cpu == 1) {
                lblResPPT.setText("CPU: Papel -> ¡Ganas!");
            } else {
                lblResPPT.setText("CPU: Tijera -> Empate");
            }
        });

        boxPPT.getChildren().addAll(btnPie, btnPap, btnTij);
        rootPPT.getChildren().addAll(lblTituloPPT, lblResPPT, boxPPT, btnVol3);
        fondoPPT.getChildren().add(rootPPT);
        Scene scPPT = new Scene(fondoPPT, 950, 600);


        // 4. QUIZ DE 5 PREGUNTAS (StackPane + VBox + HBox)
        StackPane fondoQuiz = new StackPane();
        fondoQuiz.setStyle("-fx-background-color: black;");

        VBox rootQuiz = new VBox();
        rootQuiz.setSpacing(15);
        rootQuiz.setAlignment(Pos.CENTER);
        rootQuiz.setPadding(new Insets(20));

        Label lblPreg = new Label("1. ¿Qué método inicia la aplicación JavaFX?");
        lblPreg.setFont(new Font(18));
        lblPreg.setStyle("-fx-text-fill: white;");

        Label lblEstQuiz = new Label("Elige una respuesta");
        lblEstQuiz.setFont(new Font(15));
        lblEstQuiz.setStyle("-fx-text-fill: white;");

        Button btnA = new Button("A) start()");
        Button btnB = new Button("B) launch()");
        Button btnC = new Button("C) init()");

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

        btnA.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");
        btnB.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");
        btnC.setStyle("-fx-background-color: #F06292; -fx-text-fill: #880E4F;");
        btnSig.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        btnRei.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        btnVol4.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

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
                correcta = 2;
            } else if (numPreg == 3) {
                lblPreg.setText("3. ¿Qué layout coloca nodos en filas y columnas?");
                btnA.setText("A) GridPane");
                btnB.setText("B) VBox");
                btnC.setText("C) FlowPane");
                correcta = 1;
            } else if (numPreg == 4) {
                lblPreg.setText("4. ¿Qué layout divide la ventana en 5 zonas?");
                btnA.setText("A) StackPane");
                btnB.setText("B) BorderPane");
                btnC.setText("C) AnchorPane");
                correcta = 2;
            } else if (numPreg == 5) {
                lblPreg.setText("5. ¿Qué método cambia la pantalla del Stage?");
                btnA.setText("A) setScene()");
                btnB.setText("B) show()");
                btnC.setText("C) addAll()");
                correcta = 1;
            } else {
                lblPreg.setText("Fin del Quiz. Aciertos: " + aciertos + " de 5");
                lblEstQuiz.setText("Pulsa Reiniciar Quiz para volver a jugar");
                btnA.setDisable(true);
                btnB.setDisable(true);
                btnC.setDisable(true);
                btnSig.setDisable(true);
            }
        });

        btnRei.setOnAction(e -> {
            numPreg = 1;
            aciertos = 0;
            correcta = 2;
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

        rootQuiz.getChildren().addAll(lblPreg, btnA, btnB, btnC, lblEstQuiz, boxControlQuiz);
        fondoQuiz.getChildren().add(rootQuiz);
        Scene scQuiz = new Scene(fondoQuiz, 950, 600);

        // NAVEGACIÓN ENTRE ESCENAS (stage.setScene)
        btnJ1.setOnAction(e -> stage.setScene(scClics));
        btnJ2.setOnAction(e -> stage.setScene(scCalc));
        btnJ3.setOnAction(e -> stage.setScene(scPPT));
        btnJ4.setOnAction(e -> stage.setScene(scQuiz));

        btnVol1.setOnAction(e -> stage.setScene(scMenu));
        btnVol2.setOnAction(e -> stage.setScene(scMenu));
        btnVol3.setOnAction(e -> stage.setScene(scMenu));
        btnVol4.setOnAction(e -> stage.setScene(scMenu));

        stage.setTitle("Minijuegos DAM");
        stage.setScene(scMenu);
        stage.setWidth(950);
        stage.setHeight(600);
        stage.show();
    }
}
