package com.aula.biblioteca.controlador;

import com.aula.biblioteca.modelo.Biblioteca;
import com.aula.biblioteca.modelo.Libro;
import com.aula.biblioteca.vista.VistaNuevoLibro;
import javafx.scene.control.Alert;

public class ControladorNuevoLibro {

    private final Biblioteca modelo;
    private final VistaNuevoLibro vista;
    private Libro libroCreado;

    /**
     * Inicializa el controlador del dialogo de alta de libros.
     * @param modelo Catalogo donde comprobar duplicados
     * @param vista Vista modal del formulario de nuevo libro
     */
    public ControladorNuevoLibro(Biblioteca modelo, VistaNuevoLibro vista) {
        this.modelo = modelo;
        this.vista = vista;
        registrarEventos();
    }

    private void registrarEventos() {
        vista.getBtnGuardar().setOnAction(e -> guardarLibro());
        vista.getBtnCancelar().setOnAction(e -> cancelar());
    }

    private void guardarLibro() {
        String titulo = vista.getTxtTitulo().getText() == null ? "" : vista.getTxtTitulo().getText().trim();
        String autor = vista.getTxtAutor().getText() == null ? "" : vista.getTxtAutor().getText().trim();
        String generoRaw = vista.getCmbGenero().getEditor().getText();
        String genero = generoRaw == null ? "" : generoRaw.trim().toLowerCase();

        if (titulo.isEmpty()) {
            mostrarAviso("Falta el titulo Escribelo para poder guardar");
            return;
        }
        if (autor.isEmpty()) {
            mostrarAviso("Falta el autor Escribelo para poder guardar");
            return;
        }
        if (genero.isEmpty()) {
            mostrarAviso("Falta el genero Selecciona o escribe uno para poder guardar");
            return;
        }
        if (modelo.existe(titulo, autor)) {
            mostrarAviso("Ese libro ya existe en el catalogo Cambia el titulo o el autor");
            return;
        }

        int anio = vista.getSpnAnio().getValue();
        int paginas = vista.getSpnPaginas().getValue();
        libroCreado = new Libro(titulo, autor, anio, paginas, genero, true);
        vista.getStage().close();
    }

    private void cancelar() {
        libroCreado = null;
        vista.getStage().close();
    }

    private void mostrarAviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Datos incompletos o repetidos");
        alerta.setHeaderText("No se puede guardar el libro");
        alerta.setContentText(mensaje);
        alerta.initOwner(vista.getStage());
        alerta.showAndWait();
    }

    /**
     * Devuelve el libro validado y creado en el formulario o null si se cancelo.
     * @return Instancia de Libro creada o null
     */
    public Libro getLibroCreado() {
        return libroCreado;
    }
}