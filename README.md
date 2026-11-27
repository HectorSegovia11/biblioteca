# Proyecto Biblioteca

Aplicación de escritorio desarrollada en Java 21 y JavaFX siguiendo el patrón Modelo-Vista-Controlador (MVC) para gestionar el catálogo, préstamos y devoluciones de una biblioteca en memoria.

Ejecución mediante Maven:

```bash
mvn clean javafx:run
```

## Capturas de pantalla

### Ventana principal con filtros aplicados
![Filtros aplicados](capturas/filtros.png)

### Menú contextual abierto sobre un libro prestado
![Menú contextual](capturas/contextual.png)

### Diálogo de nuevo libro con aviso de validación
![Nuevo libro con aviso](capturas/nuevo_libro.png)

## Arquitectura MVC

La aplicación separa responsabilidades en tres capas independientes sin comunicación directa entre la vista y el modelo:

- **`Libro`**: representa cada ejemplar con sus atributos (`titulo`, `autor`, `anio`, `paginas`, `genero`, `disponible`) y su lógica de préstamo y devolución.
- **`Biblioteca`**: gestiona la colección en memoria mediante una `ObservableList<Libro>` y las operaciones de alta, baja y consulta de géneros.
- **`VistaPrincipal`**: construye la ventana principal dividida en cinco zonas (`BorderPane`) sin lógica ni manejadores de eventos.
- **`VistaNuevoLibro`**: construye el diálogo modal para dar de alta nuevos ejemplares.
- **`ControladorPrincipal`**: conecta el modelo con la vista principal mediante `FilteredList` y `SortedList`, y gestiona todos los eventos y bindings de la ventana principal.
- **`ControladorNuevoLibro`**: valida los datos introducidos en el formulario modal y construye el nuevo libro si son correctos.
- **`BibliotecaApp`**: punto de entrada que instancia modelo, vista y controlador y muestra la ventana.

**Persistencia futura:** Si mañana los libros se guardaran en un fichero o base de datos, únicamente cambiaría la capa del modelo (concretamente la clase `Biblioteca` para cargar y volcar los datos al disco), manteniendo intactas todas las vistas y los controladores.

## Eventos

| Requisito | Control | Evento o propiedad | Método del controlador | Actualización en la vista |
| :--- | :--- | :--- | :--- | :--- |
| **E1** | `TextField` búsqueda | `textProperty().addListener` (cambio de estado) | `actualizarLista()` | Filtra la lista en tiempo real y actualiza el contador |
| **E2** | `ComboBox` género y `ToggleGroup` | `valueProperty()` y `selectedToggleProperty().addListener` | `actualizarLista()` | Combina filtros, actualiza la lista y el contador |
| **Extra** | `ComboBox` ordenación | `valueProperty().addListener` (cambio de estado) | `actualizarOrden()` | Ordena la `SortedList` por título, autor o año |
| **E3** | `ListView` libros | `selectedItemProperty().addListener` (cambio de estado) | `actualizarSeleccion()` | Muestra la ficha y habilita o deshabilita `Prestar` y `Devolver` (`Eliminar` usa `disableProperty().bind`) |
| **E4** | `MenuItem` Prestar y Devolver | `setOnAction` (evento de acción) | `prestarSeleccionado()` y `devolverSeleccionado()` | Reaplica el filtro, llama a `refresh()` en la lista, actualiza la ficha y muestra mensaje en la barra de estado |
| **E5** | `MenuItem` Eliminar | `setOnAction` (evento de acción) | `eliminarSeleccionado()` | Pide confirmación con `Alert` y tras aceptar actualiza géneros, lista y barra de estado |
| **E6** | `MenuItem` Nuevo libro… (`Ctrl+N`) | `setOnAction` (evento de acción) | `abrirDialogoNuevoLibro()` | Abre el diálogo modal, añade el libro, actualiza géneros, selecciona el nuevo libro y avisa |
| **E7** | `MenuItem` Salir (`Ctrl+Q`) y cierre ventana | `setOnAction` y `stage.setOnCloseRequest` | `confirmarSalida()` | Muestra `Alert` de confirmación antes de cerrar la ventana |

## Usabilidad

Las acciones se reparten siguiendo estándares de interfaz para evitar duplicidades y errores accidentales:

- **Menú `Archivo`:** ubicado en primer lugar; incluye `Nuevo libro...` (con puntos suspensivos por requerir entrada de datos en un diálogo) y `Salir` tras un separador, ambos con sus aceleradores visibles (`Ctrl+N` y `Ctrl+Q`).
- **Menú `Libro`:** agrupa `Prestar` y `Devolver`, manteniendo deshabilitada (nunca oculta) la opción que no corresponde al estado del libro seleccionado.
- **Menú `Ayuda`:** situado al final de la barra superior con la opción `Acerca de`.
- **Menú contextual:** sobre el `ListView`, aísla la acción destructiva `Eliminar` y se deshabilita automáticamente mediante binding cuando no hay ningún libro seleccionado.

### Mensajes de la aplicación

| Situación | Texto | Dónde aparece |
| :--- | :--- | :--- |
| Arranque de la aplicación | `Listo` | Barra de estado |
| Sin libro seleccionado | `Selecciona un libro` | Panel derecho de ficha |
| Préstamo realizado | `Libro prestado: <título>` | Barra de estado |
| Devolución realizada | `Libro devuelto: <título>` | Barra de estado |
| Eliminación confirmada | `Libro eliminado: <título>` | Barra de estado |
| Alta de libro correcta | `Libro anadido: <título>` | Barra de estado |
| Confirmación de borrado | `Seguro que quieres eliminar <título> del catalogo` | `Alert` CONFIRMATION (`Eliminar libro`) |
| Confirmación de salida | `Los cambios realizados no se guardaran` / `Seguro que deseas cerrar la aplicacion` | `Alert` CONFIRMATION (`Salir de la aplicacion`) |
| Falta título en alta | `Falta el titulo Escribelo para poder guardar` | `Alert` WARNING (`Datos incompletos o repetidos`) |
| Falta autor en alta | `Falta el autor Escribelo para poder guardar` | `Alert` WARNING (`Datos incompletos o repetidos`) |
| Falta género en alta | `Falta el genero Selecciona o escribe uno para poder guardar` | `Alert` WARNING (`Datos incompletos o repetidos`) |
| Libro duplicado en alta | `Ese libro ya existe en el catalogo Cambia el titulo o el autor` | `Alert` WARNING (`Datos incompletos o repetidos`) |
| Información de la app | `Aplicacion de escritorio en JavaFX para gestionar el catalogo de una biblioteca` | `Alert` INFORMATION (`Acerca de`) |

## Tabla de pruebas

| N.º | Acción | Resultado esperado | Resultado obtenido | Incidencia |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Escribir «un» en la búsqueda | La lista muestra solo libros con «un» en el título o el autor y el contador se actualiza | Correcto | Ninguna |
| 2 | Seleccionar un libro prestado y abrir el menú Libro | Prestar deshabilitado y Devolver habilitado | Correcto | Ninguna |
| 3 | Guardar un libro nuevo sin autor | Aviso indicando que falta el autor; el diálogo sigue abierto | Correcto | Ninguna |
| 4 | Cerrar la ventana y cancelar | La aplicación sigue abierta | Correcto | Ninguna |
| 5 | Filtrar por género «poesia» y disponibilidad «Prestados» | Muestra solo «Campos de Castilla» y actualiza el contador a 1 de 12 | Correcto | Ninguna |
| 6 | Prestar un libro disponible con filtro «Disponibles» activo | El libro pasa a prestado, desaparece de la lista filtrada y avisa en barra de estado | Correcto | Ninguna |
| 7 | Eliminar un libro desde el menú contextual y aceptar | Pide confirmación, borra el libro de la lista y actualiza el contador | Correcto | Ninguna |
| 8 | Guardar un libro con título y autor ya existentes | Muestra aviso de duplicado y mantiene abierto el formulario | Correcto | Ninguna |