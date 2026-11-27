package com.aula.biblioteca.modelo;

import java.util.Set;
import java.util.TreeSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Biblioteca {

    private final ObservableList<Libro> libros = FXCollections.observableArrayList();

    public ObservableList<Libro> getLibros() {
        return libros;
    }

    public boolean agregar(Libro libro) {
        if (libro == null || existe(libro.getTitulo(), libro.getAutor())) {
            return false;
        }
        return libros.add(libro);
    }

    public boolean existe(String titulo, String autor) {
        return libros.stream().anyMatch(l ->
                l.getTitulo().equalsIgnoreCase(titulo.trim())
                && l.getAutor().equalsIgnoreCase(autor.trim()));
    }

    public boolean eliminar(Libro libro) {
        return libros.remove(libro);
    }

    public Set<String> generos() {
        Set<String> generos = new TreeSet<>();
        for (Libro libro : libros) {
            generos.add(libro.getGenero());
        }
        return generos;
    }

    public static Biblioteca conDatosDeEjemplo() {
        Biblioteca b = new Biblioteca();
        b.agregar(new Libro("El Quijote", "Miguel de Cervantes", 1605, 1250, "novela", true));
        b.agregar(new Libro("La casa de Bernarda Alba", "Federico Garcia Lorca", 1945, 120, "teatro", false));
        b.agregar(new Libro("Niebla", "Miguel de Unamuno", 1914, 280, "novela", true));
        b.agregar(new Libro("Cien anos de soledad", "Gabriel Garcia Marquez", 1967, 471, "novela", false));
        b.agregar(new Libro("Don Juan Tenorio", "Jose Zorrilla", 1844, 190, "teatro", true));
        b.agregar(new Libro("Romancero gitano", "Federico Garcia Lorca", 1928, 110, "poesia", true));
        b.agregar(new Libro("Campos de Castilla", "Antonio Machado", 1912, 160, "poesia", false));
        b.agregar(new Libro("El arbol de la ciencia", "Pio Baroja", 1911, 304, "novela", true));
        b.agregar(new Libro("La vida es sueno", "Pedro Calderon de la Barca", 1635, 150, "teatro", true));
        b.agregar(new Libro("Rimas y leyendas", "Gustavo Adolfo Becquer", 1871, 240, "poesia", true));
        b.agregar(new Libro("La rebelion de las masas", "Jose Ortega y Gasset", 1930, 320, "ensayo", false));
        b.agregar(new Libro("El aleph", "Jorge Luis Borges", 1949, 200, "cuento", true));
        return b;
    }
}