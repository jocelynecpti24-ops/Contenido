// Archivo: Podcast.java
package org.example;
public class Podcast extends Contenido {
    private String nombrePresentador;

    public Podcast() {}

    public Podcast(String titulo, String genero, int duracion, String nombrePresentador) {
        super(titulo, genero, duracion);
        setNombrePresentador(nombrePresentador);
    }

    @Override
    public String obtenerTipoContenido() { return "Podcast"; }

    @Override
    public String obtenerDatosParticulares() { return "Presentador: " + getNombrePresentador(); }

    public String getNombrePresentador() { return nombrePresentador; }
    public void setNombrePresentador(String nombrePresentador) { this.nombrePresentador = nombrePresentador; }
}