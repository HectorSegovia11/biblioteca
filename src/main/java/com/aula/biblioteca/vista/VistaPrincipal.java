package com.aula.biblioteca.vista;

import com.aula.biblioteca.modelo.Libro;
import java.util.Set;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class VistaPrincipal {

    private final BorderPane raiz;
    private MenuItem itemNuevoLibro;
    private MenuItem itemSalir;
    private MenuItem itemPrestar;
    private MenuItem itemDevolver;
    private MenuItem itemAcercaDe;
    private TextField txtBusqueda;
    private ComboBox<String> cmbGenero;
    private ComboBox<String> cmbOrden;
    private ToggleGroup grupoDisponibilidad;
    private RadioButton rbTodos;
    private RadioButton rbDisponibles;
    private RadioButton rbPrestados;
    private ListView<Libro> listaLibros;
    private MenuItem itemEliminar;
    private Label lblContador;
    private Label lblTituloValor;
    private Label lblAutorValor;
    private Label lblAnioValor;
    private Label lblPaginasValor;
    private Label lblGeneroValor;
    private Label lblEstadoValor;
    private Label lblMensajeFicha;
    private Label lblBarraEstado;

    /**
     * Construye la ventana principal organizando sus cinco zonas en un BorderPane.
     */
    public VistaPrincipal() {
        raiz = new BorderPane();
        raiz.setTop(crearMenu());
        raiz.setLeft(crearFiltros());
        raiz.setCenter(crearLista());
        raiz.setRight(crearFicha());
        raiz.setBottom(crearBarraEstado());
    }

    private MenuBar crearMenu() {
        Menu menuArchivo = new Menu("Archivo");
        itemNuevoLibro = new MenuItem("Nuevo libro...");
        itemSalir = new MenuItem("Salir");
        menuArchivo.getItems().addAll(itemNuevoLibro, new SeparatorMenuItem(), itemSalir);

        Menu menuLibro = new Menu("Libro");
        itemPrestar = new MenuItem("Prestar");
        itemDevolver = new MenuItem("Devolver");
        itemPrestar.setDisable(true);
        itemDevolver.setDisable(true);
        menuLibro.getItems().addAll(itemPrestar, itemDevolver);

        Menu menuAyuda = new Menu("Ayuda");
        itemAcercaDe = new MenuItem("Acerca de");
        menuAyuda.getItems().add(itemAcercaDe);

        MenuBar barraMenu = new MenuBar();
        barraMenu.getMenus().addAll(menuArchivo, menuLibro, menuAyuda);
        return barraMenu;
    }

    private VBox crearFiltros() {
        VBox panelFiltros = new VBox(10);
        panelFiltros.setPadding(new Insets(15));
        panelFiltros.setPrefWidth(210);

        Label lblFiltros = new Label("Filtros y orden");
        lblFiltros.setFont(Font.font("System", FontWeight.BOLD, 14));

        Label lblBuscar = new Label("Buscar:");
        txtBusqueda = new TextField();
        txtBusqueda.setPromptText("Título o autor");

        Label lblGenero = new Label("Género:");
        cmbGenero = new ComboBox<>();
        cmbGenero.setMaxWidth(Double.MAX_VALUE);

        Label lblOrden = new Label("Ordenar por:");
        cmbOrden = new ComboBox<>();
        cmbOrden.getItems().addAll("Sin orden", "Título", "Autor", "Año");
        cmbOrden.setValue("Sin orden");
        cmbOrden.setMaxWidth(Double.MAX_VALUE);

        Label lblDisp = new Label("Disponibilidad:");
        grupoDisponibilidad = new ToggleGroup();
        rbTodos = new RadioButton("Todos");
        rbTodos.setToggleGroup(grupoDisponibilidad);
        rbTodos.setSelected(true);

        rbDisponibles = new RadioButton("Disponibles");
        rbDisponibles.setToggleGroup(grupoDisponibilidad);

        rbPrestados = new RadioButton("Prestados");
        rbPrestados.setToggleGroup(grupoDisponibilidad);

        panelFiltros.getChildren().addAll(
                lblFiltros, lblBuscar, txtBusqueda,
                lblGenero, cmbGenero,
                lblOrden, cmbOrden,
                lblDisp, rbTodos, rbDisponibles, rbPrestados
        );
        return panelFiltros;
    }

    private VBox crearLista() {
        VBox panelLista = new VBox(8);
        panelLista.setPadding(new Insets(15, 10, 15, 10));

        listaLibros = new ListView<>();
        VBox.setVgrow(listaLibros, Priority.ALWAYS);

        ContextMenu menuContextual = new ContextMenu();
        itemEliminar = new MenuItem("Eliminar");
        menuContextual.getItems().add(itemEliminar);
        listaLibros.setContextMenu(menuContextual);

        lblContador = new Label("Mostrando 0 de 0 libros");
        panelLista.getChildren().addAll(listaLibros, lblContador);
        return panelLista;
    }

    private VBox crearFicha() {
        VBox contenedorFicha = new VBox(15);
        contenedorFicha.setPadding(new Insets(15));
        contenedorFicha.setPrefWidth(260);

        Label lblCabecera = new Label("Ficha del libro");
        lblCabecera.setFont(Font.font("System", FontWeight.BOLD, 14));

        lblMensajeFicha = new Label("Selecciona un libro");
        lblMensajeFicha.setFont(Font.font("System", FontWeight.BOLD, 12));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Título:"), 0, 0);
        lblTituloValor = new Label("-");
        lblTituloValor.setWrapText(true);
        grid.add(lblTituloValor, 1, 0);

        grid.add(new Label("Autor:"), 0, 1);
        lblAutorValor = new Label("-");
        lblAutorValor.setWrapText(true);
        grid.add(lblAutorValor, 1, 1);

        grid.add(new Label("Año:"), 0, 2);
        lblAnioValor = new Label("-");
        grid.add(lblAnioValor, 1, 2);

        grid.add(new Label("Páginas:"), 0, 3);
        lblPaginasValor = new Label("-");
        grid.add(lblPaginasValor, 1, 3);

        grid.add(new Label("Género:"), 0, 4);
        lblGeneroValor = new Label("-");
        grid.add(lblGeneroValor, 1, 4);

        grid.add(new Label("Estado:"), 0, 5);
        lblEstadoValor = new Label("-");
        lblEstadoValor.setFont(Font.font("System", FontWeight.BOLD, 12));
        grid.add(lblEstadoValor, 1, 5);

        Label lblAyuda = new Label("Usa el menú Libro para prestar o devolver y clic derecho en la lista para eliminar.");
        lblAyuda.setWrapText(true);
        lblAyuda.setTextFill(Color.DIMGRAY);

        contenedorFicha.getChildren().addAll(lblCabecera, lblMensajeFicha, grid, lblAyuda);
        return contenedorFicha;
    }

    private Label crearBarraEstado() {
        lblBarraEstado = new Label("Listo");
        lblBarraEstado.setPadding(new Insets(6, 15, 6, 15));
        lblBarraEstado.setMaxWidth(Double.MAX_VALUE);
        lblBarraEstado.setAlignment(Pos.CENTER_LEFT);
        return lblBarraEstado;
    }

    /**
     * Actualiza los datos mostrados en el panel de ficha del libro seleccionado.
     * @param libro Libro seleccionado en la lista o null si no hay selección
     */
    public void mostrarFicha(Libro libro) {
        if (libro == null) {
            lblMensajeFicha.setText("Selecciona un libro");
            lblTituloValor.setText("-");
            lblAutorValor.setText("-");
            lblAnioValor.setText("-");
            lblPaginasValor.setText("-");
            lblGeneroValor.setText("-");
            lblEstadoValor.setText("-");
            lblEstadoValor.setTextFill(Color.BLACK);
        } else {
            lblMensajeFicha.setText("");
            lblTituloValor.setText(libro.getTitulo());
            lblAutorValor.setText(libro.getAutor());
            lblAnioValor.setText(String.valueOf(libro.getAnio()));
            lblPaginasValor.setText(String.valueOf(libro.getPaginas()));
            lblGeneroValor.setText(libro.getGenero());
            if (libro.isDisponible()) {
                lblEstadoValor.setText("Disponible");
                lblEstadoValor.setTextFill(Color.GREEN);
            } else {
                lblEstadoValor.setText("Prestado");
                lblEstadoValor.setTextFill(Color.RED);
            }
        }
    }

    /**
     * Actualiza la etiqueta inferior de la lista con el recuento de libros visibles.
     * @param mostrados Cantidad de libros que cumplen el filtro actual
     * @param total Cantidad total de libros en el catálogo
     */
    public void mostrarContador(int mostrados, int total) {
        lblContador.setText("Mostrando " + mostrados + " de " + total + " libros");
    }

    /**
     * Muestra un mensaje informativo en la barra de estado inferior.
     * @param texto Mensaje de la última operación realizada
     */
    public void mostrarMensaje(String texto) {
        lblBarraEstado.setText(texto);
    }

    /**
     * Rellena el desplegable de géneros manteniendo la selección previa si sigue disponible.
     * @param generos Conjunto ordenado de géneros disponibles en el catálogo
     */
    public void actualizarGeneros(Set<String> generos) {
        String seleccionActual = cmbGenero.getValue();
        cmbGenero.getItems().clear();
        cmbGenero.getItems().add("Todos");
        cmbGenero.getItems().addAll(generos);
        if (seleccionActual != null && cmbGenero.getItems().contains(seleccionActual)) {
            cmbGenero.setValue(seleccionActual);
        } else {
            cmbGenero.setValue("Todos");
        }
    }

    /**
     * Devuelve el contenedor raíz de la ventana principal.
     * @return Nodo raíz BorderPane
     */
    public Parent getRaiz() {
        return raiz;
    }

    /**
     * Devuelve la opción de menú para dar de alta un libro.
     * @return MenuItem Nuevo libro
     */
    public MenuItem getItemNuevoLibro() {
        return itemNuevoLibro;
    }

    /**
     * Devuelve la opción de menú para cerrar la aplicación.
     * @return MenuItem Salir
     */
    public MenuItem getItemSalir() {
        return itemSalir;
    }

    /**
     * Devuelve la opción de menú para prestar un libro.
     * @return MenuItem Prestar
     */
    public MenuItem getItemPrestar() {
        return itemPrestar;
    }

    /**
     * Devuelve la opción de menú para devolver un libro.
     * @return MenuItem Devolver
     */
    public MenuItem getItemDevolver() {
        return itemDevolver;
    }

    /**
     * Devuelve la opción de menú Acerca de.
     * @return MenuItem Acerca de
     */
    public MenuItem getItemAcercaDe() {
        return itemAcercaDe;
    }

    /**
     * Devuelve el campo de texto de búsqueda.
     * @return TextField de búsqueda
     */
    public TextField getTxtBusqueda() {
        return txtBusqueda;
    }

    /**
     * Devuelve el desplegable de selección de género.
     * @return ComboBox de géneros
     */
    public ComboBox<String> getCmbGenero() {
        return cmbGenero;
    }

    /**
     * Devuelve el desplegable de ordenación de la lista.
     * @return ComboBox de orden
     */
    public ComboBox<String> getCmbOrden() {
        return cmbOrden;
    }

    /**
     * Devuelve el grupo de botones de disponibilidad.
     * @return ToggleGroup de disponibilidad
     */
    public ToggleGroup getGrupoDisponibilidad() {
        return grupoDisponibilidad;
    }

    /**
     * Devuelve el botón de opción Todos.
     * @return RadioButton Todos
     */
    public RadioButton getRbTodos() {
        return rbTodos;
    }

    /**
     * Devuelve el botón de opción Disponibles.
     * @return RadioButton Disponibles
     */
    public RadioButton getRbDisponibles() {
        return rbDisponibles;
    }

    /**
     * Devuelve el botón de opción Prestados.
     * @return RadioButton Prestados
     */
    public RadioButton getRbPrestados() {
        return rbPrestados;
    }

    /**
     * Devuelve el control ListView del catálogo.
     * @return ListView de libros
     */
    public ListView<Libro> getLista() {
        return listaLibros;
    }

    /**
     * Devuelve la opción Eliminar del menú contextual.
     * @return MenuItem Eliminar
     */
    public MenuItem getItemEliminar() {
        return itemEliminar;
    }
}