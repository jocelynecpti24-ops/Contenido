// Archivo: Pelicula.java
package org.example;
public class Pelicula extends Contenido {
    private String director;

    public Pelicula() {}

    public Pelicula(String titulo, String genero, int duracion, String director) {
        super(titulo, genero, duracion);
        setDirector(director);
    }

    @Override
    public String obtenerTipoContenido() { return "Pelicula"; }

    @Override
    public String obtenerDatosParticulares() { return "Director: " + getDirector(); }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
}