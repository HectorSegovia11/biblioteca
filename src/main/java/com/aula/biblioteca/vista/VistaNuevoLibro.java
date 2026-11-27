package com.aula.biblioteca.vista;

import java.time.Year;
import java.util.Set;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class VistaNuevoLibro {

    private final Stage stage;
    private TextField txtTitulo;
    private TextField txtAutor;
    private Spinner<Integer> spnAnio;
    private Spinner<Integer> spnPaginas;
    private ComboBox<String> cmbGenero;
    private Button btnGuardar;
    private Button btnCancelar;

    /**
     * Crea la ventana modal para registrar un nuevo libro en el catálogo.
     * @param propietario Ventana principal propietaria del diálogo
     * @param generos Conjunto de géneros existentes para sugerir en el desplegable
     */
    public VistaNuevoLibro(Window propietario, Set<String> generos) {
        stage = new Stage();
        stage.setTitle("Nuevo libro");
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(propietario);
        stage.setResizable(false);

        VBox raiz = new VBox(15);
        raiz.setPadding(new Insets(20));
        raiz.getChildren().addAll(crearFormulario(generos), crearBotones());

        stage.setScene(new Scene(raiz));
    }

    private GridPane crearFormulario(Set<String> generos) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        grid.add(new Label("Título:"), 0, 0);
        txtTitulo = new TextField();
        txtTitulo.setPrefWidth(230);
        grid.add(txtTitulo, 1, 0);

        grid.add(new Label("Autor:"), 0, 1);
        txtAutor = new TextField();
        grid.add(txtAutor, 1, 1);

        grid.add(new Label("Año:"), 0, 2);
        spnAnio = new Spinner<>(1000, Year.now().getValue(), 2020);
        spnAnio.setEditable(true);
        spnAnio.setMaxWidth(Double.MAX_VALUE);
        grid.add(spnAnio, 1, 2);

        grid.add(new Label("Páginas:"), 0, 3);
        spnPaginas = new Spinner<>(1, 10000, 200);
        spnPaginas.setEditable(true);
        spnPaginas.setMaxWidth(Double.MAX_VALUE);
        grid.add(spnPaginas, 1, 3);

        grid.add(new Label("Género:"), 0, 4);
        cmbGenero = new ComboBox<>();
        cmbGenero.setEditable(true);
        cmbGenero.getItems().addAll(generos);
        cmbGenero.setMaxWidth(Double.MAX_VALUE);
        grid.add(cmbGenero, 1, 4);

        return grid;
    }

    private HBox crearBotones() {
        HBox boxBotones = new HBox(10);
        boxBotones.setAlignment(Pos.CENTER_RIGHT);

        btnGuardar = new Button("Guardar");
        btnGuardar.setDefaultButton(true);

        btnCancelar = new Button("Cancelar");
        btnCancelar.setCancelButton(true);

        boxBotones.getChildren().addAll(btnGuardar, btnCancelar);
        return boxBotones;
    }

    /**
     * Devuelve la ventana modal del formulario.
     * @return Stage del diálogo
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * Devuelve el campo de texto del título.
     * @return TextField del título
     */
    public TextField getTxtTitulo() {
        return txtTitulo;
    }

    /**
     * Devuelve el campo de texto del autor.
     * @return TextField del autor
     */
    public TextField getTxtAutor() {
        return txtAutor;
    }

    /**
     * Devuelve el selector numérico del año de publicación.
     * @return Spinner del año
     */
    public Spinner<Integer> getSpnAnio() {
        return spnAnio;
    }

    /**
     * Devuelve el selector numérico del número de páginas.
     * @return Spinner de páginas
     */
    public Spinner<Integer> getSpnPaginas() {
        return spnPaginas;
    }

    /**
     * Devuelve el desplegable editable de género.
     * @return ComboBox de género
     */
    public ComboBox<String> getCmbGenero() {
        return cmbGenero;
    }

    /**
     * Devuelve el botón Guardar.
     * @return Button Guardar
     */
    public Button getBtnGuardar() {
        return btnGuardar;
    }

    /**
     * Devuelve el botón Cancelar.
     * @return Button Cancelar
     */
    public Button getBtnCancelar() {
        return btnCancelar;
    }
}