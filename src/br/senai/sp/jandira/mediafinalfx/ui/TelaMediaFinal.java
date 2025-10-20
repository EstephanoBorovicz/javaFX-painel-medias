package br.senai.sp.jandira.mediafinalfx.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaMediaFinal extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setWidth(500);
        stage.setResizable(false);
        stage.setTitle("Média Final");

        //criar painel principal (root)
        BorderPane root = new BorderPane();

        //criar label com título da tela
        Label titulo = new Label();
        titulo.setText("Escola SENAI \"Prof. Vicente Amato \"");
        titulo.setStyle("-fx-font-size:15");
        titulo.setAlignment(Pos.CENTER);

        HBox header = new HBox();
        header.setStyle("-fx-background-color: #bcc8af");
        header.getChildren().addAll(titulo);
        header.setAlignment(Pos.CENTER);

        //criar formulario
        VBox painelFormulario = new VBox();
        painelFormulario.setPadding(new Insets(10));
        Label lblNomeAluno = new Label("Nome do Aluno");
        Label lblNota1 = new Label("Nota 1");
        Label lblNota2 = new Label("Nota 2");
        Label lblNota3 = new Label("Nota 3");
        Label lblNota4 = new Label("Nota 4");
        TextField tfNomeAluno = new TextField();
        TextField tfNota1 = new TextField();
        TextField tfNota2 = new TextField();
        TextField tfNota3 = new TextField();
        TextField tfNota4 = new TextField();
        painelFormulario.getChildren().addAll(
                lblNomeAluno,tfNomeAluno,
                lblNota1,tfNota1,
                lblNota2,tfNota2,
                lblNota3, tfNota3,
                lblNota4, tfNota4
        );

        //criar painel de botoes
        VBox painelBotoes = new VBox();
        painelBotoes.setStyle("-fx-background-color: #5A51F4");
        painelBotoes.setSpacing(15);
        painelBotoes.setPadding(new Insets(15));
        painelBotoes.setAlignment(Pos.CENTER);
        Button btCalcularMedia = new Button("Calcular Média");
        btCalcularMedia.setPrefSize(100,30);
        Button btLimpar = new Button("Limpar");
        btLimpar.setPrefSize(60,30);
        Button btSair = new Button("Sair");
        btSair.setPrefSize(60,30);
        painelBotoes.getChildren().addAll(
                btCalcularMedia,btLimpar,btSair
        );

        //criar painel de resultados
        VBox painelResultado = new VBox();
        painelResultado.setStyle("-fx-background-color: #00ffa5");
        Label lbResultados = new Label("Resultados:");
        Label lbNomeResultados = new Label("Nome do Aluno: ");
        Label lbMediaFinal = new Label("Média final: ");
        Label lbSituacao = new Label("Situação: ");
        painelResultado.getChildren().addAll(
                lbResultados, lbNomeResultados,
                lbMediaFinal, lbSituacao
        );

        //criar cena
        Scene scene = new Scene(root);

        //adicionando conteúdo ao root
        root.setTop(header);
        root.setCenter(painelFormulario);
        root.setRight(painelBotoes);
        root.setBottom(painelResultado);

        //colocar a cena no stage
        stage.setScene(scene);
        stage.show();
    }
}
