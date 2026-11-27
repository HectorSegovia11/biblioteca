package com.aula.biblioteca.controlador;

import com.aula.biblioteca.modelo.Biblioteca;
import com.aula.biblioteca.modelo.Libro;
import com.aula.biblioteca.vista.VistaNuevoLibro;
import com.aula.biblioteca.vista.VistaPrincipal;
import java.util.Comparator;
import java.util.Optional;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

public class ControladorPrincipal {

    private final Biblioteca modelo;
    private final VistaPrincipal vista;
    private final Stage stage;
    private final FilteredList<Libro> filtrados;
    private final SortedList<Libro> ordenados;

    /**
     * Inicializa el controlador principal conectando modelo y vista y registrando todos los eventos.
     * @param modelo Instancia del catalogo de biblioteca
     * @param vista Instancia de la vista principal
     * @param stage Ventana principal de la aplicacion
     */
    public ControladorPrincipal(Biblioteca modelo, VistaPrincipal vista, Stage stage) {
        this.modelo = modelo;
        this.vista = vista;
        this.stage = stage;
        this.filtrados = new FilteredList<>(modelo.getLibros());
        this.ordenados = new SortedList<>(filtrados);

        vista.getLista().setItems(ordenados);
        vista.actualizarGeneros(modelo.generos());
        actualizarLista();

        configurarAtajos();
        configurarBindings();
        registrarEventosFiltros();
        registrarEventosSeleccion();
        registrarEventosAcciones();
    }

    private void configurarAtajos() {
        vista.getItemNuevoLibro().setAccelerator(new KeyCodeCombination(KeyCode.N, KeyCombination.SHORTCUT_DOWN));
        vista.getItemSalir().setAccelerator(new KeyCodeCombination(KeyCode.Q, KeyCombination.SHORTCUT_DOWN));
    }

    private void configurarBindings() {
        vista.getItemEliminar().disableProperty().bind(
                vista.getLista().getSelectionModel().selectedItemProperty().isNull()
        );
    }

    private void registrarEventosFiltros() {
        vista.getTxtBusqueda().textProperty().addListener((obs, ant, nue) -> actualizarLista());
        vista.getCmbGenero().valueProperty().addListener((obs, ant, nue) -> actualizarLista());
        vista.getGrupoDisponibilidad().selectedToggleProperty().addListener((obs, ant, nue) -> actualizarLista());
        vista.getCmbOrden().valueProperty().addListener((obs, ant, nue) -> actualizarOrden(nue));
    }

    private void registrarEventosSeleccion() {
        vista.getLista().getSelectionModel().selectedItemProperty().addListener((obs, ant, nue) -> actualizarSeleccion(nue));
    }

    private void registrarEventosAcciones() {
        vista.getItemPrestar().setOnAction(e -> prestarSeleccionado());
        vista.getItemDevolver().setOnAction(e -> devolverSeleccionado());
        vista.getItemEliminar().setOnAction(e -> eliminarSeleccionado());
        vista.getItemNuevoLibro().setOnAction(e -> abrirDialogoNuevoLibro());
        vista.getItemAcercaDe().setOnAction(e -> mostrarAcercaDe());
        vista.getItemSalir().setOnAction(e -> confirmarSalida());
        stage.setOnCloseRequest(e -> {
            e.consume();
            confirmarSalida();
        });
    }

    private void actualizarLista() {
        filtrados.setPredicate(this::cumpleFiltros);
        vista.mostrarContador(filtrados.size(), modelo.getLibros().size());
    }

    private void actualizarOrden(String criterio) {
        if (criterio == null || criterio.equals("Sin orden")) {
            ordenados.setComparator(null);
        } else if (criterio.equals("Título")) {
            ordenados.setComparator(Comparator.comparing(Libro::getTitulo, String.CASE_INSENSITIVE_ORDER));
        } else if (criterio.equals("Autor")) {
            ordenados.setComparator(Comparator.comparing(Libro::getAutor, String.CASE_INSENSITIVE_ORDER));
        } else if (criterio.equals("Año")) {
            ordenados.setComparator(Comparator.comparingInt(Libro::getAnio));
        }
    }

    private boolean cumpleFiltros(Libro libro) {
        String texto = vista.getTxtBusqueda().getText();
        if (texto != null && !texto.isBlank()) {
            String filtro = texto.trim().toLowerCase();
            boolean coincideTitulo = libro.getTitulo().toLowerCase().contains(filtro);
            boolean coincideAutor = libro.getAutor().toLowerCase().contains(filtro);
            if (!coincideTitulo && !coincideAutor) {
                return false;
            }
        }

        String genero = vista.getCmbGenero().getValue();
        if (genero != null && !genero.equals("Todos")) {
            if (!libro.getGenero().equalsIgnoreCase(genero)) {
                return false;
            }
        }

        if (vista.getRbDisponibles().isSelected() && !libro.isDisponible()) {
            return false;
        }
        if (vista.getRbPrestados().isSelected() && libro.isDisponible()) {
            return false;
        }

        return true;
    }

    private void actualizarSeleccion(Libro libro) {
        vista.mostrarFicha(libro);
        if (libro == null) {
            vista.getItemPrestar().setDisable(true);
            vista.getItemDevolver().setDisable(true);
        } else {
            vista.getItemPrestar().setDisable(!libro.isDisponible());
            vista.getItemDevolver().setDisable(libro.isDisponible());
        }
    }

    private void prestarSeleccionado() {
        Libro seleccionado = vista.getLista().getSelectionModel().getSelectedItem();
        if (seleccionado != null && seleccionado.prestar()) {
            actualizarLista();
            vista.getLista().refresh();
            Libro actual = vista.getLista().getSelectionModel().getSelectedItem();
            actualizarSeleccion(actual);
            vista.mostrarMensaje("Libro prestado: " + seleccionado.getTitulo());
        }
    }

    private void devolverSeleccionado() {
        Libro seleccionado = vista.getLista().getSelectionModel().getSelectedItem();
        if (seleccionado != null && seleccionado.devolver()) {
            actualizarLista();
            vista.getLista().refresh();
            Libro actual = vista.getLista().getSelectionModel().getSelectedItem();
            actualizarSeleccion(actual);
            vista.mostrarMensaje("Libro devuelto: " + seleccionado.getTitulo());
        }
    }

    private void eliminarSeleccionado() {
        Libro seleccionado = vista.getLista().getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar libro");
        alerta.setHeaderText("Vas a eliminar el libro seleccionado");
        alerta.setContentText("Seguro que quieres eliminar " + seleccionado.getTitulo() + " del catalogo");
        alerta.initOwner(stage);

        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            modelo.eliminar(seleccionado);
            vista.actualizarGeneros(modelo.generos());
            actualizarLista();
            vista.mostrarMensaje("Libro eliminado: " + seleccionado.getTitulo());
        }
    }

    private void abrirDialogoNuevoLibro() {
        VistaNuevoLibro vistaDialogo = new VistaNuevoLibro(stage, modelo.generos());
        ControladorNuevoLibro controladorDialogo = new ControladorNuevoLibro(modelo, vistaDialogo);
        vistaDialogo.getStage().showAndWait();

        Libro nuevo = controladorDialogo.getLibroCreado();
        if (nuevo != null) {
            modelo.agregar(nuevo);
            vista.actualizarGeneros(modelo.generos());
            actualizarLista();
            vista.getLista().getSelectionModel().select(nuevo);
            vista.mostrarMensaje("Libro anadido: " + nuevo.getTitulo());
        }
    }

    private void mostrarAcercaDe() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Acerca de");
        alerta.setHeaderText("Gestion de Biblioteca");
        alerta.setContentText("Aplicacion de escritorio en JavaFX para gestionar el catalogo de una biblioteca");
        alerta.initOwner(stage);
        alerta.showAndWait();
    }

    private void confirmarSalida() {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Salir de la aplicacion");
        alerta.setHeaderText("Los cambios realizados no se guardaran");
        alerta.setContentText("Seguro que deseas cerrar la aplicacion");
        alerta.initOwner(stage);

        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            stage.close();
        }
    }
}