package com.aula.biblioteca;

import com.aula.biblioteca.controlador.ControladorPrincipal;
import com.aula.biblioteca.modelo.Biblioteca;
import com.aula.biblioteca.vista.VistaPrincipal;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BibliotecaApp extends Application {

    /**
     * Inicia la aplicacion creando el modelo, la vista y el controlador principal.
     * @param stage Escenario principal de JavaFX
     */
    @Override
    public void start(Stage stage) {
        Biblioteca modelo = Biblioteca.conDatosDeEjemplo();
        VistaPrincipal vista = new VistaPrincipal();
        new ControladorPrincipal(modelo, vista, stage);
        stage.setTitle("Biblioteca");
        stage.setScene(new Scene(vista.getRaiz(), 900, 550));
        stage.setMinWidth(750);
        stage.setMinHeight(450);
        stage.show();
    }

    /**
     * Punto de entrada principal de la aplicacion.
     * @param args Argumentos de linea de comandos
     */
    public static void main(String[] args) {
        launch(args);
    }
}